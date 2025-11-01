package p000X;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MY4 {
    public C46305Lvx A00;
    public MUR A01;
    public C47254Mf1 A02;
    public C46306Lvy A03;
    public C3JJ A04;
    public Random A05;
    public ExecutorService A06;

    public void A00(C46808MQy c46808MQy) {
        MUS mus;
        int i = c46808MQy.A01;
        MUR mur = this.A01;
        ExecutorService executorService = this.A06;
        C3JJ c3jj = this.A04;
        Random random = this.A05;
        C47254Mf1 c47254Mf1 = this.A02;
        if (i <= 0 || random.nextInt(i) != 0) {
            int iIntValue = (random.nextBoolean() ? C0RG.A00 : C0RG.A01).intValue();
            int i2 = c46808MQy.A00;
            if (iIntValue != 0) {
                C46306Lvy c46306Lvy = this.A03;
                if (!Lw3.A00(c46306Lvy, random, i2)) {
                    return;
                }
                Lw2 lw2 = new Lw2();
                ((MUS) lw2).A00 = i2;
                ((MUS) lw2).A01 = c46306Lvy;
                lw2.A04 = executorService;
                lw2.A03 = c3jj;
                lw2.A02 = c47254Mf1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((Lw3) lw2).A00 = c46306Lvy;
                ((Lw3) lw2).A01 = random;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lw2.A00 = c46306Lvy.A00;
                lw2.A01 = c46306Lvy.A01;
                mus = lw2;
            } else {
                C46305Lvx c46305Lvx = this.A00;
                if (!Lw3.A00(c46305Lvx, random, i2)) {
                    return;
                }
                Lw1 lw1 = new Lw1();
                ((MUS) lw1).A00 = i2;
                ((MUS) lw1).A01 = c46305Lvx;
                lw1.A04 = executorService;
                lw1.A03 = c3jj;
                lw1.A02 = c47254Mf1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((Lw3) lw1).A00 = c46305Lvx;
                ((Lw3) lw1).A01 = random;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lw1.A00 = c46305Lvx.A00;
                mus = lw1;
            }
        } else {
            MUS lw0 = new Lw0();
            lw0.A00 = i;
            lw0.A01 = mur;
            lw0.A04 = executorService;
            lw0.A03 = c3jj;
            lw0.A02 = c47254Mf1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mus = lw0;
        }
        mus.A04.submit(new LAp(mus, 15));
    }
}
