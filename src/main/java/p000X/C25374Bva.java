package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bva, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25374Bva extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A01;

    public C25374Bva() {
        super("ProfileCardHeaderComponent");
    }

    public static C24011BXk A05(C41681s6 c41681s6) {
        C25374Bva c25374Bva = new C25374Bva();
        C24011BXk c24011BXk = new C24011BXk(c25374Bva, c41681s6, 0, 0);
        c24011BXk.A03 = new String[]{"colorScheme", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24011BXk.A02 = bitSetA1D;
        c24011BXk.A01 = c25374Bva;
        c24011BXk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24011BXk;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A01;
        MigColorScheme migColorScheme = this.A00;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0I();
        anonymousClass273A01.A1a(null);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A0K();
        c2heA0o.A2q(str);
        c2heA0o.A2L(str);
        c2heA0o.A2D(true);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2b();
        c2heA0o.A2V();
        c2heA0o.A0G();
        c2heA0o.A2g(1);
        AbstractC165617oR.A1F(c2heA0o, EnumC45451zD.A05);
        AbstractC165617oR.A1H(c2heA0o, EnumC45451zD.A06);
        anonymousClass273A01.A2O(c2heA0o);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null, this.A01};
    }
}
