package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38645ITl extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38645ITl() {
        super("LazyComponent");
    }

    public static II7 A05(C41681s6 c41681s6) {
        C38645ITl c38645ITl = new C38645ITl();
        II7 ii7 = new II7(c38645ITl, c41681s6, 0, 0);
        ii7.A03 = AbstractC36435HSq.A1b("bloksContext");
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ii7.A02 = bitSetA1D;
        ii7.A01 = c38645ITl;
        ii7.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ii7;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        if (l02 == null) {
            return null;
        }
        return C36597Ha8.A01(c41681s6, l02, c118825ig);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
