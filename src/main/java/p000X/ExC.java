package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

@Deprecated
/* loaded from: classes7.dex */
public final class ExC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5B9 A01;

    public ExC() {
        super("MigFlatPrimaryAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        View view = ((C4b5) obj).A00;
        C5B9 c5b9 = ((ExC) c4aq).A01;
        C24750yX.A0G(c5b9, 2);
        S2B s2b = c5b9.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        s2b.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5B9 c5b9 = this.A01;
        C18O.A1K(c41681s6, 0, c5b9);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s6);
        c22934Au6A05.A2T(c5b9.A02);
        c22934Au6A05.A2M(false);
        c22934Au6A05.A2R(c5b9.A01);
        c22934Au6A05.A2L(c5b9.A03);
        c22934Au6A05.A1B(0);
        c22934Au6A05.A1a(null);
        return c22934Au6A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
