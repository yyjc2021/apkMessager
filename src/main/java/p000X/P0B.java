package p000X;

import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P0B extends AbstractC878046y {
    public static final C51718Oyn A00() {
        C52365Pm3 c52365Pm3 = (C52365Pm3) C272118f.A01(132483);
        RYa rYa = RYa.A00;
        C55038RYb c55038RYb = C55038RYb.A00;
        RYZ ryz = RYZ.A00;
        C42F c42f = (C42F) C272118f.A01(147542);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
        C51718Oyn c51718Oyn = new C51718Oyn();
        c51718Oyn.A00 = 0;
        c51718Oyn.A02 = c52365Pm3;
        c51718Oyn.A0B = rYa;
        c51718Oyn.A0C = c55038RYb;
        c51718Oyn.A0A = ryz;
        c51718Oyn.A04 = c42f;
        c51718Oyn.A09 = scheduledExecutorService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51718Oyn;
    }
}
