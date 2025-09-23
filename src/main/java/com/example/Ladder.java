package com.example;

public class Ladder extends BoardEntity {
    public Ladder(Cell sourcePt, Cell destPt) {
        super(sourcePt, destPt);
        if (sourcePt.getVal() >= destPt.getVal()){
            throw new IllegalArgumentException("Ladder's bottom must be at a lower number than its top.");
        }
    }

    @Override
    public String getEncounterMessage() {
        return "Wow! You got climed a ladder at " + getSourcePt().getVal() + " go up to " + getDestPt().getVal();
    }
}
