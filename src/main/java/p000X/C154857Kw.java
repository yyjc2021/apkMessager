package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154857Kw extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BR A01;

    public C154857Kw() {
        super("MigCloseIconButtonLayout");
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
        C5BR c5br = ((C154857Kw) c4aq).A01;
        C18P.A1J(view, c5br);
        c5br.A00.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5BR c5br = this.A01;
        boolean zA0U = C24750yX.A0U(c41681s6, c5br);
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
        c195349JhA05.A01.A00 = c5br.A01;
        boolean z = c5br.A04;
        c195349JhA05.A2M(z);
        c195349JhA05.A2L(c5br.A03);
        c195349JhA05.A2P(c5br.A02);
        c195349JhA05.A1a(z ? c41681s6.A0B(C154857Kw.class, "MigCloseIconButtonLayout") : null);
        c195349JhA05.A1B(zA0U ? 1 : 0);
        C196989Pr c196989PrA2N = c195349JhA05.A2N();
        C24750yX.A0C(c196989PrA2N);
        return c196989PrA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
