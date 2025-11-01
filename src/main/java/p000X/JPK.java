package p000X;

import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public final class JPK {
    public static final JPK A01;
    public float A00;

    static {
        JPK jpk = new JPK();
        jpk.A00 = 0.25f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = jpk;
    }
}
