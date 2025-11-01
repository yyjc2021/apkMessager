package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bwp */
/* loaded from: classes6.dex */
public final class C25451Bwp extends AbstractC63432tz {
    public static final CJ9 A05 = CJ9.A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CJ9 A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BW5 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BW6 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25451Bwp() {
        super("MigNux");
        this.A00 = A05;
        this.A04 = false;
    }

    public static BZ5 A05(C41681s6 c41681s6) {
        C25451Bwp c25451Bwp = new C25451Bwp();
        BZ5 bz5 = new BZ5(c25451Bwp, c41681s6, 0, 0);
        bz5.A03 = new String[]{"colorScheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bz5.A02 = bitSetA1D;
        bz5.A01 = c25451Bwp;
        bz5.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz5;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A03;
        BW5 bw5 = this.A01;
        BW6 bw6 = this.A02;
        CJ9 cj9 = this.A00;
        boolean z = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1M(migColorScheme, 1, cj9);
        if (!((bw6 != null) ^ AnonymousClass001.A1S(bw5))) {
            throw C18N.A0k();
        }
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C24750yX.A0G(fbUserSessionA09, 1);
        C24663BjQ c24663BjQ = new C24663BjQ();
        c24663BjQ.A00 = fbUserSessionA09;
        c24663BjQ.A05 = migColorScheme;
        c24663BjQ.A06 = z;
        c24663BjQ.A02 = cj9;
        c24663BjQ.A03 = bw5;
        c24663BjQ.A04 = bw6;
        c24663BjQ.A01 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA01.A2P(c24663BjQ);
        c26uA01.A0Y(1.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A03, this.A01, this.A02, Boolean.valueOf(this.A04)};
    }
}
