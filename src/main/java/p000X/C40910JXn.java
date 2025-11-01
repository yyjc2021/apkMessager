package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.JXn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40910JXn {
    public final C0M4 A00 = C271818c.A00(65750);
    public final Executor A01 = AbstractC29461Jl.A00();

    public void A00(NN3 nn3) {
        if (nn3.A01 != null) {
            this.A01.execute(new KWK(nn3, this, C18P.A0E(this.A00)));
        }
    }

    public void A01(NN3 nn3) {
        if (nn3.A01 != null) {
            ((C0Js) this.A00.get()).now();
            this.A01.execute(new KUK(nn3, this));
        }
    }
}
