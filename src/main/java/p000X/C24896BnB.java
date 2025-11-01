package p000X;

import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.BnB */
/* loaded from: classes6.dex */
public final class C24896BnB extends C1H4 {
    public int A00;
    public int A01;

    public static final AnonymousClass271 A05(Drawable drawable, InterfaceC881248q interfaceC881248q, int i) {
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC165617oR.A07(i);
        C29X c29xA0O = AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, jA07), C0RG.A00, 0, jA07), 8.0d, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C24448Bfx c24448Bfx = new C24448Bfx();
        c24448Bfx.A02 = i;
        c24448Bfx.A03 = drawable;
        c24448Bfx.A00 = 36.0f;
        c24448Bfx.A01 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c24448Bfx, c41681s6AgU, c2h4A0V, c29xA0O);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C64X c64x = new C64X(0.0f, this.A00);
        C41681s6 c41681s6 = c479229a.A06;
        BZA bzaA05 = C25406Bw6.A05(c41681s6);
        bzaA05.A0P();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = this.A01;
        c2h4A0V.A00(A05(c64x, c2h4A0V, i));
        c2h4A0V.A00(A05(c64x, c2h4A0V, i));
        c2h4A0V.A00(A05(c64x, c2h4A0V, i));
        bzaA05.A2Q(AbstractC22355AkG.A0K(A05(c64x, c2h4A0V, i), c41681s6, c2h4A0V));
        C25406Bw6 c25406Bw6A2N = bzaA05.A2N();
        C24750yX.A0C(c25406Bw6A2N);
        return c25406Bw6A2N;
    }
}
