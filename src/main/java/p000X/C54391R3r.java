package p000X;

/* renamed from: X.R3r, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54391R3r implements C4AP {
    public final /* synthetic */ C54405R4h A00;
    public final /* synthetic */ C2L5 A01;

    public C54391R3r(C54405R4h c54405R4h, C2L5 c2l5) {
        this.A00 = c54405R4h;
        this.A01 = c2l5;
    }

    @Override // p000X.C4AP
    public void Cml(Object obj) {
        boolean z;
        C2D2 c2d2A01;
        InterfaceC88644Bd interfaceC88644Bd;
        C54405R4h c54405R4h = this.A00;
        C2L5 c2l5 = this.A01;
        C0CO.A02(c2l5);
        synchronized (c54405R4h) {
            C0CO.A02(c2l5);
            int i = c2l5.A01;
            C0CO.A04(C18O.A1T(i));
            int i2 = i - 1;
            c2l5.A01 = i2;
            if (c2l5.A03 || i2 != 0) {
                z = false;
            } else {
                if (c2l5.A00 > c54405R4h.A01) {
                    c54405R4h.A09.A06(c2l5.A06, c2l5);
                } else {
                    c54405R4h.A08.A06(c2l5.A06, c2l5);
                }
                z = true;
            }
            c2d2A01 = C54405R4h.A01(c54405R4h, c2l5);
        }
        C2D2.A04(c2d2A01);
        if (z && (interfaceC88644Bd = c2l5.A05) != null) {
            interfaceC88644Bd.C3s(c2l5.A06, true);
        }
        C54405R4h.A05(c54405R4h);
        C54405R4h.A04(c54405R4h);
    }
}
