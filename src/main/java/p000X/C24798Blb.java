package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Blb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24798Blb extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public C29X A04;
    public Integer A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C51532Py c51532PyA2N = null;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, "android.widget.Button", 0)), C0RG.A00, AbstractC168877uz.A01(AbstractC480329m.A00(c479229a), this.A05));
        String str = this.A06;
        if (str != null) {
            c29xA0T = AbstractC165637oT.A0U(c29xA0T, str, 0);
        }
        C29X c29xA00 = C61672qw.A00(AbstractC22361AkM.A0O(c29xA0T, num, 1), num, 100.0f, 0).A00(this.A04);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        c2ggA05.A2P(this.A08 ? this.A01 : 0);
        c2ggA05.A2S(this.A00);
        c2ggA05.A0q(100.0f);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        if (this.A07) {
            C51542Pz c51542PzA05 = C51532Py.A05(c41681s62);
            c51542PzA05.A2R(0);
            c51542PzA05.A2Q(this.A02);
            c51542PzA05.A22(this.A09 ? AnonymousClass277.TOP : AnonymousClass277.BOTTOM, 0);
            c51542PzA05.A0R();
            c51542PzA05.A2P(2.0f);
            c51542PzA05.A0q(100.0f);
            c51532PyA2N = c51542PzA05.A2N();
        }
        c2h4A0V.A00(c51532PyA2N);
        return AbstractC22352AkD.A0V(C2H5.A0B(c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
