package p000X;

import androidx.lifecycle.Observer;

/* loaded from: classes9.dex */
public abstract class Mb1 {
    public static final void A00(NG9 ng9) {
        C24750yX.A0G(ng9, 0);
        NE0 ne0 = ng9.A0P;
        if (ne0 == null) {
            ne0 = new NE0(ng9.A00);
        }
        ng9.A0P = ne0;
        Observer observerA00 = ng9.A04;
        if (observerA00 == null) {
            observerA00 = LBf.A00(ng9, 1);
        }
        ng9.A04 = observerA00;
        N7R.A00(new OAM(observerA00, ng9));
    }
}
