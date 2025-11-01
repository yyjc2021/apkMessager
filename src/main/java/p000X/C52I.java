package p000X;

/* renamed from: X.52I */
/* loaded from: classes4.dex */
public class C52I {
    public C1HD A00;
    public final InterfaceC884049y A01;

    public C52I(InterfaceC884049y interfaceC884049y, C1HD c1hd) {
        C24750yX.A0G(interfaceC884049y, 1);
        C24750yX.A0G(c1hd, 2);
        this.A01 = interfaceC884049y;
        this.A00 = c1hd;
    }

    public C09370Kj A00(C32471a2 c32471a2, String str, int i) {
        C24750yX.A0G(str, 2);
        InterfaceC884049y interfaceC884049y = this.A01;
        C2OQ c2oq = new C2OQ();
        c2oq.A01(AbstractC47386MhH.A00(i));
        C09370Kj c09370KjA00 = AbstractC47387MhI.A00(interfaceC884049y.AWZ(new C2OR(c2oq), c32471a2, i), str);
        if (c09370KjA00.exists()) {
            c09370KjA00.setLastModified(System.currentTimeMillis());
        }
        return c09370KjA00;
    }
}
