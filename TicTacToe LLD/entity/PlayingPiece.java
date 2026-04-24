package entity;

import type.PieceType;

public class PlayingPiece {
    public  PieceType pieceType;
    public PlayingPiece(PieceType pieceType) {
        this.pieceType = pieceType;
    }
    public PieceType getPieceType() {
        return pieceType;
    }
    public void setPieceType(PieceType pieceType) {
        this.pieceType = pieceType;
    }
}