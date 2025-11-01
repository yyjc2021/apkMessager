package p000X;

import android.accounts.Account;
import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.contactacquisition.GmailAcquisitionBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes7.dex */
public final class ExD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GmailAcquisitionBottomSheetDialogFragment A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public ExD() {
        super("GmailAcquisitionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -334106531) {
            GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = ((ExD) c89744Gn.A00.A01).A01;
            gmailAcquisitionBottomSheetDialogFragment.A04.get();
            AnonymousClass066.A00(gmailAcquisitionBottomSheetDialogFragment.A02);
            gmailAcquisitionBottomSheetDialogFragment.A0z();
            return null;
        }
        if (i == 239212245) {
            C4AQ c4aq = c89744Gn.A00.A01;
            String str = (String) c89744Gn.A03[0];
            GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment2 = ((ExD) c4aq).A01;
            gmailAcquisitionBottomSheetDialogFragment2.A04.get();
            AnonymousClass066.A00(gmailAcquisitionBottomSheetDialogFragment2.A02);
            C34820Gfu c34820Gfu = gmailAcquisitionBottomSheetDialogFragment2.A03;
            if (c34820Gfu != null) {
                c34820Gfu.ABM();
            }
            Account accountA00 = ((C44984LFy) gmailAcquisitionBottomSheetDialogFragment2.A06.get()).A00(str);
            if (accountA00 != null) {
                GmailAcquisitionBottomSheetDialogFragment.A06(accountA00, gmailAcquisitionBottomSheetDialogFragment2, str);
                return null;
            }
            GmailAcquisitionBottomSheetDialogFragment.A0C(gmailAcquisitionBottomSheetDialogFragment2, 2132024964);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Object obj;
        GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = this.A01;
        MigColorScheme migColorScheme = this.A02;
        Context context = c41681s6.A0C;
        G4v g4v = (G4v) AbstractC272018e.A07(context, 99290);
        C1BN.A0G(AbstractC272018e.A09(g4v.A05, 65552));
        if (((LFt) g4v.A01.get()).A02().isEmpty() || (obj = ((LFt) g4v.A01.get()).A02().get(0)) == null) {
            obj = "";
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0b(90.0f);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.STRETCH;
        c26uA012.A2R(c28u);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        c26uA012.A2S(enumC49622Gn);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC165617oR.A1J(c26uA012, enumC45451zD, anonymousClass277);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2U();
        c2heA0n.A2h(2132024962);
        c2heA0n.A2L(c41681s6.A0P(2132024962));
        c2heA0n.A2Q();
        c2heA0n.A2Y();
        c2heA0n.A2D(true);
        AbstractC93744aC.A1E(c2heA0n, enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        AbstractC165617oR.A1G(c2heA0n, enumC45451zD2);
        c26uA012.A2O(c2heA0n);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2R(C01892.gmail_acquisition_email_logo);
        c26uA013.A2O(c49312FhA05);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.VERTICAL;
        AbstractC165617oR.A1J(c26uA013, enumC45451zD2, anonymousClass2772);
        c26uA012.A2O(c26uA013);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n2.A2U();
        c2heA0n2.A2q(StringLocaleUtil.A00(c41681s6.A0P(2132024961), obj));
        c2heA0n2.A2L(c41681s6.A0P(2132024961));
        c2heA0n2.A2Q();
        c2heA0n2.A2Y();
        c2heA0n2.A2D(true);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A09;
        AbstractC165617oR.A1G(c2heA0n2, enumC45451zD3);
        AbstractC93744aC.A1E(c2heA0n2, enumC45451zD2);
        c26uA012.A2O(c2heA0n2);
        C0DK c0dk = new C0DK(context.getResources());
        String strA0P = c41681s6.A0P(2132024963);
        String strA00 = AbstractC22351AkC.A00(431);
        c0dk.A03(StringLocaleUtil.A00(strA0P, strA00));
        SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, new EOH(migColorScheme, gmailAcquisitionBottomSheetDialogFragment, 0), strA00, c41681s6.A0P(2132024956));
        C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n3.A2V();
        c2heA0n3.A2q(spannableStringA0D);
        c2heA0n3.A2L(c41681s6.A0P(2132024963));
        c2heA0n3.A2Q();
        c2heA0n3.A2c();
        AbstractC93744aC.A1E(c2heA0n3, enumC45451zD3);
        c26uA012.A2O(c2heA0n3);
        c26uA01.A2O(c26uA012);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A2P(2132024958);
        c24067BZoA05.A17(2132024958);
        c24067BZoA05.A0q(90.0f);
        c24067BZoA05.A1a(c41681s6.A0G(ExD.class, "GmailAcquisitionComponent", new Object[]{obj}, 239212245));
        c26uA014.A2O(c24067BZoA05);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        c22765ArHA05.A2R(migColorScheme);
        c22765ArHA05.A2P(2132024960);
        c22765ArHA05.A17(2132024960);
        c22765ArHA05.A0q(90.0f);
        AbstractC22354AkF.A1H(c22765ArHA05, c41681s6, ExD.class, "GmailAcquisitionComponent", -334106531);
        AbstractC93744aC.A1E(c22765ArHA05, enumC45451zD);
        C18O.A13(c22765ArHA05, enumC45451zD, anonymousClass2772);
        c26uA014.A2O(c22765ArHA05);
        AbstractC165617oR.A1G(c26uA014, enumC45451zD3);
        c26uA014.A2U();
        c26uA01.A2O(c26uA014);
        c26uA01.A2R(c28u);
        c26uA01.A2S(enumC49622Gn);
        AbstractC165617oR.A1J(c26uA01, enumC45451zD3, anonymousClass277);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
