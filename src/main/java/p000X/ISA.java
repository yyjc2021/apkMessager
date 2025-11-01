package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$drawable.C01925;

/* loaded from: classes8.dex */
public final class ISA extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    public ISA() {
        super("EditorLoadingComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 361656628182006L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int[] iArr;
        C1GB c1gbA2N;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, this.A00);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72339992432676695L);
        if (zA1X) {
            int i = -2236423;
            int i2 = -263425;
            int i3 = -1773058;
            if (JCU.A00(C41681s6.A00(c41681s6), C41611rx.A00)) {
                i = -14736832;
                i2 = -14468469;
                i3 = -14667956;
            }
            iArr = new int[]{i, i2, i3};
        } else {
            iArr = new int[]{-9058581, -7145784};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setShape(0);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1Q(gradientDrawable);
        c26uA01.A2V();
        c26uA01.A2U();
        c26uA01.A10(46.0f);
        if (C18N.A1X(C1CO.A03(), 72339103375097926L)) {
            C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s6);
            c24070BZrA05.A2O(C01925.airbender_nux_assets_white_loader);
            c24070BZrA05.A2P(new C38276IEl(0));
            c24070BZrA05.A0p(110.0f);
            c24070BZrA05.A0a(110.0f);
            c26uA01.A2O(c24070BZrA05);
        } else {
            if (zA1X) {
                CallerContext callerContextA0B = CallerContext.A0B("EditorLoadingComponentSpec");
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A0a(40.0f);
                anonymousClass273A01.A0r(9.0f);
                I15 i15 = new I15(c41681s6);
                i15.A03 = false;
                Integer num = C0RG.A0N;
                C24750yX.A0G(num, 0);
                i15.A02 = num;
                i15.A01 = EnumC39926Ix9.A04;
                AbstractC42040JuP.A0D(callerContextA0B, i15, anonymousClass273A01);
                c26uA01.A2O(anonymousClass273A01);
                I14 i14A0q = new I14(c41681s6).A0q(2132022571);
                i14A0q.A04 = EnumC40022Iym.A0F;
                i14A0q.A0o(zA0Q);
                AbstractC42040JuP.A0K(EnumC41571rt.A1X, i14A0q, C41921Jrm.A00());
                i14A0q.A0l("A11yLoadingAvatarTag");
                c1gbA2N = i14A0q.A0T(CallerContext.A08);
            } else {
                Context contextA00 = C41681s6.A00(c41681s6);
                Drawable drawable = contextA00.getDrawable(C01903.editor_loading_spinner_left);
                if (drawable == null) {
                    throw AnonymousClass001.A0O();
                }
                C41611rx c41611rx = C41601rw.A02;
                drawable.setTint(c41611rx.A01(contextA00));
                Drawable drawable2 = contextA00.getDrawable(C01903.editor_loading_spinner_right);
                if (drawable2 == null) {
                    throw AnonymousClass001.A0O();
                }
                drawable2.setTint(c41611rx.A01(contextA00));
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0a(40.0f);
                anonymousClass273A012.A0r(9.0f);
                C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
                c1071951tA05.A01.A01 = drawable;
                c1071951tA05.A0p(32.0f);
                c1071951tA05.A0a(32.0f);
                anonymousClass273A012.A2O(c1071951tA05);
                C1071951t c1071951tA052 = C1071851s.A05(c41681s6, 0);
                c1071951tA052.A01.A01 = drawable2;
                AbstractC22356AkH.A1C(c1071951tA052);
                c1071951tA052.A0s(15.0f);
                anonymousClass273A012.A2O(c1071951tA052);
                c26uA01.A2O(anonymousClass273A012);
                C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                c2imA05.A2r(2132022571);
                c2imA05.A2j(36.0f);
                c2imA05.A2p(R.attr._name_removed__res_0x7f04042d);
                c2imA05.A2W();
                c2imA05.A27("A11yLoadingAvatarTag");
                c1gbA2N = c2imA05.A2N();
            }
            c26uA01.A2P(c1gbA2N);
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
