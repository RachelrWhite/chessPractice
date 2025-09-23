package chess.piecemoves;
import chess.*;
import java.util.*;

public interface MoveCalculator {


    static boolean validPosition(int row, int col) {
        return row <= 8 && row > 0 & col <= 8 && col > 0;
    }



    static boolean isEnemyPiece(int row, int col, ChessBoard board, ChessPiece piece) {
        ChessPiece testPiece = board.getPiece(new ChessPosition(row, col));

        if (testPiece == null) {
            return false;
        }
        //if the piece at the new spot is NOT the same color then it is in the enemy piece
        else if (!testPiece.getTeamColor().equals(piece.getTeamColor())) {
            return true;
        } else {
            return false;
        }
    }



    Collection<ChessMove> calculate(ChessBoard board, ChessPiece piece, ChessPosition from);

    static Collection<ChessMove> contInThisDir(int rowPos, int colPos, int rowDir, int colDir, ChessBoard board, ChessPiece piece) {
        List<ChessMove> moves = new ArrayList<>();
        int r = rowPos + rowDir;
        int c = colPos + colDir;

        while (validPosition(r, c)) {
            ChessPiece targetLoc = board.getPiece(new ChessPosition(r, c));
            //one for if the position is null (add to list)
            if (targetLoc == null) {
                moves.add(new ChessMove(new ChessPosition(rowPos, colPos), new ChessPosition(r, c), null));
            } else if (!targetLoc.getTeamColor().equals(piece.getTeamColor())) {//one for is there is an enemy piece there (add then add a break)
                moves.add(new ChessMove(new ChessPosition(rowPos, colPos), new ChessPosition(r, c), null));
                break;
            } else { //one for if it is one of your own pieces there(just a break)
                break;
            }

            r += rowDir;
            c += colDir;
        }
        return moves;
    }




}
