package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1gQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35701gQ {
    public final C273418w A00 = C273518x.A00(67656);

    public static final boolean A00(FbUserSession fbUserSession, EnumC28201Db enumC28201Db) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341555800906816L) || enumC28201Db == EnumC28201Db.A0G || enumC28201Db == EnumC28201Db.A0F || enumC28201Db == EnumC28201Db.A0E || enumC28201Db == EnumC28201Db.A0H;
    }

    public final boolean A01(FbUserSession fbUserSession) {
        if (A02(fbUserSession)) {
            return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320257795965070L) || C18N.A1X(C1CO.A03(), 72343230837958401L);
        }
        return false;
    }

    public final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
            return false;
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02();
        if (!fbUserSessionImpl.A04) {
            String str = fbUserSessionImpl.A00;
            if (AbstractC272018e.A05(66266) != null && (!C24750yX.areEqual(str, r0))) {
                return false;
            }
        }
        if (((C1YA) this.A00.A00.get()).A00()) {
            return false;
        }
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320257794654340L) && !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230837958401L)) {
            if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36319136813759488L)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A03(FbUserSession fbUserSession) {
        return A02(fbUserSession) && C18N.A1X(C1CO.A08(), 36320257794785413L);
    }

    @NeverInline
    public final boolean A04(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A02(fbUserSession) && C18N.A1X(C1CO.A08(), 36320257795309705L);
    }

    public final boolean A05(FbUserSession fbUserSession) {
        return A02(fbUserSession) && C18N.A1X(C1CO.A08(), 36320257796423825L);
    }

    public final boolean A06(FbUserSession fbUserSession, C35641gK c35641gK) {
        boolean zA1X;
        boolean z = c35641gK.A00() == EnumC28011By.A0M;
        switch (c35641gK.A01().ordinal()) {
            case 5:
            case 6:
            case 8:
            case 17:
                zA1X = C18N.A1X(C1CO.A03(), 72343230837958401L);
                break;
            case 7:
            case 9:
            case 10:
            case 13:
            case 14:
            case 15:
            default:
                zA1X = false;
                break;
            case 11:
            case 12:
                zA1X = true;
                break;
            case 16:
                zA1X = C18N.A1X(C1CO.A08(), 36322070270855716L);
                break;
        }
        return A02(fbUserSession) && z && zA1X;
    }
}
