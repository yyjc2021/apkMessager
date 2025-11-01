package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvc */
/* loaded from: classes6.dex */
public final class C25376Bvc extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1087058r A01;

    public C25376Bvc() {
        super("MigLargeListItemLayout");
    }

    public static C24063BZk A05(C41681s6 c41681s6) {
        C25376Bvc c25376Bvc = new C25376Bvc();
        C24063BZk c24063BZk = new C24063BZk(c25376Bvc, c41681s6, 0, 0);
        c24063BZk.A03 = AbstractC93744aC.A1b();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24063BZk.A02 = bitSetA1D;
        c24063BZk.A01 = c25376Bvc;
        c24063BZk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24063BZk;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1087058r c1087058r = this.A01;
        InterfaceC162287iU interfaceC162287iU = c1087058r.A01;
        int iOrdinal = c1087058r.A05.ordinal();
        C27375Cto c27375Cto = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? AbstractC26706CiE.A00 : AbstractC26706CiE.A03 : AbstractC26706CiE.A04 : AbstractC26706CiE.A05 : AbstractC26706CiE.A02 : AbstractC26706CiE.A01;
        MigColorScheme migColorScheme = c1087058r.A06;
        E7D e7d = c1087058r.A04;
        InterfaceC162297iV interfaceC162297iV = c1087058r.A03;
        InterfaceC162297iV interfaceC162297iV2 = c1087058r.A02;
        ImmutableList immutableList = c1087058r.A07;
        C18Q.A0W(interfaceC162287iU, c27375Cto, migColorScheme);
        C24701Bk2 c24701Bk2 = new C24701Bk2();
        c24701Bk2.A00 = interfaceC162287iU;
        c24701Bk2.A04 = c27375Cto;
        c24701Bk2.A05 = migColorScheme;
        c24701Bk2.A03 = e7d;
        c24701Bk2.A02 = interfaceC162297iV;
        c24701Bk2.A01 = interfaceC162297iV2;
        c24701Bk2.A06 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24701Bk2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
