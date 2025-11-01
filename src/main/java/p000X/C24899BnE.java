package p000X;

import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01903;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.BnE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24899BnE extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("QuicksilverNavBarAvatarSpec");
    public FbUserSession A00;
    public C29X A01;

    /* JADX WARN: Removed duplicated region for block: B:34:0x010e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Integer num;
        C1GB c1gbA0F;
        C48215Mw4 c48215Mw4;
        CharSequence charSequenceA0j;
        C24750yX.A0G(c479229a, 0);
        ((C1c5) C272118f.A01(66025)).A00();
        FbUserSession fbUserSession = this.A00;
        C27190CqL c27190CqL = new C27190CqL(fbUserSession);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29563Dug.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22464Am4(c27190CqL, 49));
        C2JG c2jgA003 = C2JB.A00(c479229a, C29564Duh.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29566Duj.A00);
        C2JG c2jgA005 = C2JB.A00(c479229a, C29565Dui.A00);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "avatar_tap_animation");
        c51932RwA00.A03(C2IU.A03);
        AbstractC22358AkJ.A14(new DecelerateInterpolator(), c479229a, c51932RwA00, MapboxConstants.ANIMATION_DURATION_SHORT);
        C2JI.A00(c479229a, new C22687Apn(20, c2jgA002, this, c2jgA00, c27190CqL), AbstractC22352AkD.A1a());
        if (C18N.A1X(c27190CqL.A01, 72343166414038664L)) {
            try {
                NH0 nh0 = ((C47838Mp9) C273418w.A0D(C27791Ba.A00(AbstractC480329m.A00(c479229a), 132801))).A00;
                C24750yX.A0C(nh0);
                c48215Mw4 = nh0.A09;
            } catch (Exception e) {
                ((NP2) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 132782)).A0L("exception_message", "Failed to check Horizon profile selection", e);
            }
            if ((c48215Mw4 != null ? c48215Mw4.A0A : null) != EnumC46636MIs.HORIZON) {
                num = C0RG.A01;
            } else if (AbstractC165627oS.A1Y(c2jgA003)) {
                num = C0RG.A0C;
            } else {
                Object objA00 = c2jgA002.A00();
                EnumC25926CJy enumC25926CJy = EnumC25926CJy.A02;
                if (objA00 == enumC25926CJy && (charSequenceA0j = AbstractC22352AkD.A0j(c2jgA00)) != null && !AbstractC18130li.A0Q(charSequenceA0j)) {
                    try {
                        NH0 nh02 = ((C47838Mp9) C273418w.A0D(C27791Ba.A00(AbstractC480329m.A00(c479229a), 132801))).A00;
                        C24750yX.A0C(nh02);
                        if (nh02.A0E == C0RG.A01) {
                            num = C0RG.A00;
                        }
                    } catch (Exception unused) {
                    }
                }
                if (c2jgA002.A00() == enumC25926CJy) {
                    try {
                        NH0 nh03 = ((C47838Mp9) C273418w.A0D(C27791Ba.A00(AbstractC480329m.A00(c479229a), 132801))).A00;
                        C24750yX.A0C(nh03);
                        if (nh03.A0E == C0RG.A01) {
                            if (c2jgA002.A00() != EnumC25926CJy.A03 || c2jgA002.A00() != EnumC25926CJy.A05) {
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    num = C0RG.A0C;
                } else {
                    if (c2jgA002.A00() != EnumC25926CJy.A03) {
                    }
                    num = C0RG.A0C;
                }
            }
        }
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            String strA0q = AbstractC22352AkD.A0q(c2jgA00);
            if (strA0q != null) {
                C1076953w c1076953wA03 = C5LL.A03(C5LL.A01(C0C4.A04(strA0q), null), C5LL.A01(C0C4.A04(strA0q), null));
                C53F c53fA0G = AbstractC22352AkD.A0G(AbstractC22364AkP.A0F());
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61672qw.A00(null, C0RG.A0Y, AbstractC165627oS.A1Y(c2jgA005) ? 0.5f : 1.0f, 2);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C29X c29xA01 = C61692qy.A01(AbstractC22360AkL.A0W(AbstractC165627oS.A0X(c41681s62, c29xA00, EnumC51922Rv.LOCAL, "avatar_tap_animation"), new C22428AlS(15, c2jgA003, c2jgA004, c2h4A0V, this), 2), C0RG.A04, C29976E3r.A01(c2jgA005, 29), 2);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
                c53eA0L.A2T(A02);
                c53eA0L.A2S(c1076953wA03);
                c53eA0L.A2R(c53fA0G);
                c53eA0L.A1Q(AbstractC480329m.A00(c2h4A0V2).getDrawable(C01903.round_profile_placeholder_blue));
                c53eA0L.A1J(100);
                c53eA0L.A19(100);
                AbstractC22356AkH.A1B(c53eA0L, c2h4A0V2);
                c1gbA0F = C2H5.A0F(c41681s62, c2h4A0V2, c29xA01);
            }
            return C2H5.A0Y(c41681s6, c2h4A0V, c29x);
        }
        if (iIntValue != 2) {
            c1gbA0F = new C25152BrJ(fbUserSession, null, false);
        } else {
            C29Y c29y2 = C29X.A02;
            C29X c29xA002 = C61672qw.A00(null, C0RG.A0Y, AbstractC165627oS.A1Y(c2jgA005) ? 0.5f : 1.0f, 2);
            C41681s6 c41681s63 = c2h4A0V.A00;
            C29X c29xA012 = C61692qy.A01(AbstractC22360AkL.A0W(AbstractC165627oS.A0X(c41681s63, c29xA002, EnumC51922Rv.LOCAL, "loading_tap_animation"), E21.A00, 2), C0RG.A04, C29976E3r.A01(c2jgA005, 30), 2);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C53E c53eA0L2 = AbstractC22353AkE.A0L(c2h4A0V3);
            c53eA0L2.A2T(A02);
            AbstractC22358AkJ.A19(c53eA0L2, AbstractC165607oQ.A0E(), C53V.A05);
            c53eA0L2.A1Q(AbstractC480329m.A00(c2h4A0V3).getDrawable(C01903.round_profile_placeholder_blue));
            c53eA0L2.A1J(100);
            c53eA0L2.A19(100);
            AbstractC22356AkH.A1B(c53eA0L2, c2h4A0V3);
            c1gbA0F = C2H5.A0F(c41681s63, c2h4A0V3, c29xA012);
        }
        c2h4A0V.A00(c1gbA0F);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29x);
    }
}
