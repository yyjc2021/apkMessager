package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ewr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31987Ewr extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31051EgG A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C31987Ewr() {
        super("MSGRSupportInboxDetailHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A02;
        C31051EgG c31051EgG = this.A01;
        AbstractC93764aE.A0j(0, c41681s6, migColorScheme, c31051EgG);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A1t(AnonymousClass277.START, 20.0f);
        c26uA00.A1t(AnonymousClass277.END, 20.0f);
        c26uA00.A0y(18.0f);
        c26uA00.A0x(16.0f);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        String strA0t = c31051EgG.A0t(109359788);
        if (strA0t == null) {
            strA0t = "";
        }
        c2heA05.A2q(strA0t);
        c2heA05.A2V();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2b();
        c26uA00.A2O(c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        HT4 ht4A0J = C18N.A0J(c31051EgG, C31050EgF.class, 87875515, 747603222);
        c2heA052.A2q((ht4A0J == null || ht4A0J.A0k() == null) ? "" : ECI.A0I(c31051EgG, C31050EgF.class, 87875515, 747603222).A0k());
        c2heA052.A2U();
        c2heA052.A2p(migColorScheme);
        c2heA052.A0y(2.0f);
        c2heA052.A2Y();
        c26uA00.A2O(c2heA052);
        C2HE c2heA053 = C2H9.A05(c41681s6, 0);
        String strA0t2 = c31051EgG.A0t(-828661694);
        c2heA053.A2q(strA0t2 != null ? strA0t2 : "");
        c2heA053.A2V();
        c2heA053.A2p(migColorScheme);
        c2heA053.A0y(2.0f);
        c2heA053.A2Z();
        c26uA00.A2O(c2heA053);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
