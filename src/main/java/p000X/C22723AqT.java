package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.AqT */
/* loaded from: classes6.dex */
public final class C22723AqT extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C22723AqT() {
        super("MigDivider");
        this.A00 = 0;
    }

    public static C22722AqS A05(C41681s6 c41681s6) {
        return new C22722AqS(c41681s6, new C22723AqT());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A01;
        int i = this.A00;
        C24750yX.A0I(c41681s6, migColorScheme);
        C51542Pz c51542PzA05 = C51532Py.A05(c41681s6);
        c51542PzA05.A2P(1.0f);
        c51542PzA05.A2Q(migColorScheme.Aw9());
        c51542PzA05.A2R(i);
        if (i == 0) {
            c51542PzA05.A0q(100.0f);
        } else {
            c51542PzA05.A0b(100.0f);
        }
        return c51542PzA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1a(this.A01, this.A00);
    }
}
