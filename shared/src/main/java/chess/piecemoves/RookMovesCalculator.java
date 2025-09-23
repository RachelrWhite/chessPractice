package chess.piecemoves;

import chess.*;
import java.util.*;

public class RookMovesCalculator implements MoveCalculator{
    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPiece piece, ChessPosition from) {
        List<ChessMove> moves = new ArrayList<>();
        int r = from.getRow();
        int c = from.getColumn();

        moves.addAll(MoveCalculator.contInThisDir(r, c, +1, 0, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, -1, 0, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, 0, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, 0, -1, board, piece));

        return moves;
    }
}
