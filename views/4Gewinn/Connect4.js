class Connect4 {
    constructor(canvas, endpoint) {
        this.canvas = canvas;
        this.ctx = canvas.getContext("2d");
        this.fieldWidth = this.canvas.width / 7;
        this.fieldHeight = this.canvas.height / 6;
        this.drawBoard(); // Zeichnet das Spielfeld bei der Initialisierung
        this.state = new Array(7).fill(0); // Initialisiert den Zustand jeder Spalte (alle leer)
        this.playerColor =  '#9D7153'; // Standardfarbe für die Spielsteine
        this.isOver == false; // Status des Spiels, ob es beendet ist
    }

    warten(ms) {
        // Wartet die angegebene Zeit (ms), bevor es fortfährt
        return new Promise(resolve => setTimeout(resolve, ms));
    }
   
    // Methode zur Überprüfung, ob eine Spalte voll ist
    isColumnFull(col) {
        return this.state[col] >= 6; // Eine Spalte ist voll, wenn sie 6 Spielsteine enthält
    }
    
    showWinner(start, end) {
        this.isOver = true; // Markiert das Spiel als beendet

        // Zeichnet eine grüne Linie, um die Gewinnkombination hervorzuheben
        const startX = start.col * this.fieldWidth + this.fieldWidth / 2;
        const startY = start.row * this.fieldHeight + this.fieldHeight / 2;
        const endX = end.col * this.fieldWidth + this.fieldWidth / 2;
        const endY = end.row * this.fieldHeight + this.fieldHeight / 2;

        this.ctx.strokeStyle = "#00FF00"; // Farbe der Linie
        this.ctx.lineWidth = 4; // Dicke der Linie
        this.ctx.beginPath();
        this.ctx.moveTo(startX, startY); // Startpunkt der Linie
        this.ctx.lineTo(endX, endY); // Endpunkt der Linie
        this.ctx.stroke();
    }
    
    drawBoard() {
        this.ctx.beginPath();
        this.ctx.fillStyle = 'blue';
        this.ctx.fillRect(0, 0, this.canvas.width, this.canvas.height); // Zeichnet den blauen Hintergrund

        this.ctx.fillStyle = '#9D7153'; // Farbe der leeren Spielfelder
        for (let i = 1; i <= 7; i++) {
            for (let j = 1; j <= 6; j++) {
                this.ctx.beginPath();
                // Zeichnet die Kreise für die leeren Spielfelder
                this.ctx.arc(
                    this.fieldWidth * (i - 1) + this.fieldWidth / 2,
                    this.fieldHeight * (j - 1) + this.fieldHeight / 2,
                    40,
                    Math.PI * 2,
                    0,
                    false
                );
                this.ctx.fill();
                this.ctx.stroke();
            }
        }
    }

    async play(turn, col) {
        if (this.state[col] > 7) {
            // Verhindert einen Zug in eine volle Spalte
            return;
        } else {
            this.state[col] += 1; // Erhöht den Zähler für die aktuelle Spalte
        }

        // Setzt die Farbe basierend auf dem Spieler
        if (turn === 1) {
            this.playerColor = 'red'; 
        } else {
            this.playerColor = 'yellow';
        }

        // Animation des Spielsteins, der nach unten fällt
        for (let row = 0; row < 5 - this.state[col]; row++) {
            this.ctx.fillStyle = this.playerColor;
            this.ctx.beginPath();
            this.ctx.arc(
                this.fieldWidth * col + this.fieldWidth / 2,
                this.fieldHeight * row + this.fieldHeight / 2,
                40,
                0,
                Math.PI * 2
            );
            this.ctx.fill();
            await this.warten(200); // Verzögerung für die Animation
            this.ctx.fillStyle = '#9D7153'; // Überschreibt den vorherigen Kreis
            this.ctx.beginPath();
            this.ctx.arc(
                this.fieldWidth * col + this.fieldWidth / 2,
                this.fieldHeight * row + this.fieldHeight / 2,
                40,
                0,
                Math.PI * 2
            );
            this.ctx.fill();
        }

        // Zeichnet den endgültigen Spielstein an der Zielposition
        this.ctx.fillStyle = this.playerColor;
        this.ctx.beginPath();
        this.ctx.arc(
            this.fieldWidth * col + this.fieldWidth / 2,
            this.fieldHeight * (6 - this.state[col]) + this.fieldHeight / 2,
            40,
            Math.PI * 2,
            0,
            false
        );
        this.ctx.fill();
        this.ctx.stroke();
    }
    
    reset() {
        this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height); // Löscht das Spielfeld
        this.state = new Array(7).fill(0); // Setzt den Zustand zurück
        this.drawBoard(); // Zeichnet das Spielfeld erneut
    }

    drawwin(player) {
        this.ctx.fillStyle = "red"; // Rote Box für die Gewinnanzeige
        this.ctx.lineWidth = 1;

        this.ctx.beginPath();
        this.ctx.moveTo(100, 200);
        this.ctx.lineTo(600, 200);
        this.ctx.lineTo(600, 300);
        this.ctx.lineTo(100, 300);
        this.ctx.lineTo(100, 200);
        this.ctx.fill();

        this.ctx.font = '40px Verdana'; // Schriftart für den Gewinnernamen
        this.ctx.fillStyle = 'green'; // Schriftfarbe
        this.ctx.fillText(player, 300, 250); // Zeigt den Gewinnernamen an
        this.ctx.stroke();
    }

    showIntroduction() {
        this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height); // Löscht den Canvas
        this.ctx.fillStyle = '#f0f8ff'; // Hintergrundfarbe für die Einführung
        this.ctx.fillRect(0, 0, this.canvas.width, this.canvas.height);

        this.ctx.font = '40px Verdana'; // Schriftart für den Titel
        this.ctx.fillStyle = 'blue'; // Titel in Blau
        this.ctx.textAlign = 'center';
        this.ctx.fillText('Welcome to the game Connect 4!', this.canvas.width / 2, 100);

        this.ctx.font = '20px Arial'; // Schriftart für die Anweisungen
        this.ctx.fillStyle = 'black';

        const instructions = [
            'Instructions :',
            '1. Choose your game mode(method gameMode() ):',
            '   - Mode 1: Player vs AI(gameMode(1))) ',
            '   - Mode 2: Player vs Player(gameMode(1))',
            'you kann set the player names with setPlayerNames() (players play in ordergive names)',
            '2. Once the mode is selected,you can play .',
            '3. choose a column (0 to 6) to drop your token.',
            'Good luck and have fun!'
        ];

        // Zeigt die Anweisungen an
        instructions.forEach((line, index) => {
            this.ctx.fillText(line, this.canvas.width / 2, 150 + index * 30); // Abstand zwischen den Zeilen
        });
    }

    showMessage(message) {
        alert(message); // Zeigt eine Nachricht im Popup-Fenster an
    }
}
