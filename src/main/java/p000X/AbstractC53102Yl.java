package p000X;

/* renamed from: X.2Yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53102Yl {
    public static final C53122Yn A00;
    public static final C53122Yn A01;
    public static final C53122Yn A02;
    public static final C53122Yn A03;
    public static final C53122Yn A04;

    static {
        C29T c29t = AbstractC53112Ym.A01;
        C29V c29v = C29V.A09;
        C29T c29t2 = AbstractC53112Ym.A00;
        C29V c29v2 = C29V.A0B;
        A02 = new C53122Yn(c29v, c29v2, c29v2, c29v2, c29t, c29t2, c29t2, c29t2);
        C29T c29t3 = C29T.A09;
        C29T c29t4 = C29T.A02;
        A01 = new C53122Yn(c29v, c29v2, c29v2, c29v2, c29t3, c29t4, c29t4, c29t4);
        A00 = new C53122Yn(c29v, c29v2, c29v2, C29V.A07, c29t3, c29t4, c29t4, c29t4);
        C29T c29t5 = C29T.A0D;
        C29T c29t6 = C29T.A0E;
        A04 = new C53122Yn(c29v, c29v, c29v2, c29v2, c29t5, c29t6, c29t2, c29t2);
        A03 = new C53122Yn(c29v, c29v, c29v, c29v, c29t5, c29t6, c29t6, c29t6);
    }

    public static final C53122Yn A00(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return A02;
        }
        if (iIntValue == 1) {
            return A01;
        }
        if (iIntValue == 2) {
            return A04;
        }
        if (iIntValue == 3) {
            return A03;
        }
        if (iIntValue == 4) {
            return A00;
        }
        throw AnonymousClass001.A0L("Unsupported thread item text style param type!");
    }
}
