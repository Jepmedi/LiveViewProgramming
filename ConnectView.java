class ConnectView {
    private final LiveView view;
    private final String ID;

    public ConnectView(LiveView view, String ID) {
        this.view = view;
        this.ID = ID;
    }
   
    public void showIntroduction() {
        Clerk.call(view, "P4" + ID + ".showIntroduction()");
    }
    
    public void drawWin(String winText) {
        Clerk.call(view, "P4" + ID + ".drawwin('" + winText + "')");
    }

    public void showMessage(String message) {
        Clerk.call(view, "P4" + ID + ".showMessage('" + message + "')");
    }

    public void play(int turn, int col) {
        Clerk.call(view, "P4" + ID + ".play(" + turn + ", " + col + ")");
    }

    public void drawWinnerLine(int[] start, int[] end) {
        Clerk.call(view, "P4" + ID + ".showWinner({row: " + start[0] + ", col: " + start[1] + "}, " +
                "{row: " + end[0] + ", col: " + end[1] + "})");
    }

    public void reset() {
        Clerk.call(view, "P4" + ID + ".reset()");
    }
}


