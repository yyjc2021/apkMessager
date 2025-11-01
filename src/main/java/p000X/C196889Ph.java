package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ph */
/* loaded from: classes5.dex */
public final class C196889Ph extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A06;
    public C89744Gn A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C196889Ph() {
        super(AbstractC22351AkC.A00(416));
        this.A08 = false;
        this.A09 = false;
        this.A01 = C01882._name_removed__res_0x7f190154;
    }

    public static C195309Jd A05(C41681s6 c41681s6) {
        C196889Ph c196889Ph = new C196889Ph();
        C195309Jd c195309Jd = new C195309Jd(c196889Ph, c41681s6, 0, 0);
        c195309Jd.A03 = new String[]{"closeButtonComponent", "optionalHeaderComponent", "pickerBackground", "titleComponent"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c195309Jd.A02 = bitSetA1D;
        c195309Jd.A01 = c196889Ph;
        c195309Jd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195309Jd;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        int iMax;
        C1GB c1gb = this.A04;
        Drawable drawable = this.A02;
        C1GB c1gb2 = this.A06;
        C1GB c1gb3 = this.A05;
        boolean z = this.A09;
        int i3 = this.A00;
        int i4 = this.A01;
        C1GB c1gb4 = this.A03;
        boolean z2 = this.A08;
        AbstractC93764aE.A0k(0, c41681s6, c1gb, drawable);
        AbstractC93754aD.A1M(c1gb2, c1gb3);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        if (!z) {
            C195549Kb c195549Kb = new C195549Kb();
            c195549Kb.A01 = c1gb;
            c195549Kb.A02 = c1gb2;
            c195549Kb.A00 = c1gb4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gb2 = c195549Kb;
        }
        C26T c26t = AbstractC165627oS.A0T(c1gb2, c1gb3, c41681s6).A00;
        C44301x5 c44301x5 = new C44301x5();
        c26t.measure(c41681s6, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
        int i5 = c44301x5.A00;
        C24750yX.A0F(resourcesA09);
        int size = View.MeasureSpec.getSize(i) - (resourcesA09.getDimensionPixelSize(2132344837) * 2);
        TypedValue typedValue = new TypedValue();
        resourcesA09.getValue(i4, typedValue, true);
        int size2 = View.MeasureSpec.getSize(i2);
        int i6 = (int) (size2 * typedValue.getFloat());
        if (resourcesA09.getConfiguration().orientation == 1) {
            size2 = Math.min(i6, size2);
        }
        int dimensionPixelSize = ((size2 - (z2 ? 0 : resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2)) - (resourcesA09.getDimensionPixelSize(2132344837) * 2)) - i5;
        if (z) {
            iMax = 3;
        } else {
            iMax = Math.max((size - (resourcesA09.getDimensionPixelSize(2132344837) * 2)) / (i3 == 0 ? resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190018) : (int) AbstractC165617oR.A00(Resources.getSystem(), i3)), 1);
        }
        CYO cyo = new CYO();
        cyo.A00 = dimensionPixelSize;
        cyo.A01 = size / iMax;
        cyo.A02 = iMax;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C26u c26uA0T = AbstractC165627oS.A0T(c1gb2, c1gb3, c41681s6);
        C1GB c1gb5 = c41681s6.A02;
        C89744Gn c89744Gn = c1gb5 == null ? null : ((C196889Ph) c1gb5).A07;
        C27062CoD c27062CoD = new C27062CoD();
        c27062CoD.A00 = cyo;
        C1GB c1gb6 = (C1GB) c89744Gn.A00(c27062CoD);
        C24750yX.A0C(c1gb6);
        c26uA0T.A2P(c1gb6);
        c26uA0T.A1z(AnonymousClass277.ALL, 2132344837);
        c26uA0T.A0T();
        if (!z2) {
            c26uA0T.A1Q(drawable);
            c26uA0T.A1O(C01882._name_removed__res_0x7f19000e);
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c26uA0T.A00);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, Boolean.valueOf(this.A08), Integer.valueOf(this.A00), Boolean.valueOf(this.A09), this.A05, this.A02, Integer.valueOf(this.A01), this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C196889Ph c196889Ph = (C196889Ph) super.makeShallowCopy();
        C1GB c1gb = c196889Ph.A03;
        c196889Ph.A03 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c196889Ph.A04;
        c196889Ph.A04 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = c196889Ph.A05;
        c196889Ph.A05 = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        C1GB c1gb4 = c196889Ph.A06;
        c196889Ph.A06 = c1gb4 != null ? c1gb4.makeShallowCopy() : null;
        return c196889Ph;
    }
}
