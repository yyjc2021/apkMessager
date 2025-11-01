package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class ISU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public ISU() {
        super("AdsIcebreakerPrivacyTextComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1823397085) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Object obj2 = c89744Gn.A03[0];
            float f = ((C2KK) obj).A00;
            ISU isu = (ISU) c4aq;
            boolean z = isu.A05;
            JVD jvd = isu.A03;
            if (f >= 100.0f && jvd != null) {
                AbstractC36438HSt.A1R(jvd, obj2, z ? 1 : 0);
                jvd.A00(obj2.toString());
                return null;
            }
        } else {
            if (i == -1351902487) {
                ((ISU) c89744Gn.A00.A01).A02.A04(c89744Gn.A03[0].toString());
                return null;
            }
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A04;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A2w(new Object[]{inboxAdsData.A06().A0a.displayName}, 2132021222);
        C65K c65k = C65K.A0G;
        c2heA05.A1k(c41681s6.A0G(ISU.class, "AdsIcebreakerPrivacyTextComponent", new Object[]{c65k}, -1823397085));
        AbstractC36438HSt.A1P(c41681s6, c2heA05, ISU.class, c65k, "AdsIcebreakerPrivacyTextComponent");
        c2heA05.A0P();
        c2heA05.A0y(9.0f);
        AbstractC36438HSt.A1O(c2heA05);
        return c2heA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A01, this.A00, this.A03, Boolean.valueOf(this.A05)};
    }
}
