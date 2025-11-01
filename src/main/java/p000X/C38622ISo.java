package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;

/* renamed from: X.ISo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38622ISo extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public C38622ISo() {
        super("HomeBackgroundComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 361656628182006L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        GradientDrawable.Orientation orientation;
        GradientDrawable gradientDrawable;
        FbUserSession fbUserSession = this.A01;
        CharSequence charSequence = this.A03;
        float f = this.A00;
        C1GB c1gb = this.A02;
        boolean zA0U = C24750yX.A0U(c41681s6, fbUserSession);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72339992432676695L);
        C1GB c1gb2 = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
        c26uA01.A0R();
        c26uA01.A1v(AnonymousClass277.ALL, 0.0f);
        boolean zA00 = JCU.A00(C41681s6.A00(c41681s6), C41611rx.A00);
        if (C18N.A1X(C1CO.A03(), 72339992432676695L)) {
            int i = -2236423;
            int i2 = -263425;
            int i3 = -1773058;
            if (zA00) {
                i = -14736832;
                i2 = -14468469;
                i3 = -14667956;
            }
            int[] iArr = {i, i2, i3};
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            gradientDrawable = new GradientDrawable(orientation, iArr);
            gradientDrawable.setShape(zA0U ? 1 : 0);
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            gradientDrawable = new GradientDrawable(orientation, new int[]{-13131021, -11340074});
            gradientDrawable.setShape(zA0U ? 1 : 0);
        }
        c26uA01.A1Q(gradientDrawable);
        c26uA01.A2V();
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        c26uA01.A2L(charSequence);
        C1GB c1gb3 = null;
        if (!zA1X) {
            float f2 = f > 0.6f ? 0.27f : ((0.6f - f) / (2.0f * f)) + ((0.27f * f) / 0.6f);
            C26u c26uA012 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
            c26uA012.A0R();
            c26uA012.A0q(100.0f);
            c26uA012.A0b(100.0f);
            c26uA012.A0H();
            AbstractC88894Cm abstractC88894CmA01 = AbstractC474926y.A01(c41681s6, null);
            abstractC88894CmA01.A0W((1.0f - f2) / f2);
            c26uA012.A2O(abstractC88894CmA01);
            AbstractC88894Cm abstractC88894CmA012 = AbstractC474926y.A01(c41681s6, null);
            abstractC88894CmA012.A14(R.attr._name_removed__res_0x7f040555);
            abstractC88894CmA012.A0q(100.0f);
            abstractC88894CmA012.A0a(1.0f);
            c26uA012.A2O(abstractC88894CmA012);
            C26u c26uA013 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
            GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{1934936044, 1930983410});
            gradientDrawable2.setShape(zA0U ? 1 : 0);
            c26uA013.A1Q(gradientDrawable2);
            c26uA013.A0q(100.0f);
            c26uA013.A0W(1.0f);
            c26uA012.A2O(c26uA013);
            c1gb2 = c26uA012.A00;
        }
        c26uA01.A2P(c1gb2);
        if (!zA1X) {
            ITS its = new ITS();
            IG0 ig0 = new IG0(its, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
            ig0.A00 = its;
            ig0.A01 = c41681s6;
            ig0.A0R();
            ig0.A1o(c28u);
            ig0.A0V(0.6f);
            if (f > 0.6f) {
                ig0.A0b(100.0f);
            } else {
                ig0.A0q(100.0f);
            }
            ig0.A0D();
            c1gb3 = ig0.A00;
            C24750yX.A0C(c1gb3);
        }
        c26uA01.A2P(c1gb3);
        return AbstractC165607oQ.A0X(c26uA01, c1gb);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Float.valueOf(this.A00), this.A01, this.A02, C18N.A0g()};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C38622ISo c38622ISo = (C38622ISo) super.makeShallowCopy();
        c38622ISo.A02 = AbstractC93754aD.A0R(c38622ISo.A02);
        return c38622ISo;
    }
}
