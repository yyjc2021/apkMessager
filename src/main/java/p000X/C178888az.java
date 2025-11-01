package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.8az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178888az extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    public C178888az() {
        super("Space");
    }

    public static C178898b0 A05(C41681s6 c41681s6) {
        C178888az c178888az = new C178888az();
        C178898b0 c178898b0 = new C178898b0(c178888az, c41681s6, 0, 0);
        c178898b0.A01 = c178888az;
        c178898b0.A00 = c41681s6;
        return c178898b0;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1J(i);
        anonymousClass273A01.A19(i2);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1a(Integer.valueOf(this.A00), this.A01);
    }
}
