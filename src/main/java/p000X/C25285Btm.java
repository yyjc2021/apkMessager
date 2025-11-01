package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Btm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25285Btm extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    public C25285Btm() {
        super("TransparencyEnabledCardClip");
        this.A01 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A01;
        float f = this.A00;
        C24750yX.A0G(c41681s6, 0);
        return new C6G6(null, null, null, f, i, 0, false, false, false, false);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, Integer.valueOf(this.A01), null, 0, Float.valueOf(this.A00), false, false, false, false};
    }
}
