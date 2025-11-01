package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.3lm */
/* loaded from: classes3.dex */
public final class C78983lm extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    public C78983lm() {
        super("Dot");
    }

    public static C78993ln A05(C41681s6 c41681s6) {
        return new C78993ln(new C78983lm(), c41681s6);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A00;
        int i4 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i2);
        gradientDrawable.setSize(i, i);
        if (i4 > 0 && i3 != 0) {
            gradientDrawable.setStroke(i4, i3, 0.0f, 0.0f);
        }
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(gradientDrawable);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), 0, 0, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03)};
    }
}
