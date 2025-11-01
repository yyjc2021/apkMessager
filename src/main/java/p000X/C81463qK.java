package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3qK */
/* loaded from: classes3.dex */
public final class C81463qK {
    public final C273418w A07 = C273518x.A00(131091);
    public final C273418w A05 = C273518x.A00(131141);
    public final C273418w A02 = C273518x.A00(69541);
    public final C273418w A03 = C273518x.A00(68199);
    public final C273418w A06 = C273518x.A00(66055);
    public final C273418w A04 = C273318u.A00(68007);
    public final C273418w A00 = C273518x.A00(67762);
    public final C273418w A01 = C273518x.A00(114862);

    public static final InterfaceC90164Io A00(C81463qK c81463qK) {
        return (InterfaceC90164Io) c81463qK.A07.A00.get();
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A05(fbUserSession), 72341328167443213L);
    }

    public static final boolean A02(FbUserSession fbUserSession, C6HV c6hv) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C6HW.A03(c6hv) || AbstractC12100Xa.A15(AbstractC16250gj.A1H(C6HV.A03, C6HV.A0f), c6hv)) {
            return false;
        }
        return C18N.A1X(C1CO.A03(), 72341328169540387L);
    }

    public static final boolean A03(FbUserSession fbUserSession, C6HV c6hv) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c6hv);
        if (C6HW.A03(c6hv) && C18N.A1X(C1CO.A03(), 72341152073980511L)) {
            return zA0Q;
        }
        return false;
    }

    public static final boolean A04(FbUserSession fbUserSession, C6HV c6hv, Integer num) {
        C4A5 c4a5A03;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        if (num != C0RG.A01) {
            return false;
        }
        if (C6HV.A00.A09(c6hv)) {
            c4a5A03 = C1CO.A03();
            j = 72341671765679587L;
        } else {
            if (!C6HW.A03(c6hv)) {
                return false;
            }
            c4a5A03 = C1CO.A03();
            j = 72341671764827609L;
        }
        return C18N.A1X(c4a5A03, j);
    }

    public static final boolean A05(FbUserSession fbUserSession, C6HV c6hv, Integer num) {
        C4A5 c4a5A03;
        long j;
        C24750yX.A0H(fbUserSession, 0, num);
        if (num != C0RG.A0C) {
            return false;
        }
        if (C6HV.A00.A09(c6hv)) {
            c4a5A03 = C1CO.A03();
            j = 72341671764893146L;
        } else {
            if (!C6HW.A03(c6hv)) {
                return false;
            }
            c4a5A03 = C1CO.A03();
            j = 72341671765089756L;
        }
        return C18N.A1X(c4a5A03, j);
    }

    public final boolean A06() {
        return C273418w.A0D(this.A05) != C02P.A0j;
    }

    public final boolean A07() {
        return C273418w.A0D(this.A05) != C02P.A0j;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A08(FbUserSession fbUserSession, ThreadKey threadKey, C6HV c6hv) {
        boolean z;
        C24750yX.A0H(fbUserSession, 0, c6hv);
        if (C6HV.A00.A09(c6hv)) {
            z = ((C146316sN) C273418w.A0D(this.A02)).A00(fbUserSession, threadKey);
        }
        if (!z) {
            if (threadKey != null && threadKey.A15()) {
                if (C18N.A1V(C1DO.A0A, A00(this), 36323023755169526L)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean A09(FbUserSession fbUserSession, ThreadKey threadKey, C6HV c6hv) {
        InterfaceC90164Io interfaceC90164IoA09;
        long j;
        C24750yX.A0H(fbUserSession, 0, c6hv);
        C6HW c6hw = C6HV.A00;
        if (C6HW.A03(c6hv)) {
            interfaceC90164IoA09 = C273418w.A09(this.A00);
            j = 36321052384707785L;
        } else {
            if (!c6hw.A09(c6hv) || threadKey == null) {
                return false;
            }
            boolean zA16 = threadKey.A16();
            interfaceC90164IoA09 = C273418w.A09(this.A00);
            j = zA16 ? 36321052381889718L : 36321052383200448L;
        }
        return C18N.A1X(interfaceC90164IoA09, j);
    }

    public final boolean A0A(FbUserSession fbUserSession, ThreadKey threadKey, C6HV c6hv, boolean z) {
        C18O.A1L(fbUserSession, 0, c6hv);
        if (!C18N.A1X(A00(this), 2342156605514128816L) || C6HW.A04(c6hv)) {
            return false;
        }
        return !((C146316sN) C273418w.A0D(this.A02)).A00(fbUserSession, threadKey) || z || c6hv == C6HV.A0j || threadKey == null || !threadKey.A16() || !C18N.A1X(A00(this), 36315198323631680L);
    }

    public final boolean A0B(FbUserSession fbUserSession, C6HV c6hv) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c6hv);
        boolean zA03 = C6HW.A03(c6hv);
        if (zA03 && C18N.A1X(C1CO.A03(), 72341152073849437L)) {
            return zA0Q;
        }
        if (zA03 && A01(fbUserSession)) {
            return zA0Q;
        }
        return false;
    }

    public final boolean A0C(C6HV c6hv) {
        if (c6hv != null && ((c6hv == C6HV.A0I || c6hv == C6HV.A08 || c6hv == C6HV.A0D || c6hv == C6HV.A0F) && C18N.A1X(A00(this), 36315331467159192L))) {
            return true;
        }
        if (c6hv == C6HV.A0q && C18N.A1X(A00(this), 36315331467224729L)) {
            return true;
        }
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(2342157112320401510L);
    }
}
