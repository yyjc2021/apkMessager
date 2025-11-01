package p000X;

import com.google.android.gms.common.Feature;

/* loaded from: classes9.dex */
public final class LGG {
    public OVK A01;
    public Feature[] A03;
    public boolean A02 = true;
    public int A00 = 0;

    public static AnonymousClass416 A00(AbstractC63332tk abstractC63332tk, LGG lgg, int i, int i2) {
        lgg.A00 = i;
        return AbstractC63332tk.A00(abstractC63332tk, lgg.A01(), i2);
    }

    public LGF A01() {
        boolean zA1S = AnonymousClass001.A1S(this.A01);
        if (!zA1S) {
            C1ZW.A08(zA1S, "execute parameter required");
            throw C0RU.createAndThrow();
        }
        return new LGF(this, this.A03, this.A00, this.A02);
    }
}
