package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.9PR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PR extends AbstractC63432tz {
    public static final MigColorScheme A02 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A01;

    public C9PR() {
        super("M4SwipeDeleteButton");
        this.A00 = A02;
        this.A01 = true;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z = this.A01;
        MigColorScheme migColorScheme = this.A00;
        AbstractC93754aD.A1K(c41681s6, migColorScheme);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C79083lw c79083lwA05 = C79073lv.A05(c41681s6);
        c79083lwA05.A2T(migColorScheme);
        AbstractC165617oR.A1O(c79083lwA05, C0RG.A0C);
        c79083lwA05.A2M(z);
        c79083lwA05.A2R(c45761zkA0O.A02(EnumC34141dR.A3f));
        EnumC45781zm enumC45781zm = EnumC45781zm.A04;
        C79073lv c79073lv = c79083lwA05.A01;
        c79073lv.A04 = enumC45781zm;
        c79073lv.A05 = EnumC84673wg.A08;
        c79083lwA05.A2Q(2132024929);
        return c79083lwA05.A2O();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A01)};
    }
}
