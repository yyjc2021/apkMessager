package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class MZI {
    public NMM A00;
    public Map A01;

    public Object A00(SX7 sx7) {
        NMM nmm;
        C46447M1v c46447M1vA0c;
        return (!sx7.mGlobal || nmm == (c46447M1vA0c = (nmm = this.A00).A0c())) ? this.A01.get(sx7) : c46447M1vA0c.A0d().A00(sx7);
    }

    public void A01(SX7 sx7, Object obj) {
        NMM nmm;
        C46447M1v c46447M1vA0c;
        if (!sx7.mGlobal || nmm == (c46447M1vA0c = (nmm = this.A00).A0c())) {
            this.A01.put(sx7, obj);
        } else {
            c46447M1vA0c.A0d().A01(sx7, obj);
        }
    }

    public boolean A02(SX7 sx7) {
        NMM nmm;
        C46447M1v c46447M1vA0c;
        return (!sx7.mGlobal || nmm == (c46447M1vA0c = (nmm = this.A00).A0c())) ? this.A01.containsKey(sx7) : c46447M1vA0c.A0d().A02(sx7);
    }
}
