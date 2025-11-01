package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.IRx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38605IRx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38605IRx() {
        super("NTActivityIndicatorComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
        c1071951tA05.A2P(l02.Af3(c118825ig, 55, 85, 0));
        float f = l02.BGC(56, "SMALL").equals("SMALL") ? 16 : 48;
        c1071951tA05.A0p(f);
        c1071951tA05.A0a(f);
        c1071951tA05.A0D();
        return c1071951tA05.A01;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
