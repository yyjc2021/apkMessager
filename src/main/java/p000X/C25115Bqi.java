package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01925;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqi */
/* loaded from: classes6.dex */
public final class C25115Bqi extends C1H4 {
    public final Integer A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final C187068r8 A04;
    public final Integer A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C25115Bqi(FbUserSession fbUserSession, C187068r8 c187068r8, Integer num, Integer num2, String str, int i, int i2, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A04 = c187068r8;
        this.A00 = num;
        this.A06 = str;
        this.A01 = i;
        this.A02 = i2;
        this.A07 = true;
        this.A08 = z;
        this.A09 = true;
        this.A0A = z2;
        this.A05 = num2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0K;
        IK7 ik7;
        C1GB c25271BtR;
        HUJ hujA2N;
        int iIntValue;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29675DwU.A00(this, 16));
        Integer num = this.A00;
        boolean z = false;
        String str = this.A06;
        C2JI.A00(c479229a, new C22688Apo(40, c2jgA00, this), new Object[]{num, str});
        boolean z2 = this.A08;
        if (z2 && this.A0A && (str == null || str.length() == 0)) {
            z = true;
        }
        if (z2) {
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C24070BZr c24070BZrA05 = C22537AnH.A05(c2h4A0V.A00);
            Integer num2 = this.A05;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                boolean zA1X = C18N.A1X(C1CO.A03(), 72340821361563537L);
                iIntValue = C01925.meta_ai_animations_conversion_kf_mai_100dp_ambientspin;
                if (zA1X) {
                    iIntValue = C01925.gen_ai_assets_meta_fast_rotation_thick_kf_700;
                }
            }
            c24070BZrA05.A2O(iIntValue);
            AbstractC22356AkH.A1C(c24070BZrA05);
            c24070BZrA05.A0v(4.0f);
            c24070BZrA05.A0w(6.0f);
            c24070BZrA05.A0t(z ? 6.0f : 8.0f);
            c24070BZrA05.A0G();
            c24070BZrA05.A17(2132030944);
            AbstractC165607oQ.A1M(c24070BZrA05);
            C24070BZr.A07(c24070BZrA05, 8);
            c24070BZrA05.A0D();
            anonymousClass271A0K = AbstractC22355AkG.A0K(c24070BZrA05.A00, c41681s6, c2h4A0V);
        } else {
            anonymousClass271A0K = null;
        }
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "AiBotTypingIndicatorComponent.row_transition");
        c51932RwA00.A03(C2IU.A03);
        AbstractC165607oQ.A1R(c51932RwA00, 180);
        c51932RwA00.A01(0.5f);
        c51932RwA00.A02(1.0f);
        C2S1.A00(c479229a, c51932RwA00);
        if (z) {
            C29Y c29y = C29X.A02;
            C41681s6 c41681s62 = c479229a.A06;
            return AbstractC165647oU.A0O(anonymousClass271A0K, c41681s62, AbstractC165627oS.A0X(c41681s62, null, EnumC51922Rv.LOCAL, "AiBotTypingIndicatorComponent.row_transition"), AbstractC22358AkJ.A0n(C0RG.A00, this.A01));
        }
        if (this.A07) {
            Integer num3 = (Integer) c2jgA00.A00();
            int i = this.A02;
            C24305Bde c24305Bde = new C24305Bde();
            c24305Bde.A01 = num3;
            c24305Bde.A00 = i;
            c24305Bde.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ik7 = c24305Bde;
        } else {
            FbUserSession fbUserSession = this.A03;
            C24750yX.A0G(fbUserSession, 1);
            IK7 ik72 = new IK7();
            ik72.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ik7 = ik72;
        }
        if (this.A09) {
            C39014Iem c39014IemA0o = AbstractC22362AkN.A0o();
            c39014IemA0o.A02(0.7f);
            C40832JUj c40832JUjA00 = c39014IemA0o.A00();
            C24750yX.A0C(c40832JUjA00);
            c25271BtR = new C25271BtR(ik7, null, c40832JUjA00, C29992E4h.A00);
        } else {
            c25271BtR = null;
        }
        if (z2) {
            hujA2N = null;
        } else {
            C187068r8 c187068r8 = this.A04;
            c187068r8.A21(AnonymousClass277.START, 2132344837);
            c187068r8.A1r(AnonymousClass277.END);
            hujA2N = c187068r8.A2N();
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, C0RG.A00, this.A01, 2);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA00 = c29xA0Q.A00(z2 ? C61682qx.A00(null, C0RG.A02, 0, jA0G) : C61682qx.A00(null, C0RG.A1G, 0, jA0G));
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(anonymousClass271A0K, c41681s63);
        if (z2) {
            if (c25271BtR == null) {
                c25271BtR = ik7;
            }
            c2h4A0O.A00(c25271BtR);
        }
        return AbstractC165617oR.A0J(hujA2N, c41681s63, c2h4A0O, c29xA00);
    }
}
