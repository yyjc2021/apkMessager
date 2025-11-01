package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.6dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138086dQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53292Zf A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C138086dQ() {
        super("MigProfileImagePlaceholder");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C53292Zf c53292Zf = this.A00;
        MigColorScheme migColorScheme = this.A01;
        C78993ln c78993lnA05 = C78983lm.A05(c41681s6);
        c78993lnA05.A2R(migColorScheme.Aoq());
        float f = c53292Zf.A06;
        c78993lnA05.A2Q(f);
        c78993lnA05.A0p(f);
        c78993lnA05.A0a(f);
        return c78993lnA05.A2O();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
