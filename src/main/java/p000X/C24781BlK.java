package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlK */
/* loaded from: classes6.dex */
public final class C24781BlK extends C1H4 {
    public Context A00;
    public FbUserSession A01;
    public E6M A02;
    public ThreadKey A03;
    public MigColorScheme A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, C29673DwS.A00(this, 21));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29262Dpn.A00);
        C2JI.A00(c479229a, C22408Al8.A08(c2jgA00, c2jgA002, 21), new Object[]{c2jgA002});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(null, 56.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026897);
        C29T c29t = C29T.A0C;
        long jFloatToRawIntBits = Float.floatToRawIntBits(AbstractC165607oQ.A03(c29t)) | 9221683186994511872L;
        MigColorScheme migColorScheme = this.A04;
        int iB7S = migColorScheme.B7S();
        Typeface typefaceA0E = AbstractC22360AkL.A0E(c2h4A0V2, c29t);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(C61692qy.A01(null, num, c28u, 1), C0RG.A01, 1.0f, 1);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA08, 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jFloatToRawIntBits);
        AbstractC165647oU.A0r(typefaceA0E, c2h4A0V2, c2imA0Y, jA04);
        AbstractC22363AkO.A1M(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA00, c2imA0Y);
        C79063lu c79063luA05 = C79053lt.A05(c41681s63);
        c79063luA05.A2R(this.A01);
        c79063luA05.A2S(EnumC34141dR.A16);
        c79063luA05.A2Q();
        c79063luA05.A2Y(migColorScheme);
        c79063luA05.A1o(c28u);
        AbstractC22356AkH.A1L(c79063luA05, C22557Anc.A01(this, 49));
        c79063luA05.A1y(AnonymousClass277.END, 16);
        c79063luA05.A2L("Close bottomsheet button");
        AbstractC22359AkK.A1J(c79063luA05.A2O(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0J);
        FbUserSession fbUserSession = this.A01;
        String strA0k = C18O.A0k(C1CO.A08(), 36889177752799056L);
        C273418w c273418wA0T = AbstractC22354AkF.A0T();
        int i = AbstractC165627oS.A1Y(c2jgA00) ? 2132026904 : 2132026905;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
        String strA09 = AbstractC480029j.A09(c2h4A0V, AbstractC93744aC.A0k(resourcesA09, 2132026101), i);
        String strA092 = AbstractC480029j.A09(c2h4A0V, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132026900);
        EFW efwA0p = AbstractC165627oS.A0p();
        Context contextA00 = AbstractC480329m.A00(c2h4A0V);
        MigColorScheme migColorScheme2 = this.A04;
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(contextA00, new ViewOnClickListenerC27916DEp(c273418wA0T, this, strA0k, 2), migColorScheme2, num);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) strA09);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) strA092);
        spannableStringBuilder.setSpan(abstractC30254EFdA01, strA09.length() + 1, spannableStringBuilder.length(), 33);
        DAl dAlA01 = DAl.A01();
        dAlA01.A08(AbstractC480029j.A09(c2h4A0V, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132026906));
        dAlA01.A02 = AbstractC22743Aqr.A01(spannableStringBuilder, 2);
        dAlA01.A07 = migColorScheme2;
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C27274Crm c27274Crm = new C27274Crm(c2h4A0V, c2jgA002, c2jgA00, this);
        C5BH c5bh = new C5BH(zA1Y);
        c5bh.A02 = zA1Y;
        c5bh.A00 = c27274Crm;
        c5bh.A01 = "Toggle to enable or disable Messenger updates";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dAlA01.A05 = c5bh;
        InterfaceC163557ke interfaceC163557keA05 = dAlA01.A05();
        C24750yX.A0K(interfaceC163557keA05, "null cannot be cast to non-null type com.facebook.mig.listitem.small.MigSmallListItem");
        AbstractC272018e.A05(49622);
        C25292Btt c25292BttA00 = C1086558m.A00(fbUserSession, c41681s62, (C1086658n) interfaceC163557keA05);
        C24750yX.A0C(c25292BttA00);
        long jA05 = AbstractC165617oR.A05();
        Integer num2 = C0RG.A1O;
        AbstractC165627oS.A1I(c25292BttA00, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61682qx.A00(null, num2, 0, jA05));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132026901);
        C29T c29t2 = C29T.A03;
        long jA042 = AbstractC22363AkO.A04(AbstractC165607oQ.A03(c29t2));
        int iBCT = this.A04.BCT();
        int style = AbstractC22360AkL.A0E(c2h4A0V, c29t2).getStyle();
        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A1G, 0, AbstractC165617oR.A06()), AbstractC165607oQ.A0s(num2, 0, jA05), 0, jA05);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        C29W c29w = C29W.A05;
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s62, strA082, 0, iBCT);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y2, style, jA042);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y2, jA04);
        AbstractC165637oT.A1G(c2imA0Y2, c29w, false);
        c2imA0Y2.A2T();
        c2imA0Y2.A33(null);
        AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V, c2imA0Y2, jA04), true, false);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0K, c2imA0Y2);
        Context context = this.A00;
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C40321pS c40321pS = (C40321pS) AbstractC272018e.A07(context, 16689);
        ThreadKey threadKey = this.A03;
        boolean z = !c40321pS.A02(C2PZ.A00(threadKey)).A02();
        EnumC34131dQ enumC34131dQ = z ? EnumC34131dQ.A15 : EnumC34131dQ.A14;
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132026899);
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132026898);
        if (z) {
            strA084 = c40321pS.A06(c40321pS.A02(threadKey));
        }
        Function0 function0 = this.A07;
        MigColorScheme migColorScheme3 = this.A04;
        C57C c57cA02 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme3, "Mute Icon", 0);
        C58H c58hA05 = C58G.A05(c2h4A0V.AgU());
        DAl dAlA012 = DAl.A01();
        dAlA012.A03 = c57cA02;
        dAlA012.A08(strA083);
        dAlA012.A07(strA084);
        dAlA012.A07 = migColorScheme3;
        dAlA012.A04 = new DRR(function0, this, 4);
        c2h4A0V.A00(DAl.A00(c58hA05, dAlA012));
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1h;
        String strA085 = AbstractC480029j.A08(c2h4A0V, 2132026903);
        String strA086 = AbstractC480029j.A08(c2h4A0V, 2132026902);
        Function0 function02 = this.A08;
        MigColorScheme migColorScheme4 = this.A04;
        C57C c57cA022 = AbstractC27822D5y.A02(enumC34131dQ2, migColorScheme4, "Report icon", 0);
        C58H c58hA052 = C58G.A05(c2h4A0V.AgU());
        DAl dAlA013 = DAl.A01();
        dAlA013.A03 = c57cA022;
        dAlA013.A08(strA085);
        dAlA013.A07(strA086);
        dAlA013.A07 = migColorScheme4;
        dAlA013.A04 = new DRR(function02, this, 4);
        return AbstractC165617oR.A0H(DAl.A00(c58hA052, dAlA013), c41681s6, c2h4A0V);
    }
}
