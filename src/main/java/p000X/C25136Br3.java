package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Br3 */
/* loaded from: classes6.dex */
public final class C25136Br3 extends C1H4 {
    public int A00;
    public EnumC131656Hr A01;
    public FbUserSession A02;
    public InterfaceC30144EAe A03;
    public EAV A04;
    public C26892ClG A05;
    public C21D A06;
    public CKX A07;
    public C42261tN A08;
    public MigColorScheme A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public boolean A0C;
    public boolean A0D;

    public static final void A05(C2KL c2kl, C22833AsR c22833AsR, C25136Br3 c25136Br3) {
        C2KN c2kn = C2KN.A08;
        c22833AsR.A06(null, c25136Br3.A01, c2kn, C2KO.A0i, C2KS.A0w, c2kl, null, null, "suggestions", "pymk_messenger_friend_requests_left_nav", AbstractC22355AkG.A0s(c25136Br3.A06));
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x02cc  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c120995n2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A09;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22833AsR c22833AsR = (C22833AsR) C272118f.A01(82512);
        FbUserSession fbUserSession = this.A02;
        EnumC34121dP enumC34121dP = AbstractC22358AkJ.A1Y() ? EnumC34121dP.A02 : EnumC34121dP.A05;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2T(this.A09);
        c93934aXA05.A2S(2132030341);
        c93934aXA05.A2U(enumC34121dP);
        C28261DSh.A03(c93934aXA05, this, 149);
        C28261DSh c28261DShA00 = C28261DSh.A00(this, MapboxConstants.ANIMATION_DURATION_SHORT);
        C93914aV c93914aV = c93934aXA05.A01;
        c93914aV.A07 = c28261DShA00;
        if (this.A07 != CKX.A0G && enumC34121dP == EnumC34121dP.A05) {
            C42261tN c42261tN = this.A08;
            c93914aV.A03 = c42261tN != null ? ((C4C0) c42261tN).A00 : null;
        }
        c93934aXA05.A2a(zA1b);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        String[] strArr = {AbstractC480029j.A08(c2h4A0V, 2132030364), AbstractC480029j.A08(c2h4A0V, 2132030377)};
        C120685mW c120685mW = new C120685mW();
        int i = 0;
        do {
            c120685mW.A03(strArr[i]);
            i++;
        } while (i < 2);
        c2h4A0V.A00(new C120725mb(null, null, EnumC44251wz.A04, null, this.A09, EnumC120715ma.A03, new DSU(fbUserSession, c22833AsR, this), c120685mW.A00(), -1, true, zA1b, zA1b));
        int i2 = this.A00;
        C2JI.A00(c479229a, new C29678DwX(32, this, c22833AsR), AnonymousClass001.A1Z(i2));
        if (i2 == 0) {
            if (this.A0C) {
                c120995n2 = new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null);
            } else if (this.A0A.isEmpty()) {
                C29X c29xA0J = AbstractC22363AkO.A0J(C61672qw.A00(null, C0RG.A01, 80.0f, zA1b ? 1 : 0), EnumC45451zD.A06, zA1b ? 1 : 0);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132022902);
                C29T c29t = C29T.A0C;
                C29V c29v = C29V.A0B;
                MigColorScheme migColorScheme2 = this.A09;
                C29W c29w = C29W.A02;
                C29X c29xA0L = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, zA1b ? 1 : 0);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0L, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, C29T.A02, migColorScheme2, null, AbstractC480029j.A08(c2h4A0V2, 2132022901), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                c120995n2 = C2H5.A07(c41681s62, c2h4A0V2, c29xA0J);
            } else {
                DNR dnr = new DNR(fbUserSession, this);
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                C120905mt c120905mt = new C120905mt();
                C4GG c4ggA0e = C18N.A0e(this.A0A);
                while (c4ggA0e.hasNext()) {
                    C122265pH c122265pH = (C122265pH) c4ggA0e.next();
                    c120905mt.A02(new C25216BsT(fbUserSession, this.A03, c122265pH, dnr, this.A09, num), c122265pH.A06);
                }
                c120995n2 = new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
            }
            c2h4A0V.A00(c120995n2);
        } else if (i2 == 1) {
            c2h4A0V.A00(new C25083BqC(fbUserSession, null, this.A09, C29313Dqc.A00, new C29102DnB(this, 7), C29314Dqd.A00, zA1b, zA1b));
            if (!this.A0D) {
                long jA042 = AbstractC165617oR.A04();
                C4FK c4fk2 = C120885mr.A0S;
                AnonymousClass050 anonymousClass0502 = c41681s62.A03.A01;
                C77983jn c77983jn2 = anonymousClass0502.A02;
                boolean z2 = anonymousClass0502.A0Y;
                C120905mt c120905mt2 = new C120905mt();
                Object objA01 = C272118f.A01(82512);
                C4GG c4ggA0e2 = C18N.A0e(this.A0B);
                while (c4ggA0e2.hasNext()) {
                    C22614AoY c22614AoY = (C22614AoY) c4ggA0e2.next();
                    c120905mt2.A02(new C25219BsW(fbUserSession, this.A04, c22614AoY, this.A06, new DNW(1, fbUserSession, objA01, this), this.A09, C0RG.A0N, -1), c22614AoY.A06);
                }
                c120995n2 = new C120995n2(c4fk2, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn2, AbstractC165617oR.A02(c2h4A0V, jA042), z2), c120905mt2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
            }
            c2h4A0V.A00(c120995n2);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
