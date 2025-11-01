package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

@Deprecated
/* renamed from: X.At9 */
/* loaded from: classes6.dex */
public final class C22877At9 extends AbstractC63432tz {
    public static final U9Q A03 = EnumC45781zm.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C22877At9() {
        super("MigLoadingProgress");
        this.A01 = A03;
        this.A00 = -1;
    }

    @NeverInline
    public static C22876At8 A05(C41681s6 c41681s6) {
        return new C22876At8(c41681s6, new C22877At9());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A02;
        int iA00 = this.A00;
        U9Q u9q = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1J(migColorScheme, u9q);
        if (iA00 == -1) {
            iA00 = C0CS.A00(C41681s6.A00(c41681s6), 50.0f);
        }
        C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
        c1071951tA05.A2P(migColorScheme.CsG(u9q));
        c1071951tA05.A0L();
        c1071951tA05.A0G();
        c1071951tA05.A1J(iA00);
        c1071951tA05.A19(iA00);
        C18Q.A0O(c1071951tA05);
        C1071851s c1071851s = c1071951tA05.A01;
        C24750yX.A0C(c1071851s);
        return c1071851s;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A02, this.A01, this.A00);
    }
}
