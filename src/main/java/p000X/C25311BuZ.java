package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BuZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25311BuZ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26121CSs A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25311BuZ() {
        super("MessengerBugReporterMenuItemComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1755229903) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        View view = ((C4b5) obj).A00;
        C26121CSs c26121CSs = ((C25311BuZ) c4aq).A01;
        C24750yX.A0J(c26121CSs, view);
        c26121CSs.A01.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C26121CSs c26121CSs = this.A01;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0I(c41681s6, c26121CSs);
        C24750yX.A0G(migColorScheme, 2);
        C58H c58hA05 = C58G.A05(c41681s6);
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
        C5DG c5dgA01 = AbstractC113435Tt.A01(c41681s6.A0K(c26121CSs.A00.A02), 2);
        if (c5dgA01 == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0W.A03(c5dgA01);
        int i = c26121CSs.A00.A01;
        c1083656wA0W.A07(i != 0 ? c41681s6.A0K(i) : null);
        return AbstractC22360AkL.A0Y(c58hA05, c26121CSs.A01, c1083656wA0W);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
