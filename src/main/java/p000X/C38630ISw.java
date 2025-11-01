package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.ISw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38630ISw extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39069Iff A02;

    public C38630ISw() {
        super("SurveyTextInputQuestionComponent");
        this.A00 = C01882._name_removed__res_0x7f190017;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 378110312) {
            C4AQ c4aq = c89744Gn.A00.A01;
            String str = ((C27484Cvt) obj).A01;
            C39069Iff c39069Iff = (C39069Iff) AbstractC22354AkF.A0v(c89744Gn);
            C89744Gn c89744Gn2 = ((C38630ISw) c4aq).A01;
            c39069Iff.A00 = str;
            C41115JcO.A00(c89744Gn2);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C39069Iff c39069Iff = this.A02;
        int i = this.A00;
        C38391IJo c38391IJoA05 = C38692IVh.A05(c41681s6, C01942._name_removed__res_0x7f1f01a0);
        Context context = c41681s6.A0C;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C01942._name_removed__res_0x7f1f01a0, AbstractC43441vY.A1K);
        Drawable drawable = context.getDrawable(C01903.fbui_edit_text);
        drawable.setTintList(typedArrayObtainStyledAttributes.getColorStateList(5));
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(EnumC41571rt.A1X.attr, typedValueA0g, true);
        c38391IJoA05.A01.A0W = C0RG.A0N;
        C89744Gn c89744GnA0G = c41681s6.A0G(C38630ISw.class, "SurveyTextInputQuestionComponent", new Object[]{c39069Iff}, 378110312);
        C38692IVh c38692IVh = c38391IJoA05.A01;
        c38692IVh.A0P = c89744GnA0G;
        c38692IVh.A04 = 8388611;
        c38692IVh.A0a = c39069Iff.A01;
        String str = c39069Iff.A00;
        c38692IVh.A0U = str;
        c38692IVh.A0V = str;
        c38391IJoA05.A27("survey_input_text_view_tag");
        c38391IJoA05.A01.A0F = typedValueA0g.data;
        c38391IJoA05.A1Q(drawable);
        c38391IJoA05.A01.A0G = c38391IJoA05.A02.A05(i);
        c38391IJoA05.A0K();
        c38391IJoA05.A01.A0A = Integer.MAX_VALUE;
        c38391IJoA05.A0z(3.0f);
        c38391IJoA05.A01.A0P = c41681s6.A0G(C38630ISw.class, "SurveyTextInputQuestionComponent", new Object[]{c39069Iff}, 378110312);
        typedArrayObtainStyledAttributes.recycle();
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, 0);
        c26uA0g.A2V();
        c26uA0g.A1M(C01882._name_removed__res_0x7f19000e);
        c26uA0g.A0u(12.0f);
        C38391IJo.A06(c38391IJoA05);
        c38391IJoA05.A0D();
        return AbstractC165607oQ.A0X(c26uA0g, c38391IJoA05.A01);
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Integer numA0a = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A21);
        for (int i = 0; i < typedArrayA03.getIndexCount(); i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 5) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f190017);
            }
        }
        typedArrayA03.recycle();
        if (numA0a != null) {
            this.A00 = numA0a.intValue();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A02, this.A01, this.A00);
    }
}
