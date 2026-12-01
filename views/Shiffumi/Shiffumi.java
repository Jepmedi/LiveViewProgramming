package views.Shiffumi;

public class Shiffumi {
    static int siegcom ,siegsp1,siegsp2;
    char[] currents= {'p','f','c'};
    int gameMode;
    Shiffumi(){
        this.gameMode=0;
    }
    void gameMode(int n){
        assert n==1 || n==2 :"es gibt nur zwei Spiel Modus 1 un zwei";
        gameMode=n;
        }
    
   void Play(char actuel){
    switch (this.gameMode){
    case 1 -> playki(actuel);
    case 2 -> play2(actuel);
    default -> System.out.println("GameMode ungultig");
    }
   }
    boolean playki(char dein){ 
        int min =1;
        int max = 3;
        int random =(int)(Math.random()* (max-min+1))+min;
        /*if(dein==currents[random]){
            System.out.println("");
        }
        if(dein=='p' &&currents[random]=='c'){
            System.out.println("you win");
        }*/
        switch (dein){
            case  'p':
             if(currents[random]=='c'){System.out.println("You win");} else{} 
             break;
             case 'f':
             if(currents[random]=='p'){System.out.println("computer win");}
             break;
             case 'c':
             if(currents[random]=='p'){System.out.println("computer win");}
             break;

        }
        return true;
   }
   boolean play2(char dein) {
    return true ;
   }
}

