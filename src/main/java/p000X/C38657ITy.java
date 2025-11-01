package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.surveyplatform.remix.p113ui.RemixSurveyDialogActivity;

/* renamed from: X.ITy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38657ITy extends AbstractC63432tz {
    public static final CallerContext A01 = CallerContext.A07(RemixSurveyDialogActivity.class);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC40188J4c A00;

    public C38657ITy() {
        super("SurveyQuestionImageComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AbstractC40188J4c abstractC40188J4c = this.A00;
        C26u c26uA0N = AbstractC36440HSv.A0N(c41681s6);
        C4GG it = abstractC40188J4c.A02.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2T(A01);
            AbstractC22354AkF.A1E(c53eA06, strA0h);
            c53eA06.A1z(AnonymousClass277.ALL, C01882._name_removed__res_0x7f19000e);
            c26uA0N.A2O(c53eA06);
        }
        return c26uA0N.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
