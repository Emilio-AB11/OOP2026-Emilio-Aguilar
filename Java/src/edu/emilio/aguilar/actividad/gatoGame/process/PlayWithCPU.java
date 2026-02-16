package edu.emilio.aguilar.actividad.gatoGame.process;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class PlayWithCPU {

    
    public int[] nextMove(Game game) {
        List<int[]> empty = new ArrayList<>();
        char[][] b = game.snapshot();
        for (int r=0;r<3;r++) for (int c=0;c<3;c++)
            if (b[r][c]==' ') empty.add(new int[]{r,c});
        if (empty.isEmpty()) return new int[]{0,0};
        return empty.get(ThreadLocalRandom.current().nextInt(empty.size()));
    }
}