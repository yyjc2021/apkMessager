package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.2RZ */
/* loaded from: classes2.dex */
public final class C2RZ extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    public C2RZ() {
        super("SolidColor");
        this.A00 = -1.0f;
    }

    public static C51762Ra A05(C41681s6 c41681s6) {
        return new C51762Ra(c41681s6, new C2RZ());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        return new C51772Rb(this.A00, this.A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1a(Float.valueOf(this.A00), this.A01);
    }
}
