package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.R3x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54396R3x implements InterfaceC21871Abq {
    public PfB A00;
    public Integer A01;
    public Object A02;
    public String A03;

    public C54396R3x() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(AbstractC36448HTg abstractC36448HTg, AbstractC51756P0o abstractC51756P0o, Integer num, String str) {
        Object obj = abstractC51756P0o.A02;
        PfB pfB = abstractC51756P0o.A00;
        C54396R3x c54396R3x = new C54396R3x();
        c54396R3x.A03 = str;
        c54396R3x.A01 = num;
        c54396R3x.A02 = obj;
        c54396R3x.A00 = pfB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC36448HTg.A04(c54396R3x);
        abstractC51756P0o.A1J();
    }
}
