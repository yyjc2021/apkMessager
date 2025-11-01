package p000X;

import android.text.Layout;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bo9 */
/* loaded from: classes6.dex */
public final class C24956Bo9 extends C1H4 {
    public final LiveData A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final CharSequence A03;

    public C24956Bo9(LiveData liveData, FbUserSession fbUserSession, MigColorScheme migColorScheme, CharSequence charSequence) {
        C18Q.A0W(fbUserSession, charSequence, migColorScheme);
        this.A01 = fbUserSession;
        this.A03 = charSequence;
        this.A02 = migColorScheme;
        this.A00 = liveData;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        LiveData liveData = this.A00;
        InterfaceC89114Dn interfaceC89114Dn = liveData != null ? (InterfaceC89114Dn) AbstractC41083Jbs.A00(liveData, c479229a) : null;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        if ((interfaceC89114Dn != null ? interfaceC89114Dn.BeV() : null) == C21n.A04) {
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A0T(c41681s6, AbstractC165627oS.A0V(c41681s6));
        }
        MigColorScheme migColorScheme = this.A02;
        C29V c29v = C29V.A0B;
        int iCsG = migColorScheme.CsG(c29v);
        C41681s6 c41681s62 = c479229a.A06;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0M = AbstractC22363AkO.A0M(null, enumC45451zD, 0);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0M, num, 100.0f, 0);
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s63);
        c2ggA05.A2P(iCsG);
        c2ggA05.A2S(c45761zkA0O.A05(EnumC34131dQ.A6G, EnumC45771zl.SIZE_24));
        c2ggA05.A0a(18.0f);
        c2ggA05.A0p(18.0f);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 242.0d, 0);
        C28u c28u2 = C28u.CENTER;
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        CharSequence charSequence = this.A03;
        C29T c29t = C29T.A04;
        c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, true, true, false, false, false, false));
        c2h4A0V.A00(C2H5.A0g(c41681s63, c2h4A0V2, c29xA0O, null, null, c28u2, enumC49622Gn, enumC25949CKv, false));
        c6g4A05.A2d(C2H5.A0h(c41681s62, c2h4A0V, c29xA00, c28u));
        AbstractC165617oR.A1J(c6g4A05, enumC45451zD, AnonymousClass277.ALL);
        c6g4A05.A2U(0.0f);
        c6g4A05.A2S(AbstractC165607oQ.A02(enumC45451zD));
        c6g4A05.A2X(migColorScheme.BHB());
        c6g4A05.A2W(migColorScheme.Ab7());
        AbstractC49322Fi.A00(c6g4A05, C61672qw.A00(null, num, 100.0f, 0));
        return c6g4A05.A2N();
    }
}
