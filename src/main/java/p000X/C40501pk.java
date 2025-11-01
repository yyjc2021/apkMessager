package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1pk */
/* loaded from: classes2.dex */
public final class C40501pk {
    public final C273418w A00 = C273518x.A00(67656);
    public final C273418w A01 = C273518x.A00(67655);

    public static final boolean A00() {
        return C18N.A1X(C1CO.A08(), 36323964353205284L) || C18N.A1X(C1CO.A03(), 72341950939668475L);
    }

    public static final boolean A01() {
        return C18N.A1X(C1CO.A08(), 36323964352156696L) || C18N.A1X(C1CO.A03(), 72341950938161133L);
    }

    public static final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323964353664042L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341950940717063L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340860017055777L);
    }

    public static final boolean A03(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323964353598505L) || C18N.A1X(C1CO.A03(), 72341950940651526L);
    }

    public static final boolean A04(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323964352549916L) || C18N.A1X(C1CO.A03(), 72341950938226670L);
    }

    public static final boolean A05(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323964351960085L) || C18N.A1X(C1CO.A03(), 72341950937702378L) || C18N.A1X(C1CO.A03(), 72342599479075775L);
    }

    public static final boolean A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323964352091159L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341950937833451L);
    }

    public static final boolean A07(C40501pk c40501pk) {
        return (((C1YA) c40501pk.A00.A00.get()).A00() || ((C34421dv) c40501pk.A01.A00.get()).A01() || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052373173372L)) ? false : true;
    }

    public final boolean A08() {
        if (A07(this) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052374156419L)) {
            return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323964354909236L);
        }
        return false;
    }

    public final boolean A09(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323964355105846L) && A05(fbUserSession);
    }

    public final boolean A0A(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 1);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
        C24750yX.A0C(strBGD);
        return C24750yX.areEqual(str, strBGD) && A07(this) && C18N.A1X(C1CO.A08(), 36321052374156419L);
    }
}
