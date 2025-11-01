package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TYd */
/* loaded from: classes11.dex */
public final class C58582TYd implements InterfaceC60159UBo {
    public static final C58582TYd A00 = new C58582TYd();

    @Override // p000X.InterfaceC60159UBo
    public U6A AIp(InterfaceC60051U5l interfaceC60051U5l) {
        C56413S5h c56413S5h = new C56413S5h();
        c56413S5h.A00 = interfaceC60051U5l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56413S5h;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p000X.InterfaceC60159UBo
    public int hashCode() {
        return -1;
    }
}
