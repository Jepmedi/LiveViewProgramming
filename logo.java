import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.Collections;


class Move {
    final int row, number;
    static Move of(int row, int number) {
        return new Move(row, number);
    }
    private Move(int row, int number) {
        if (row < 0 || number < 1) throw new IllegalArgumentException();
        this.row = row;
        this.number = number;
    }
    public String toString() {
        return "(" + row + ", " + number + ")";
    }
}

interface NimGame {
    static boolean isWinning(int... numbers) {
        return Arrays.stream(numbers).reduce(0, (i,j) -> i ^ j) != 0;
        // klassische Variante:
        // int res = 0;
        // for(int number : numbers) res ^= number;
        // return res != 0;
    }
    NimGame play(Move... moves);
    Move randomMove();
    Move bestMove();
    boolean isGameOver();
    String toString();
}

class Nim implements NimGame {
    private Random r = new Random();
    int[] rows;
    public static Nim of(int... rows) {
        return new Nim(rows);
    }
    private Nim(int... rows) {
        assert rows.length >= 1;
        assert Arrays.stream(rows).allMatch(n -> n >= 0);
        this.rows = Arrays.copyOf(rows, rows.length);
    }
    private Nim play(Move m) {
        assert !isGameOver();
        assert m.row < rows.length && m.number <= rows[m.row];
        Nim nim = Nim.of(rows);
        nim.rows[m.row] -= m.number;
        return nim;
    }
    public Nim play(Move... moves) {
        Nim  nim = this;
        for(Move m : moves) nim = nim.play(m);
        return nim;
    }
    public Move randomMove() {
        assert !isGameOver();
        int row;
        do {
            row = r.nextInt(rows.length);
        } while (rows[row] == 0);
        int number = r.nextInt(rows[row]) + 1;
        return Move.of(row, number);
    }
    public Move bestMove() {
        assert !isGameOver();
        if (!NimGame.isWinning(rows)) return randomMove();
        Move m;
        do {
            m = randomMove();
        } while(NimGame.isWinning(play(m).rows));
        return m;
    }
    public boolean isGameOver() {
        return Arrays.stream(rows).allMatch(n -> n == 0);
    }
    public String toString() {
        String s = "" ;
        for (int n : rows) s += "\n" + "I ".repeat(n);
        return s;
    }
  /*  Clerk.markdown(Text.fillOut(
        """ 
             meine erste aufgabe war eine equals method zu impelementieren , da habe ich ein object als parameter
              genommen und ich prüfe zuerst ob dies daselbe class wie mit meiner class hat
    dann kann ich auf tabele zugreifen und sie sortieren , damit die reihenfolgen beim meinem vergleich
     keine rolle spiel.dann kann ich jede element vergleichen und bestimment ,ob sie gleich sind.

    bei mein hashcode habe ich auch das Array sortiert damit die die reihenfolge keine rolle spielt und den hashcode generiert.
          """, Text.cutOut("./logo.java", "// interactivity")));*/
   /*Clerk.markdown(
   
    
    Text.fillout(
        """
              ### NimView
                
    @override
    public boolean equals(object a) {
        if (obj == null) return false;
            if (obj == this) return true;
            if (a.getClass() != getClass()) return false;
            Nim b = (Nim)obj;
        int[] rowsa = Arrays.copyOf(a.rows, a.rows.length);
        int[] rowsb = Arrays.copyOf(b.rows, b.rows.length);
        Arrays.sort(rowsa);
        Arrays.sort(rowsb);
        if (a.rows.length != b.rows.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (rowsa[i] != rowsb[i]) {
                return false;
            }
    }
        return true;
    }
    @override
    public int hashCode() {
        int[] meinRows = Arrays.copyOf(rows, rows.length); 
        Arrays.sort(meinRows);                             
        return Arrays.hashCode(meinRows);                  
    }
    ```
    """, Text.cutOut("./NiemView.java", "// NimGame")));
            */
            
int[] randomSetup(int... maxN) {
    Random r = new Random();
    int[] rows = new int[maxN.length];
    for(int i = 0; i < maxN.length; i++) {
        rows[i] = r.nextInt(maxN[i]) + 1;
    }
    return rows;
}

ArrayList<Move> autoplay(NimGame nim) {
    ArrayList<Move> moves = new ArrayList<>();
    while (!nim.isGameOver()) {
        Move m = nim.bestMove();
        moves.add(m);
        nim = nim.play(m);
    }
    return moves;
}


boolean simulateGame(int... maxN) {
    Nim nim = Nim.of(randomSetup(maxN));
    // System.out.println(nim);
    // System.out.println((NimGame.isWinning(nim.rows) ? "first" : "second") + " to win"); 
    ArrayList<Move> moves = autoplay(nim);
    // System.out.println(moves);
    return (NimGame.isWinning(nim.rows) && (moves.size() % 2) == 1) ||
           (!NimGame.isWinning(nim.rows) && (moves.size() % 2) == 0); 
}
}


assert IntStream.range(0,100).allMatch(i -> simulateGame(3,4,5));
assert IntStream.range(0,100).allMatch(i -> simulateGame(3,4,6,8));
Clerk.markdown(
    Text.fillout(
        """
        Bei diesem Turtle Grafik habe ich zuerst eine methode für die darstellung ein Dreieck geschrieben und dans für jede element
         der Arrays eins representiert
    """, Text.cutOut("./logo.java", "// interactivity")));

                
Turtle mein = new Turtle(700,700);
mein.penDown().backward(130).right(90).forward(130).left(90).penUp();

public class NimView {
Nim a;

NimView(Nim a){
    this.a = a;
}

void show(int n) {
    for (int i = 1; i <= n; i++) {
        Triangle();  
        tu.penUp();
        tu.forward(40);  
        tu.penDown();
    }
    tu.penUp();
    tu.backward(40 * n);   
    tu.right(90);
    tu.forward(60);         
    tu.left(90);
    tu.penDown();
}

void Triangle() {
    for (int j = 0; j < 3; j++) {
        tu.forward(24);    
        tu.right(120);     
    }
}

public String toString() {
    String s="go to the Browser";
    tu.reset();
    tu.penUp();
    tu.backward(150);      
    tu.left(90);
    tu.forward(150);
    tu.right(90);
    tu.penDown();

    for (int row : a.rows) {
        show(row);          
    }
    
    return s;

    }
}


