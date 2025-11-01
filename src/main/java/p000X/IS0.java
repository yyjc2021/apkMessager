package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IS0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167227rv A02;

    public IS0() {
        super("MediaSyncAdCountdownPluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C167227rv c167227rv = this.A02;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(c41681s6, 0);
        int iA04 = AbstractC93754aD.A04(fbUserSession, c167227rv, 1);
        C24750yX.A0G(migColorScheme, 3);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A00.A05 = true;
        ITV itv = new ITV();
        IHJ ihj = new IHJ(itv, c41681s6, 0, 0);
        String[] strArr = {"adDurationFetcherDelegate", "colorScheme", "fbUserSession"};
        ihj.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        ihj.A02 = bitSetA1D;
        ihj.A01 = itv;
        ihj.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itv.A02 = fbUserSession;
        bitSetA1D.set(iA04);
        itv.A04 = migColorScheme;
        bitSetA1D.set(1);
        itv.A00 = 1;
        itv.A01 = 1;
        itv.A03 = new C40675JNs(c167227rv);
        AbstractC93744aC.A1G(ihj, bitSetA1D, strArr, 0, 3);
        return AbstractC165607oQ.A0X(c26uA00, ihj.A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        MigColorScheme migColorScheme = this.A01;
        Integer numA0m = AbstractC36436HSr.A0m();
        return new Object[]{migColorScheme, numA0m, this.A00, numA0m, this.A02};
    }
}
