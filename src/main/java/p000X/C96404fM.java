package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import redex.C$StoreFenceHelper;

/* renamed from: X.4fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96404fM extends AbstractC50920Oh2 {
    @Override // p000X.AbstractC50920Oh2
    public QI2 A00(C96224f2 c96224f2) {
        Pb2 pb2 = new Pb2(AbstractC93764aE.A0T(this, c96224f2), c96224f2);
        pb2.A04 = "";
        pb2.A03 = C0RG.A01;
        pb2.A05 = AnonymousClass001.A0t();
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        pb2.A02 = realtimeSinceBootClock;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pb2;
    }

    @Override // p000X.AbstractC50920Oh2
    public boolean A01(C52617PqO c52617PqO) {
        C24750yX.A0G(c52617PqO, 0);
        EnumC96304fB enumC96304fB = c52617PqO.A01;
        return enumC96304fB == EnumC96304fB.A0Q || enumC96304fB == EnumC96304fB.A0F;
    }
}
