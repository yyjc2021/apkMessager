package p000X;

import android.content.Context;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ewu */
/* loaded from: classes7.dex */
public final class C31990Ewu extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Preference A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Preference A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C31990Ewu() {
        super("M4ContactsPreferencesLayout");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A03;
        Preference preference = this.A00;
        Preference preference2 = this.A01;
        AbstractC93764aE.A13(c41681s6, fbUserSession, migColorScheme);
        N0F n0f = (N0F) AbstractC272018e.A05(101348);
        DBB dbbA00 = ((C27464CvY) AbstractC272018e.A05(82246)).A00(c41681s6, migColorScheme);
        Context contextA00 = C41681s6.A00(c41681s6);
        n0f.A00(contextA00, fbUserSession, AbstractC464322m.A09);
        if (n0f.A03) {
            C33910Fxz c33910Fxz = (C33910Fxz) AbstractC272018e.A05(101347);
            QuickPromotionDefinition.Creative creative = n0f.A01;
            if (creative == null) {
                C24750yX.A0O("creative");
                throw C0RU.createAndThrow();
            }
            C35428Grs c35428Grs = new C35428Grs(contextA00, fbUserSession, c33910Fxz, creative);
            C5AK c5ak = new C5AK();
            c5ak.A01 = migColorScheme;
            c5ak.A00 = c35428Grs;
            c5ak.A02 = creative;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            dbbA00.A03.add((Object) c5ak);
        }
        if (preference != 0) {
            if (preference instanceof InterfaceC36307HNi) {
                ((InterfaceC36307HNi) preference).ABu();
            }
            CharSequence charSequenceA19 = ECF.A19(preference);
            CharSequence summary = preference.getSummary();
            C24750yX.A0C(summary);
            dbbA00.A0H(Gv5.A03(preference, 22), charSequenceA19, summary);
        }
        if (preference2 != 0) {
            if (preference2 instanceof InterfaceC36307HNi) {
                ((InterfaceC36307HNi) preference2).ABu();
            }
            Gv5.A04(dbbA00, ECF.A19(preference2), preference2, 22);
        }
        return dbbA00.A0A();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A03, this.A00, this.A02, this.A01};
    }
}
