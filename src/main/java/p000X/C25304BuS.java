package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BuS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25304BuS extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5B3 A01;

    public C25304BuS() {
        super("MigPrimaryButtonAccessoryLayout");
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
        C5B3 c5b3 = ((C25304BuS) c4aq).A01;
        C24750yX.A0G(c5b3, 2);
        S2B s2b = c5b3.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        s2b.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5B3 c5b3 = this.A01;
        C24750yX.A0H(c41681s6, 0, c5b3);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
        c24067BZoA05.A2T(c5b3.A02);
        boolean z = c5b3.A04;
        c24067BZoA05.A2M(z);
        MigColorScheme migColorScheme = c5b3.A01;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0O();
        }
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A2L(c5b3.A03);
        c24067BZoA05.A1B(0);
        c24067BZoA05.A1a(z ? c41681s6.A0B(C25304BuS.class, "MigPrimaryButtonAccessoryLayout") : null);
        C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
        C24750yX.A0C(c25457BwvA2N);
        return c25457BwvA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
