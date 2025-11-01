package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G3Q {
    public InterfaceC36423HSd A00;
    public Integer A01;
    public String A02;
    public String A03;

    public static G3Q A00(InterfaceC36423HSd interfaceC36423HSd, Integer num, String str, String str2) {
        G3Q g3q = new G3Q();
        g3q.A03 = str;
        g3q.A02 = str2;
        g3q.A00 = interfaceC36423HSd;
        g3q.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g3q;
    }
}
