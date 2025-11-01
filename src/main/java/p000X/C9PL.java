package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9PL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public C9PL() {
        super("SelectMessagesBannerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C9PL) c4aq).A00;
            C24750yX.A0G(c41681s6, 0);
            if (c41681s6.A02 != null) {
                c41681s6.A0T(new C52122Sr(new Object[0], 0), "updateState:SelectMessagesBannerComponent.hideBannerComponent");
            }
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass273 anonymousClass273A01;
        C9QB c9qb = (C9QB) AbstractC165617oR.A0K(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        boolean z = c9qb.A00;
        C24750yX.A0G(migColorScheme, 2);
        if (z) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            C28u c28u = C28u.FLEX_START;
            c26uA01.A2R(c28u);
            c26uA01.A0Y(1.0f);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A2h(2132032781);
            c2heA0o.A2d();
            c2heA0o.A2U();
            c2heA0o.A2g(1);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2R();
            c26uA01.A2O(c2heA0o);
            C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o2.A2h(2132032780);
            AbstractC165607oQ.A1M(c2heA0o2);
            c2heA0o2.A2W();
            c2heA0o2.A2V();
            c2heA0o2.A2g(2);
            c2heA0o2.A2p(migColorScheme);
            c2heA0o2.A2R();
            c26uA01.A2O(c2heA0o2);
            AbstractC165617oR.A1J(c26uA01, EnumC45451zD.A05, AnonymousClass277.RIGHT);
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A00.A05 = true;
            anonymousClass273A012.A0L();
            anonymousClass273A012.A2R(c28u);
            C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
            c195349JhA05.A2P(migColorScheme);
            c195349JhA05.A2L("");
            AbstractC165607oQ.A1N(c195349JhA05, c41681s6, C9PL.class, "SelectMessagesBannerComponent");
            anonymousClass273A012.A2P(c195349JhA05.A2N());
            Drawable drawableA00 = AbstractC210069z9.A00(migColorScheme);
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A1Q(drawableA00);
            AbstractC93744aC.A1D(anonymousClass273A01, EnumC45451zD.A03);
            AbstractC165617oR.A1C(anonymousClass273A01, EnumC45451zD.A04);
            anonymousClass273A01.A2O(c26uA01);
            anonymousClass273A01.A2O(anonymousClass273A012);
            anonymousClass273A01.A0l(1.0f);
            AbstractC1283062i.A00(anonymousClass273A01);
        } else {
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QB();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QB c9qb = (C9QB) abstractC64162vT;
        boolean z = this.A03;
        if (Boolean.valueOf(z) != null) {
            c9qb.A00 = z;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01, Boolean.valueOf(this.A03)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
