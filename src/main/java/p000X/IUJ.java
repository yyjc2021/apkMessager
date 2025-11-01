package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.payments.confirmation.tetra.TetraConfirmationDoneFooterRowView;

/* loaded from: classes8.dex */
public final class IUJ extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("TetraPaymentsFooterButtonComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOF A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    public IUJ() {
        super("TetraPaymentsFooterButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1166475284) {
            TetraConfirmationDoneFooterRowView tetraConfirmationDoneFooterRowView = ((IUJ) c89744Gn.A00.A01).A00.A00;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("extra_user_action", MGl.FOOTER);
            ((M2J) tetraConfirmationDoneFooterRowView).A00.A05(new C47959MrA(bundleA0G, C0RG.A00));
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A01;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0t(str);
        ((I1C) i0oA04).A02 = EnumC39935IxI.A02;
        ((I1C) i0oA04).A04 = EnumC39912Iwv.A03;
        AbstractC42040JuP.A0G(i0oA04, c41681s6, IUJ.class, "TetraPaymentsFooterButtonComponent", 1166475284);
        i0oA04.A0e(AnonymousClass277.HORIZONTAL, 16.0f);
        i0oA04.A0e(AnonymousClass277.VERTICAL, 16.0f);
        i0oA04.A0A = true;
        AbstractC42040JuP.A0B(A02, i0oA04, c26uA01);
        AbstractC36440HSv.A14(c26uA01, c41681s6);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{C18N.A0g(), this.A01, this.A00};
    }
}
