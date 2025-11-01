package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TIf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58476TIf {
    public static final S4H A00;

    static {
        TZX tzx = new TZX();
        tzx.A00 = 50.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        S4H s4h = new S4H();
        s4h.A03 = tzx;
        s4h.A02 = tzx;
        s4h.A00 = tzx;
        s4h.A01 = tzx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = s4h;
    }

    public static final S4H A00(float f) {
        TZW tzw = new TZW();
        tzw.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        S4H s4h = new S4H();
        s4h.A03 = tzw;
        s4h.A02 = tzw;
        s4h.A00 = tzw;
        s4h.A01 = tzw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s4h;
    }
}
