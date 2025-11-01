package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Sk */
/* loaded from: classes2.dex */
public final class C31351Sk {
    public final C273418w A00 = C273518x.A00(131089);
    public final C273418w A03 = C273318u.A00(68007);
    public final C273418w A01 = C273318u.A00(68485);
    public final C273418w A02 = C273518x.A00(98397);

    public static final boolean A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318608527407090L);
    }

    public static final boolean A01() {
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), 36322169055693428L);
    }

    public static final boolean A02() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321653659224021L);
    }

    public static final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315932764547540L);
    }

    public static final boolean A04(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326017345805205L);
    }

    public static final boolean A05(boolean z) {
        Object objA05 = AbstractC272018e.A05(66263);
        if (z) {
            return true;
        }
        return objA05.equals(TriState.YES) && C18N.A1X(C1CO.A08(), 36321249932101023L);
    }

    public final boolean A06() {
        this.A01.A00.get();
        return !C31481Sx.A00();
    }

    @NeverInline
    public final boolean A07(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A05(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322169055103598L));
    }

    public final boolean A08(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A06() && C18N.A1X(C1CO.A08(), 2342163421627236676L);
    }

    public final boolean A09(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A02.A00;
        return (((AbstractC90794Lp) c0m4.get()).A0R() || ((AbstractC90794Lp) c0m4.get()).A0T() || !C18N.A1X(C1CO.A08(), 36325141172476053L)) ? false : true;
    }
}
