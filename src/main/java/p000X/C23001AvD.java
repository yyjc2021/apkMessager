package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.AvD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23001AvD extends C1H4 {
    public final C109505Bt A00;

    public C23001AvD(C109505Bt c109505Bt) {
        this.A00 = c109505Bt;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C109505Bt c109505Bt = this.A00;
        C23003AvF c23003AvF = (C23003AvF) C2J4.A00(c479229a, new C22490AmU(14, this, c479229a), new Object[]{c109505Bt});
        C41681s6 c41681s6 = c479229a.A06;
        HeterogeneousMap heterogeneousMap = c109505Bt.A04;
        ArrayList arrayListAX4 = c23003AvF.A00.A00.AX4(C2TA.A01, c41681s6, heterogeneousMap);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(32.0d);
        C29X c29x = new C29X(new C29X(null, new C61682qx(C0RG.A0C, 0, jDoubleToRawLongBits)), new C61682qx(C0RG.A0Y, 0, jDoubleToRawLongBits));
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        Iterator it = arrayListAX4.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4, it);
        }
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, c28u, enumC49622Gn, null, false);
    }
}
