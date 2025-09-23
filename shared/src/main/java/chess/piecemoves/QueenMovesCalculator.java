package chess.piecemoves;

import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPiece;
import chess.ChessPosition;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class QueenMovesCalculator implements MoveCalculator{
    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPiece piece, ChessPosition from) {
        List<ChessMove> moves = new ArrayList<>();
        int r = from.getRow();
        int c = from.getColumn();
        //All from the Rook
        moves.addAll(MoveCalculator.contInThisDir(r, c, +1, 0, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, -1, 0, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, 0, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, 0, -1, board, piece));
        //All from the bishop
        moves.addAll(MoveCalculator.contInThisDir(r, c, +1, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, +1, -1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, -1, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(r, c, -1, -1, board, piece));

        return moves;
    }
}
