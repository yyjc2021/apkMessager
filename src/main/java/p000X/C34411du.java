package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.1du */
/* loaded from: classes2.dex */
public final class C34411du {
    public static final Capabilities A00;
    public static final Capabilities A01;
    public static final Capabilities A02;
    public static final Capabilities A03;
    public static final Capabilities A04;
    public static final Capabilities A05;
    public static final Capabilities A06;

    static {
        C1DG c1dg = Capabilities.A01;
        A06 = c1dg.A02(1, 0, 27, 28, 8, 12, 29, 26, 14, 19, 30, 33, 32, 31, 34, 10, 11, 35, 58, 37, 36, 39, 40, 41, 42, 43, 52, 53, 54, 55, 56, 57, 44, 45, 48, 50, 51, 15, 2, 60, 9, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 79, 80, 81, 82, 83, 84, 86);
        A05 = c1dg.A02(27, 28, 8, 29, 14, 19, 30, 32, 31, 35, 58, 37, 36, 39, 41, 42, 43, 52, 53, 54, 55, 56, 57, 60, 9, 64, 69, 70, 71, 72, 73, 74, 75, 76, 85, 82);
        A04 = c1dg.A02(1, 0, 27, 28, 8, 12, 14, 30, 33, 32, 31, 34, 10, 58, 37, 36, 39, 40, 41, 42, 43, 52, 53, 54, 55, 56, 57, 44, 45, 48, 50, 51, 60, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 79, 80, 81, 82, 83, 84, 86);
        A03 = c1dg.A02(1, 28, 36, 8, 46, 47, 49, 42, 41, 34, 10, 38, 61, 56, 66, 68, 69, 70, 71, 72, 73, 74, 75, 76, 58, 48, 57, 80, 81, 82, 83, 84, 86);
        A01 = c1dg.A02(1, 27, 28, 8, 29, 14, 19, 30, 33, 32, 31, 34, 10, 35, 58, 37, 36, 39, 41, 42, 43, 52, 53, 54, 55, 56, 57, 44, 45, 50, 51, 15, 2, 60, 9, 64, 69, 70, 71, 72, 73, 74, 75, 76, 77, 79, 80, 83, 84, 82, 86);
        A00 = c1dg.A02(1, 0, 27, 28, 8, 29, 26, 14, 19, 30, 33, 32, 31, 34, 10, 11, 35, 58, 37, 36, 39, 40, 41, 42, 43, 52, 53, 54, 55, 56, 57, 45, 50, 51, 15, 2, 60, 9, 64, 65, 66, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 79, 80, 81, 82, 83, 84, 86);
        A02 = Capabilities.A02;
    }

    public static final int A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (C18P.A1O()) {
            return 1;
        }
        String str = ((FbUserSessionImpl) C18P.A0K()).A00;
        if (AbstractC272018e.A05(66266) != null && !C24750yX.areEqual(str, AbstractC272018e.A05(66266))) {
            return 2;
        }
        C1YA c1ya = (C1YA) C272118f.A01(67656);
        C34421dv c34421dv = (C34421dv) C272118f.A01(67655);
        C272118f.A01(67653);
        if (c1ya.A01(fbUserSession)) {
            return 6;
        }
        if (c34421dv.A01()) {
            return 7;
        }
        return C34431dw.A00(fbUserSession) ? 8 : 0;
    }

    public final Capabilities A01(FbUserSession fbUserSession) {
        int iA00 = A00(fbUserSession);
        if (iA00 == 0) {
            return A06;
        }
        if (iA00 == 1) {
            return A03;
        }
        if (iA00 == 2) {
            return A04;
        }
        if (iA00 == 6) {
            return A01;
        }
        if (iA00 == 7) {
            return A05;
        }
        if (iA00 == 8) {
            return A00;
        }
        C18960nH.A0G("AccountCapabilityFactory", "Wrong account type when computing account capabilities.");
        return A02;
    }
}
