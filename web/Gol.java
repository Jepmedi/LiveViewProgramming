public class GoL {
    int width, height;
    int[] world;
    Turtle turtle = new Turtle(500, 500); 
    // Constructeur
    public GoL(int width, int height) {
        assert width >= 1 && height >= 1;
        this.width = width + 2;   // Bord invisible
        this.height = height + 2; // Bord invisible
        this.world = new int[this.width * this.height];
    }

    // Méthode pour activer une cellule spécifique
    public GoL set(int row, int col) {
        assert row >= 1 && row < height - 1 : "1 <= row < " + (height - 1);
        assert col >= 1 && col < width - 1 : "1 <= col < " + (width - 1);
        world[row * width + col] = 1;
        return this;
    }

    // Règle pour calculer l'état suivant d'une cellule
    private int rule(int center, int neighbors) {
        if (center == 0 && neighbors == 3) return 1; // Naissance
        if (center == 1 && (neighbors == 2 || neighbors == 3)) return 1; // Survie
        return 0; // Mort
    }

    // Calcul du nombre de voisins vivants
    private int countNeighbors(int row, int col) {
        int sum = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue; // Ignorer la cellule centrale
                sum += world[(row + dr) * width + (col + dc)];
            }
        }
        return sum;
    }

    // Méthode pour effectuer un pas de temps
    public void timestep() {
        int[] newWorld = new int[world.length]; // Nouvelle grille temporaire
        for (int row = 1; row < height - 1; row++) {
            for (int col = 1; col < width - 1; col++) {
                int neighbors = countNeighbors(row, col);
                int center = world[row * width + col];
                newWorld[row * width + col] = rule(center, neighbors);
            }
        }
        world = newWorld; // Remplacer l'ancien monde
    }

    // Méthode pour faire tourner la grille de 90° dans le sens horaire
    public void rotate() {
        int[] rotated = new int[world.length];
        int newWidth = height;
        int newHeight = width;
        for (int row = 1; row < height - 1; row++) {
            for (int col = 1; col < width - 1; col++) {
                int newRow = col; // Inverse lignes et colonnes
                int newCol = height - 1 - row;
                rotated[newRow * newWidth + newCol] = world[row * width + col];
            }
        }
        width = newWidth;
        height = newHeight;
        world = rotated;
    }

    // Méthode pour insérer une grille source dans la grille actuelle
    public GoL insert(int row, int col, GoL source) {
        for (int sr = 1; sr < source.height - 1; sr++) {
            for (int sc = 1; sc < source.width - 1; sc++) {
                int targetRow = row + sr - 1;
                int targetCol = col + sc - 1;
                if (source.world[sr * source.width + sc] == 1) {
                    set(targetRow, targetCol);
                }
            }
        }
        return this;
    }
     void displayWithTurtle() {
        Turtle turtle = new Turtle(500, 500); // Crée une fenêtre Turtle de 500x500
        int cellSize = 20; // Taille d'une cellule
        int offsetX = -width * cellSize / 2; // Décalage horizontal pour centrer
        int offsetY = height * cellSize / 2; // Décalage vertical pour centrer

        turtle.hideTurtle();  // Cache la tortue pour ne pas l'afficher
        turtle.penUp(); // Lève le stylo pour éviter de tracer des lignes

        // Parcours de la grille
        for (int row = 1; row < height - 1; row++) {
            for (int col = 1; col < width - 1; col++) {
                int x = offsetX + col * cellSize;
                int y = offsetY - row * cellSize;

                // Place la tortue à la position (x, y)
                turtle.setPos(x, y);

                // Afficher une cellule vivante ou morte
                if (world[row * width + col] == 1) {
                    turtle.writeText("X", x, y); // Affiche un 'X' pour cellule vivante
                } else {
                    turtle.writeText(".", x, y); // Affiche un '.' pour cellule morte
                }
            }
        }
    }

    // Méthode pour exécuter plusieurs pas de temps (animation)
    public void run(int steps) {
        for (int i = 0; i < steps; i++) {
            displayWithTurtle(); // Afficher l'état actuel du monde
            timestep(); // Effectuer un pas de temps
            try {
                Thread.sleep(500); // Attendre 500ms entre chaque étape pour l'animation
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        char[] symbols = new char[]{'.', '*'};
        Turtle turtle = new Turtle(500, 500);
        int cellSize = 20;
        int offsetX = -width * cellSize / 2; 
        int offsetY = height * cellSize / 2; 

        for (int row = 1; row < height - 1; row++) {
            for (int col = 1; col < width - 1; col++) {
                int pos = row * width + col;
                s.append(symbols[world[pos]]);
                int x = offsetX + col * cellSize;
                int y = offsetY - row * cellSize;
                turtle.setPos(x, y);
                if (world[row * width + col] == 1) {
                    turtle.writeText("*", x, y); 
                } else {
                    turtle.writeText(".", x, y); 
                }

            }
            s.append("\n");
        }
        return s.toString();
    }
    
}
