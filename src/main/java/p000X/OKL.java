package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OKL extends RuntimeException {
    public int errorCode;

    public OKL(int i) {
        super(AbstractC10760Rg.A0V("Headwind error: ", i));
        this.errorCode = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
