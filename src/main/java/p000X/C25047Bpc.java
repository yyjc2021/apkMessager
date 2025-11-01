package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Bpc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25047Bpc extends C1H4 {
    public FbUserSession A00;
    public C27281Cru A01;
    public MigColorScheme A02;
    public Note A03;
    public C51262Oq A04;
    public User A05;
    public boolean A06;

    public static void A05(C2H4 c2h4, C2IM c2im, CharSequence charSequence) {
        c2im.A34(charSequence);
        c2im.A0r(12.0f);
        c2h4.A00(c2im.A2N());
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        String strA02;
        String strA0y;
        String strA0y2;
        Note noteA00;
        Note noteA002;
        C24750yX.A0G(c479229a, 0);
        Resources resourcesA0E = AbstractC93754aD.A0E();
        Object objA0c = AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 65901);
        C78543ks c78543ksA0O = AbstractC22358AkJ.A0O();
        Object objA0c2 = AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 68269);
        FbUserSession fbUserSession = this.A00;
        C51282Os c51282Os = (C51282Os) AbstractC29061Hl.A06(fbUserSession, 16785);
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        int i = 2;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93994ad c93994adA05 = C93974ab.A05(c41681s62);
        c93994adA05.A2P(fbUserSession);
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A0G = false;
        c93994adA05.A2R(migColorScheme);
        User user = this.A05;
        Note note = this.A03;
        Name name = user.A0a;
        String strA00 = name.A00();
        String strA022 = null;
        if (strA00 == null || strA00.length() == 0) {
            c1gbA2N = null;
        } else {
            EnumC51172Oe enumC51172OeA03 = c51282Os.A03(user, Integer.MAX_VALUE, true);
            C24750yX.A0C(enumC51172OeA03);
            InterfaceC17960lN interfaceC17960lN2 = (InterfaceC17960lN) C272118f.A01(131160);
            C58H c58hA05 = C58G.A05(c41681s62);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A08 = c36571hz.A0S(user, enumC51172OeA03);
            String strA002 = name.firstName;
            if (strA002 == null) {
                strA002 = name.A00();
            }
            c1083656wA0c.A08(strA002);
            if (note != null && (noteA002 = note.A00(interfaceC17960lN2)) != null) {
                strA022 = noteA002.A02(resourcesA0E);
            }
            c1083656wA0c.A07(strA022);
            c1083656wA0c.A04 = new C22959AuW(16, objA0c, objA0c2, user);
            AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
            c1gbA2N = c58hA05.A2N();
        }
        c93974ab.A04 = c1gbA2N;
        c93994adA05.A2T(C28261DSh.A00(this, 160));
        c2h4A0V.A00(c93994adA05.A2N());
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 12.0d, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2IM c2imA05 = C2IK.A05(c41681s63, 0);
        c2imA05.A34(AbstractC10760Rg.A0Z("User name: ", name.A00()));
        c2imA05.A0r(12.0f);
        c2h4A0V2.A00(c2imA05.A2N());
        A05(c2h4A0V2, C2IK.A05(c41681s63, 0), AbstractC10760Rg.A0Z("User id: ", user.A17));
        C2IM c2imA052 = C2IK.A05(c41681s63, 0);
        if (note == null || (noteA00 = note.A00(interfaceC17960lN)) == null || (strA02 = noteA00.A02(resourcesA0E)) == null) {
            strA02 = "(none)";
        }
        A05(c2h4A0V2, c2imA052, AbstractC10760Rg.A0Z("Rich status: ", strA02));
        C2IM c2imA053 = C2IK.A05(c41681s63, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Is online: ");
        C51262Oq c51262Oq = this.A04;
        A05(c2h4A0V2, c2imA053, AnonymousClass001.A0b(c51262Oq != null ? Boolean.valueOf(c51262Oq.A08) : "(none)", sbA0k));
        C2IM c2imA054 = C2IK.A05(c41681s63, 0);
        if (c51262Oq != null) {
            long jConvert = TimeUnit.MILLISECONDS.convert(c51262Oq.A03, TimeUnit.SECONDS);
            strA0y = jConvert <= 0 ? "" : AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A0W, jConvert);
        } else {
            strA0y = "(none)";
        }
        A05(c2h4A0V2, c2imA054, AbstractC10760Rg.A0Z("Last active time: ", strA0y));
        C2IM c2imA055 = C2IK.A05(c41681s63, 0);
        if (c51262Oq != null) {
            long j = c51262Oq.A04;
            strA0y2 = j <= 0 ? "" : AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A0W, j);
        } else {
            strA0y2 = "(none)";
        }
        A05(c2h4A0V2, c2imA055, AbstractC10760Rg.A0Z("Last updated time: ", strA0y2));
        C2IM c2imA056 = C2IK.A05(c41681s63, 0);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Capability: ");
        A05(c2h4A0V2, c2imA056, AnonymousClass001.A0b(c51262Oq != null ? Long.valueOf(c51262Oq.A01) : "(none)", sbA0k2));
        A05(c2h4A0V2, C2IK.A05(c41681s63, 0), AbstractC10760Rg.A1D("Is additional contact: ", this.A06));
        Note noteA003 = note != null ? note.A00(interfaceC17960lN) : null;
        C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s63);
        c24068BZpA06.A2R(migColorScheme);
        if (noteA003 != null) {
            c24068BZpA06.A2T("Remove Status");
            c24068BZpA06.A2M(true);
        } else {
            c24068BZpA06.A2T("Inject Status");
            c24068BZpA06.A2M(true);
            i = 3;
        }
        AbstractC165617oR.A1L(c24068BZpA06, new C22554AnZ(this, i));
        AbstractC165627oS.A1I(c24068BZpA06.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0P);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
