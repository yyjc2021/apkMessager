package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BuQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25302BuQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BD A01;

    public C25302BuQ() {
        super("MigFlatTertiaryAccessoryLayout");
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
        C5BD c5bd = ((C25302BuQ) c4aq).A01;
        C24750yX.A0G(c5bd, 2);
        S2B s2b = c5bd.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        s2b.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5BD c5bd = this.A01;
        C18O.A1K(c41681s6, 0, c5bd);
        C24058BZf c24058BZfA05 = C25454Bws.A05(c41681s6);
        c24058BZfA05.A2R(c5bd.A02);
        boolean z = c5bd.A04;
        c24058BZfA05.A2M(z);
        c24058BZfA05.A2P(c5bd.A01);
        c24058BZfA05.A2L(c5bd.A03);
        c24058BZfA05.A1B(0);
        c24058BZfA05.A1a(z ? c41681s6.A0B(C25302BuQ.class, "MigFlatTertiaryAccessoryLayout") : null);
        C25454Bws c25454BwsA2N = c24058BZfA05.A2N();
        C24750yX.A0C(c25454BwsA2N);
        return c25454BwsA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
