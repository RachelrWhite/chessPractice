package chess.piecemoves;

import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPiece;
import chess.ChessPosition;

import java.util.*;

public class KingMovesCalculator implements MoveCalculator{
    private static final int[][] KING_OFFSETS = {
        {+1, +1}, {+1, -1}, {-1, +1}, {-1, -1},
        {+0, +1}, {+0, -1}, {+1, +0}, {-1, +0}
    };

    public static boolean isBlocked(int row, int col, ChessBoard board, ChessPiece piece) {
        //check if it is null
        ChessPiece testPiece = board.getPiece(new ChessPosition(row, col));

        if (testPiece == null) {
            return false;
        //iuf they are the same color then return true (is blocked)
        } else if (testPiece.getTeamColor().equals(piece.getTeamColor())) {
            return true;
        } else {
            return false;
        }

    }

    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPiece piece, ChessPosition from) {
        List<ChessMove> moves = new ArrayList<>();
        int r = from.getRow();
        int c = from.getColumn();

        for (int[] i : KING_OFFSETS) {
            int r2 = r + i[0];
            int c2 = c + i[1];
            if (ChessPiece.validPosition(r2, c2) && !isBlocked(r2, c2, board, piece)) {
                moves.add(new ChessMove(from, new ChessPosition(r2, c2), null));
            }
        }
        return moves;
    }
}
