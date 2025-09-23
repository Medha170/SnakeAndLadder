package com.example;

public class Snake extends BoardEntity {
    public Snake(Cell sourcePt, Cell destPt) {
        super(sourcePt, destPt);

        if (sourcePt.getVal() <= destPt.getVal()){
            throw new IllegalArgumentException("Snake's head must be at a higher number than its tail.");
        }
    }

    @Override
    public String getEncounterMessage() {
        return "Oops! You got bitten by a snake at " + getSourcePt().getVal() + " slide down to " + getDestPt().getVal();
    }
    
}
