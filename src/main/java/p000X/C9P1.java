package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.9P1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P1 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass579 A01;

    public C9P1() {
        super("M4SwipeActionButtonAccessoryLayout");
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
        AnonymousClass579 anonymousClass579 = ((C9P1) c4aq).A01;
        C24750yX.A0J(anonymousClass579, view);
        anonymousClass579.A00.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass579 anonymousClass579 = this.A01;
        boolean zA0U = C24750yX.A0U(c41681s6, anonymousClass579);
        if (anonymousClass579.A02 != C0RG.A00) {
            return C26D.A00(c41681s6).A00;
        }
        C9PR c9pr = new C9PR();
        C9IW c9iw = new C9IW(c9pr, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
        c9iw.A01 = c9pr;
        c9iw.A00 = c41681s6;
        boolean z = anonymousClass579.A04;
        c9pr.A01 = z;
        c9pr.A00 = anonymousClass579.A01;
        c9iw.A2L(anonymousClass579.A03);
        c9iw.A1B(zA0U ? 1 : 0);
        c9iw.A1a(z ? c41681s6.A0B(C9P1.class, "M4SwipeActionButtonAccessoryLayout") : null);
        c9iw.A0D();
        C9PR c9pr2 = c9iw.A01;
        C24750yX.A0C(c9pr2);
        return c9pr2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
