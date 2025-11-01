package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bvy */
/* loaded from: classes6.dex */
public final class C25398Bvy extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25398Bvy() {
        super("MigCheckbox");
        this.A04 = true;
        this.A06 = true;
    }

    public static BZV A05(C41681s6 c41681s6) {
        C25398Bvy c25398Bvy = new C25398Bvy();
        BZV bzv = new BZV(c25398Bvy, c41681s6, 0, 0);
        bzv.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzv.A02 = bitSetA1D;
        bzv.A01 = c25398Bvy;
        bzv.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzv;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        boolean z = this.A05;
        U9Q u9q = this.A02;
        boolean z2 = this.A04;
        boolean z3 = this.A06;
        C18O.A1K(c41681s6, 0, fbUserSession);
        C24750yX.A0G(migColorScheme, 2);
        C22931Au3 c22931Au3 = (C22931Au3) AbstractC272018e.A05(82007);
        BZK bzkA05 = C25467Bx5.A05(c41681s6);
        C25467Bx5 c25467Bx5 = bzkA05.A01;
        c25467Bx5.A03 = fbUserSession;
        BitSet bitSet = bzkA05.A02;
        bitSet.set(3);
        c25467Bx5.A07 = migColorScheme;
        bitSet.set(2);
        c25467Bx5.A08 = Boolean.valueOf(z);
        if (u9q == null) {
            u9q = C22931Au3.A04;
        }
        c25467Bx5.A05 = u9q;
        bitSet.set(0);
        c25467Bx5.A06 = C22931Au3.A05;
        C1GB c1gb = c41681s6.A02;
        c25467Bx5.A04 = c1gb == null ? null : ((C25398Bvy) c1gb).A01;
        C0M4 c0m4 = c22931Au3.A00.A00;
        C45761zk c45761zk = (C45761zk) c0m4.get();
        EnumC34131dQ enumC34131dQ = C22931Au3.A01;
        EnumC45771zl enumC45771zl = C22931Au3.A03;
        bzkA05.A2O(c45761zk.A05(enumC34131dQ, enumC45771zl));
        bzkA05.A2P(((C45761zk) c0m4.get()).A05(C22931Au3.A02, enumC45771zl));
        AbstractC22355AkG.A1F(bzkA05, EnumC45451zD.A07);
        C25467Bx5 c25467Bx52 = bzkA05.A01;
        c25467Bx52.A0C = false;
        c25467Bx52.A00 = AbstractC22352AkD.A01(bzkA05, 32.0f);
        bzkA05.A02.set(4);
        bzkA05.A2M(z3);
        bzkA05.A01.A09 = z2;
        AbstractC165617oR.A1K(bzkA05, bzkA05.A02, bzkA05.A03);
        C25467Bx5 c25467Bx53 = bzkA05.A01;
        C24750yX.A0C(c25467Bx53);
        return c25467Bx53;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), this.A02, this.A03, Boolean.valueOf(this.A06), this.A00};
    }
}
