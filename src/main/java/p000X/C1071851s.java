package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.51s */
/* loaded from: classes4.dex */
public final class C1071851s extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    public C1071851s() {
        super("Progress");
        this.A00 = 0;
    }

    public static C1071951t A05(C41681s6 c41681s6, int i) {
        C1071851s c1071851s = new C1071851s();
        C1071951t c1071951t = new C1071951t(c1071851s, c41681s6, 0, i);
        c1071951t.A01 = c1071851s;
        c1071951t.A00 = c41681s6;
        return c1071951t;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        return new C1072051u(this.A01, this.A00);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A01};
    }
}
