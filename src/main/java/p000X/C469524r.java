package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.24r */
/* loaded from: classes2.dex */
public final class C469524r {
    public final C273418w A01 = C273518x.A00(131142);
    public final C273418w A03 = C273518x.A00(131090);
    public final C273418w A02 = C273518x.A00(131089);
    public final C273418w A00 = C273518x.A00(67321);

    public static final boolean A00() {
        return C18N.A1V(C1DO.A07, C1CO.A08(), 36313952783245292L);
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316555532840158L);
    }

    public final boolean A02() {
        return (C273418w.A0K(this.A01) || ((C4MQ) C273418w.A0D(this.A03)).Ac4(18302912937603400L)) ? false : true;
    }

    public final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (((Boolean) this.A01.A00.get()).booleanValue()) {
            return false;
        }
        this.A00.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343750529001648L)) {
            C4A5 c4a5 = (C4A5) this.A02.A00.get();
            C1DO c1do = C1DO.A07;
            if (!((MobileConfigUnsafeContext) c4a5).AcD(c1do, 72339253698363895L) && !((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36313952782721001L)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A04(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!A00()) {
            return false;
        }
        C4A5 c4a5 = (C4A5) C273418w.A0D(this.A02);
        C1DO c1do = C1DO.A07;
        return C18N.A1V(c1do, c4a5, 72339253698822651L) || C18N.A1V(c1do, C1CO.A08(), 36313952783179755L);
    }
}
