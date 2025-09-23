package chess.piecemoves;

import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPiece;
import chess.ChessPosition;

import java.util.*;

public class KnightMovesCalculator implements MoveCalculator{

    private static final int [][] KNIGHT_OFFSETS = {
            {+1, +2}, {+1, -2}, {-1, +2}, {-1, -2},
            {+2, +1}, {+2, -1}, {-2, +1}, {-2, -1}
    };

    static boolean isBlocked(int row, int col, ChessBoard board, ChessPiece piece) {
        ChessPiece testPiece = board.getPiece(new ChessPosition(row, col));

        if (testPiece == null) {
            return false;
        } else if (testPiece.getTeamColor().equals(piece.getTeamColor())) {
            return true;
        } else {
            return false;
        }
    }


//    static boolean validPosition(int row, int col) {
//        return row < 8 && row > 0 & col < 8 && col > 0;
//    }


    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPiece piece, ChessPosition from) {
       List<ChessMove> moves = new ArrayList<>();
       int r = from.getRow();
       int c = from.getColumn();

       for (int[] i : KNIGHT_OFFSETS) {
           int r2 = r + i[0];
           int c2 = c + i[1];
           if (ChessPiece.validPosition(r2, c2) && !isBlocked(r2, c2, board, piece)) {
               moves.add(new ChessMove(from, new ChessPosition(r2, c2), null));
           }
       }

        return moves;
    }
}
