package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BqV */
/* loaded from: classes6.dex */
public final class C25102BqV extends C1H4 {
    public FbUserSession A00;
    public U9Q A01;
    public C40926JYf A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    private final C26T A05(View.OnClickListener onClickListener, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, U9Q u9q, U9Q u9q2, String str, String str2) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C22830AsO c22830AsOA06 = C22830AsO.A06(c41681s6AgU);
        c22830AsOA06.A2P(fbUserSession);
        c22830AsOA06.A2S(this.A03);
        c22830AsOA06.A2U(str);
        c22830AsOA06.A2L(str2);
        c22830AsOA06.A2Q(u9q);
        c22830AsOA06.A2R(u9q2);
        c22830AsOA06.A01.A03 = onClickListener;
        c22830AsOA06.A0l(2.0f);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), C0RG.A0G, 0, AbstractC480029j.A02(interfaceC881248q));
        return AbstractC165607oQ.A0Y(c22830AsOA06.A2N(), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA05;
        U9Q u9q;
        U9Q u9q2;
        C39195Iiq c39195Iiq;
        ThreadKey threadKey;
        C24750yX.A0G(c479229a, 0);
        C2S1.A00(c479229a, new C123285rG());
        C29Y c29y = C29X.A02;
        C26T c26tA052 = null;
        C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, 0)), AbstractC165607oQ.A0r(0, AbstractC480029j.A01(c479229a)), 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190014));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A07 ? A05(DFH.A01(this, 28), this.A00, c2h4A0V, EnumC84673wg.A0C, C29V.A04, AbstractC480029j.A08(c2h4A0V, 2132033801), AbstractC480029j.A08(c2h4A0V, 2132033801)) : null);
        if (this.A06) {
            FbUserSession fbUserSession = this.A00;
            View.OnClickListener onClickListenerA01 = DFH.A01(this, 27);
            C40926JYf c40926JYf = this.A02;
            if (c40926JYf != null && (threadKey = (c39195Iiq = c40926JYf.A01).A0d) != null) {
                C22470AmA.A00(EnumC26024CNy.COMPOSER_MEDIA_PICKER_ADD_BUTTON, C18O.A1W(c39195Iiq.A0i, C0RG.A01) ? EnumC26018CNs.ALBUM_VIEWER : EnumC26018CNs.MEDIA_PICKER, threadKey, AbstractC22357AkI.A0Y(c39195Iiq.A0L), "impression", 0, 0L);
            }
            String str = this.A04;
            if (this.A09) {
                u9q = this.A01;
                u9q2 = C29V.A0G;
            } else {
                u9q = EnumC84673wg.A0C;
                u9q2 = C29V.A04;
            }
            c26tA05 = A05(onClickListenerA01, fbUserSession, c2h4A0V, u9q, u9q2, str, str);
        } else {
            c26tA05 = null;
        }
        c2h4A0V.A00(c26tA05);
        if (this.A08) {
            FbUserSession fbUserSession2 = this.A00;
            View.OnClickListener onClickListenerA012 = DFH.A01(this, 29);
            String str2 = this.A05;
            c26tA052 = A05(onClickListenerA012, fbUserSession2, c2h4A0V, this.A01, C29V.A0G, str2, str2);
        }
        c2h4A0V.A00(c26tA052);
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0L);
    }
}
