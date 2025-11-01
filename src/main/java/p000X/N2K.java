package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

/* loaded from: classes9.dex */
public final class N2K {
    public C7S5 A00;
    public NOo A01;
    public N0O A02;
    public NCU A03;

    public static void A00(LiveData liveData, N0O n0o) {
        liveData.observeForever(new C48897Nct(liveData, (Observer) LBf.A00(n0o, 47), 15));
    }

    public LiveData A01() {
        NM4 nm4 = this.A02.A01;
        M7G m7g = nm4.A02;
        NKp.A03(m7g);
        return C50238OHy.A00(C50238OHy.A00(m7g.A03, nm4, 14), this, 11);
    }

    public C45036LLe A02(C46905MVr c46905MVr, String str) {
        NCU ncu = this.A03;
        C48859NcG c48859NcG = new C48859NcG(this, c46905MVr, str, 2);
        N0O n0o = this.A02;
        NOo nOo = this.A01;
        C18Q.A0J(0, ncu, n0o, c46905MVr, nOo);
        M7T m7t = new M7T(c48859NcG, nOo, n0o, ncu, c46905MVr);
        NKp.A03(m7t);
        C45036LLe c45036LLe = ((NKp) m7t).A03;
        c45036LLe.observeForever(new C48897Nct((LiveData) c45036LLe, (Observer) LBf.A00(n0o, 48), 17));
        return c45036LLe;
    }
}
