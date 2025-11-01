package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfq */
/* loaded from: classes6.dex */
public final class C24441Bfq extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C27610CyY A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C27610CyY c27610CyY = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        c27610CyY.A02 = c41681s6;
        C25368BvU c25368BvU = new C25368BvU();
        BYZ byz = new BYZ(c25368BvU, c41681s6, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "isHaloLayout", "viewController"};
        byz.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        byz.A02 = bitSetA1D;
        byz.A01 = c25368BvU;
        byz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25368BvU.A00 = this.A00;
        bitSetA1D.set(1);
        c25368BvU.A02 = this.A01;
        bitSetA1D.set(0);
        c25368BvU.A03 = c27610CyY;
        bitSetA1D.set(3);
        c25368BvU.A04 = this.A03;
        bitSetA1D.set(2);
        byz.A1m(c27610CyY.A03);
        AbstractC88894Cm.A02(bitSetA1D, strArr);
        C25368BvU c25368BvU2 = byz.A01;
        C52052Sj c52052SjNewEventTrigger = c25368BvU2.A01;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(byz.A00, c25368BvU2, 1753227300);
        }
        byz.A01.A01 = c52052SjNewEventTrigger;
        byz.A0D();
        C25368BvU c25368BvU3 = byz.A01;
        C24750yX.A0C(c25368BvU3);
        return c25368BvU3;
    }
}
