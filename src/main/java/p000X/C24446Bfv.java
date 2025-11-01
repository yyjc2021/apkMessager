package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.Bfv */
/* loaded from: classes6.dex */
public final class C24446Bfv extends C1H4 {
    public int A00;
    public int A01;
    public Drawable A02;
    public C1GB A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2GO c2goA00 = C2GL.A00(c41681s6A0N);
        c2goA00.A2P(this.A03);
        int i = this.A00;
        c2goA00.A15(i);
        if (i == 0) {
            c2goA00.A1Q(this.A02);
        }
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C51542Pz c51542PzA05 = C51532Py.A05(AbstractC22352AkD.A0M(c2goA00.A2N(), c2h4A0V));
        c51542PzA05.A2R(0);
        c51542PzA05.A2Q(this.A01);
        c51542PzA05.A2P(2.0f);
        c51542PzA05.A22(AnonymousClass277.TOP, 0);
        c51542PzA05.A22(AnonymousClass277.LEFT, 0);
        c51542PzA05.A22(AnonymousClass277.RIGHT, 0);
        c51542PzA05.A0R();
        return AbstractC22352AkD.A0V(AbstractC165617oR.A0H(c51542PzA05.A2N(), c41681s6A0N, c2h4A0V), null, c03rArrA1R);
    }
}
