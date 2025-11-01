package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPrivacy;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BvB */
/* loaded from: classes6.dex */
public final class C25349BvB extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CustomerFeedbackPrivacy A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25349BvB() {
        super("CustomerFeedbackPrivacyInfo");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 74464005) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            String str = (String) AbstractC22354AkF.A0v(c89744Gn);
            C25516Bxs c25516Bxs = (C25516Bxs) AbstractC165617oR.A0K(c41681s6);
            FbUserSession fbUserSession = ((C25349BvB) c4aq).A00;
            GTB gtb = c25516Bxs.A00;
            C24750yX.A0J(gtb, str);
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    gtb.A0B(c41681s6.A0C, uriA04, fbUserSession);
                    return null;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str;
        String str2;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        CustomerFeedbackPrivacy customerFeedbackPrivacy = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, migColorScheme, customerFeedbackPrivacy);
        String str3 = customerFeedbackPrivacy.A00;
        if (str3 == null || (str = customerFeedbackPrivacy.A01) == null || (str2 = customerFeedbackPrivacy.A02) == null) {
            return null;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        c26uA01.A0G();
        c26uA01.A0q(90.0f);
        AbstractC93744aC.A1E(c26uA01, EnumC45451zD.A03);
        AbstractC165617oR.A1G(c26uA01, EnumC45451zD.A06);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2Q();
        c2heA0o.A2q(str);
        c2heA0o.A2V();
        c2heA0o.A2Z();
        AbstractC165607oQ.A1L(c26uA01, c2heA0o);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A2Q();
        c2heA0o2.A2q(str3);
        c2heA0o2.A2U();
        c2heA0o2.A2Z();
        c2heA0o2.A2E(true);
        c2heA0o2.A1a(c41681s6.A0G(C25349BvB.class, "CustomerFeedbackPrivacyInfo", new Object[]{str2}, 74464005));
        c2heA0o2.A0I();
        AbstractC165607oQ.A1L(c26uA01, c2heA0o2);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25516Bxs();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25516Bxs c25516Bxs = (C25516Bxs) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(101283);
        if (objA05 != null) {
            c25516Bxs.A00 = (GTB) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
