package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequence;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequenceViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Bof, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24988Bof extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C26781CjS A02;
    public MigColorScheme A03;
    public List A04;

    public static int A05(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            default:
                return 2;
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC34131dQ enumC34131dQ;
        C24750yX.A0G(c479229a, 0);
        List<AdminAssistCommandSequenceViewModel> list = this.A04;
        if (list == null || list.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, AbstractC165607oQ.A0f(iBHB), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C26781CjS c26781CjS = this.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s62);
        c79063luA0f.A0H();
        c79063luA0f.A2L("");
        AbstractC165617oR.A1H(c79063luA0f, EnumC45451zD.A04);
        AbstractC22356AkH.A1K(c79063luA0f);
        AbstractC22353AkE.A1G(c79063luA0f, migColorScheme);
        c79063luA0f.A2Y(migColorScheme);
        AbstractC22356AkH.A1L(c79063luA0f, C29961E3c.A00(c26781CjS, 6));
        AbstractC22353AkE.A1L(c2h4A0V, c79063luA0f);
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        c2SdA05.A2a(true);
        c2SdA05.A0Z(1.0f);
        c2SdA05.A0Y(1.0f);
        AbstractC22352AkD.A1I(c41681s62);
        C25591Bz5 c25591Bz5 = new C25591Bz5();
        c25591Bz5.A00 = fbUserSession;
        c25591Bz5.A01 = migColorScheme;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (AdminAssistCommandSequenceViewModel adminAssistCommandSequenceViewModel : list) {
            AdminAssistCommandSequence adminAssistCommandSequence = adminAssistCommandSequenceViewModel.A00;
            if (adminAssistCommandSequence == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int i = adminAssistCommandSequence.A01;
            if (i == A05(num2)) {
                enumC34131dQ = EnumC34131dQ.A51;
            } else {
                if (i != A05(num) && i != A05(C0RG.A0C)) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                enumC34131dQ = EnumC34131dQ.A4B;
            }
            Drawable drawableA0A = AbstractC93754aD.A0O().A0A(enumC34131dQ, migColorScheme.BCP());
            C24750yX.A0F(drawableA0A);
            C5D2 c5d2A00 = C27592CyD.A00(drawableA0A, null, "", migColorScheme.BCP(), migColorScheme.BHB());
            C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
            AbstractC22355AkG.A1S(c1083656wA0W, AbstractC26530CfE.A00(migColorScheme, "", adminAssistCommandSequenceViewModel.A01));
            c1083656wA0W.A03 = c5d2A00;
            c1083656wA0W.A08(adminAssistCommandSequence.A03);
            AbstractC22743Aqr.A02(c1083656wA0W, adminAssistCommandSequence.A04);
            c1083656wA0W.A04(EnumC1083756x.MEDIUM);
            DRR.A00(c1083656wA0W, c26781CjS, adminAssistCommandSequenceViewModel, 7);
            arrayListA1R.add(c1083656wA0W.A00());
        }
        c25591Bz5.A02 = ImmutableList.copyOf((Collection) arrayListA1R);
        c2SdA05.A2W(c25591Bz5);
        AbstractC22358AkJ.A1L(new C2SW(), new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false), c2SdA05);
        c2h4A0V.A00(c2SdA05.A2N());
        Integer num3 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(null, num3, 0.0f, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22363AkO.A0J(c29xA00, enumC45451zD, 0), AbstractC22353AkE.A0l(0, jA05), 0, C18O.A05(enumC45451zD2));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132018063);
        int i2 = this.A00;
        boolean zA1T = C18O.A1T(i2);
        C22978Aup c22978AupA05 = C22977Auo.A05(AbstractC22352AkD.A0M(new C25098BqR(C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(C0RG.A0F, Boolean.valueOf(C18O.A1T(i2)), 2), num, 1.0f, 1), num3, 0.0f, 1), C29V.A0B, DSI.A01(this, 30), EnumC94054aj.A02, migColorScheme, strA08, null, null, null, zA1T), c2h4A0V2));
        c22978AupA05.A2Q(migColorScheme);
        c22978AupA05.A0Z(0.0f);
        c22978AupA05.A0Y(1.0f);
        c22978AupA05.A2S(AbstractC480029j.A08(c2h4A0V2, 2132018071));
        AbstractC93744aC.A1E(c22978AupA05, enumC45451zD2);
        c22978AupA05.A0Y(1.0f);
        c22978AupA05.A01.A00 = DFG.A00(this, 42);
        AbstractC165627oS.A1I(c22978AupA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0K);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
