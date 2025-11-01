package p000X;

/* renamed from: X.2L5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2L5 {
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;
    public final C2D2 A04;
    public final InterfaceC88644Bd A05;
    public final Object A06;

    public C2L5(C2D2 c2d2, InterfaceC88644Bd interfaceC88644Bd, Object obj, int i) {
        if (obj != null) {
            this.A06 = obj;
            C2D2 c2d2A08 = c2d2.A08();
            if (c2d2A08 != null) {
                this.A04 = c2d2A08;
                this.A01 = 0;
                this.A03 = false;
                this.A05 = interfaceC88644Bd;
                this.A00 = 0;
                this.A02 = i;
                return;
            }
            C0CO.A02(c2d2A08);
        } else {
            C0CO.A02(obj);
        }
        throw C0RU.createAndThrow();
    }
}
