package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVP extends AbstractC63432tz {
    public static final int A08 = EnumC41571rt.A1X.attr;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JS4 A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public IVP() {
        super("SurveySingleResponseOptionComponent");
        this.A06 = false;
        this.A03 = null;
        this.A00 = A08;
        this.A01 = C01882._name_removed__res_0x7f190017;
        this.A02 = 0;
    }

    public static C38374IIx A05(C41681s6 c41681s6, int i) {
        IVP ivp = new IVP();
        C38374IIx c38374IIx = new C38374IIx(ivp, c41681s6, 0, i);
        c38374IIx.A03 = new String[]{"isSelected", "optionClickHandler", "responseOption"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c38374IIx.A02 = bitSetA1D;
        c38374IIx.A01 = ivp;
        c38374IIx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38374IIx;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        int i;
        C169037vG c169037vGA2O;
        JS4 js4 = this.A05;
        boolean z = this.A07;
        C89744Gn c89744Gn = this.A04;
        int i2 = this.A01;
        int i3 = this.A00;
        int i4 = this.A02;
        C89744Gn c89744Gn2 = this.A03;
        boolean z2 = this.A06;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        boolean z3 = js4 instanceof C39073Ifj;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0L();
        anonymousClass273A01.A2U();
        anonymousClass273A01.A2S(z2 ? EnumC49622Gn.FLEX_END : EnumC49622Gn.SPACE_BETWEEN);
        anonymousClass273A01.A00.A05 = z2;
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        String str = js4.A01;
        c2imA05.A34(str);
        c2imA05.A2t(i2);
        c2imA05.A2p(i3);
        c2imA05.A2u(i4);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        int i5 = C01882._name_removed__res_0x7f19001b;
        if (z2) {
            i5 = 2132344837;
        }
        c2imA05.A21(anonymousClass277, i5);
        int i6 = C01882._name_removed__res_0x7f19002c;
        if (z2) {
            i6 = 0;
        }
        c2imA05.A1N(i6);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        if (!z2) {
            i = C01882._name_removed__res_0x7f19002c;
            if (z3) {
                i = 0;
            }
        }
        c2imA05.A21(anonymousClass2772, i);
        AbstractC36436HSr.A1Q(anonymousClass273A01, c2imA05);
        C25309BuX c25309BuX = new C25309BuX();
        IGH igh = new IGH(c25309BuX, c41681s6, 0, 0);
        igh.A03 = new String[]{"color"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        igh.A02 = bitSetA1D;
        igh.A00 = c25309BuX;
        igh.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25309BuX.A02 = z;
        igh.A0L();
        EnumC41571rt enumC41571rt = EnumC41571rt.A1X;
        int i7 = enumC41571rt.attr;
        C41731sB c41731sB = ((AbstractC88894Cm) igh).A02;
        c25309BuX.A00 = c41731sB.A08(i7, 0);
        igh.A02.set(0);
        igh.A00.A01 = c41731sB.A08(EnumC41571rt.A1H.attr, 0);
        igh.A1r(anonymousClass277);
        igh.A1t(AnonymousClass277.RIGHT, z2 ? 0.0f : 14.0f);
        igh.A1N(z2 ? 2132344832 : 0);
        igh.A21(anonymousClass2772, z2 ? 2132344832 : 0);
        igh.A2L(str);
        AbstractC88894Cm.A05(igh.A02, igh.A03, 1);
        igh.A0D();
        anonymousClass273A01.A2P(igh.A00);
        anonymousClass273A01.A1a(c89744Gn);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        if (z3) {
            C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
            Context context = c41681s6.A0C;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C01942._name_removed__res_0x7f1f01a0, AbstractC43441vY.A1K);
            Drawable drawable = context.getDrawable(C01903.fbui_edit_text);
            drawable.setTintList(typedArrayObtainStyledAttributes.getColorStateList(5));
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(enumC41571rt.attr, typedValueA0g, true);
            c169057vIA05.A0u(12.0f);
            c169057vIA05.A2T(ColorStateList.valueOf(typedValueA0g.data));
            c169057vIA05.A1Q(drawable);
            c169057vIA05.A0K();
            c169057vIA05.A0z(3.0f);
            c169057vIA05.A2Y(((C39073Ifj) js4).A00);
            c169057vIA05.A2W(c89744Gn2);
            c169057vIA05.A01.A09 = AbstractC22352AkD.A01(c169057vIA05, 16.0f);
            c169057vIA05.A0a(38.0f);
            typedArrayObtainStyledAttributes.recycle();
            c169037vGA2O = c169057vIA05.A2O();
        } else {
            c169037vGA2O = null;
        }
        return AbstractC165607oQ.A0X(c26uA01, c169037vGA2O);
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Integer numA0a = null;
        Integer numA0a2 = null;
        Integer numA0c = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A21);
        for (int i = 0; i < typedArrayA03.getIndexCount(); i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 16) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f1900c6);
            } else if (index == 15) {
                numA0a2 = AbstractC36440HSv.A0a(typedArrayA03, index, A08);
            } else if (index == 17) {
                numA0c = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            }
        }
        typedArrayA03.recycle();
        if (numA0a != null) {
            this.A01 = numA0a.intValue();
        }
        if (numA0a2 != null) {
            this.A00 = numA0a2.intValue();
        }
        if (numA0c != null) {
            this.A02 = numA0c.intValue();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), this.A03, this.A04, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A05};
    }
}
