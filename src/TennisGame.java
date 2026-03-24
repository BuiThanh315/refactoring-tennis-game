public class TennisGame {
    public static final int player1Turn = 1;
    public static final int maxPoin = 4;

    public static String Score(int playerScore){
        String score = "";
        switch (playerScore)
        {
            case 0:
                score = "Love-All";
                break;
            case 1:
                score = "Fifteen-All";
                break;
            case 2:
                score = "Thirty-All";
                break;
            case 3:
                score = "Forty-All";
                break;
            default:
                score = "Deuce";
                break;

        }
        return score;
    }

    public static String checkWin(int player1Score, int player2Score){
        String score = "";
        int scoreDifference = player1Score - player2Score;
        if (scoreDifference==1) score ="Advantage player1";
        else if (scoreDifference ==-1) score ="Advantage player2";
        else if (scoreDifference>=2) score = "Win for player1";
        else score ="Win for player2";
        return score;
    }

    public static String termPoint(int playScore){
        String score = "";
        switch(playScore)
        {
            case 0:
                score+="Love";
                break;
            case 1:
                score+="Fifteen";
                break;
            case 2:
                score+="Thirty";
                break;
            case 3:
                score+="Forty";
                break;
        }
        return score;
    }

    public static String getScore(String player1Name, String player2Name, int player1Score, int player2Score) {
        String score = "";
        boolean checkPoin = player1Score == player2Score;
        int getPoint =0;
        if (checkPoin)
        {
            score = Score(player1Score);
        }
        else if (player1Score >=maxPoin || player2Score >=maxPoin)
        {
            score = checkWin(player1Score, player2Score);
        }
        else
        {
            for (int i=1; i<3; i++)
            {
                if (i==player1Turn) getPoint = player1Score;
                else { score+="-"; getPoint = player2Score;}
                score += termPoint(getPoint);
            }
        }
        return score;
    }
}