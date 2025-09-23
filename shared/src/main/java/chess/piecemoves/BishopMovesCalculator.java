package chess.piecemoves;

import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPiece;
import chess.ChessPosition;

import java.util.*;

public class BishopMovesCalculator implements MoveCalculator{
    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPiece piece, ChessPosition from) {
        List<ChessMove> moves = new ArrayList<>();
        int r = from.getRow();
        int c = from.getColumn();

        moves.addAll(MoveCalculator.contInThisDir(r, c, +1, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, +1, -1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, -1, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, -1, -1, board, piece));

        return moves;
    }
}
