package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TZH implements InterfaceC60055U5p {
    public float A00;
    public U94 A04;
    public boolean A05;
    public int A02 = 2;
    public int A01 = -1;
    public int A03 = -1;

    public TZH() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final int A00(InterfaceC60054U5o interfaceC60054U5o, boolean z) {
        return z ? ((TZO) ((InterfaceC60053U5n) AbstractC12100Xa.A0W(((C58709TbL) interfaceC60054U5o).A0D))).A01 + 1 : ((TZO) ((InterfaceC60053U5n) AbstractC12100Xa.A0U(r0))).A01 - 1;
    }

    public static TZH A01() {
        TZH tzh = new TZH();
        tzh.A02 = 2;
        tzh.A01 = -1;
        tzh.A03 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tzh;
    }
}
