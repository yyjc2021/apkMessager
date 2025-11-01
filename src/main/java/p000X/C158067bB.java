package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.7bB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158067bB {
    public static C0CW A00(C0CW c0cw, int i) {
        return c0cw.A00(new C42724KIw(i));
    }

    public static C58462jc A01(C58462jc c58462jc) {
        return (C58462jc) A00(A00(C0CW.A01.A00(c58462jc), 10), 11).A00;
    }

    public static String A02(C58462jc c58462jc) {
        return (String) A00(A00(A00(C0CW.A01.A00(c58462jc), 12), 13), 1).A00;
    }

    public String A03(FbUserSession fbUserSession, C58462jc c58462jc) {
        return ((FbUserSessionImpl) fbUserSession).A00.equals(A02(c58462jc)) ? (String) A00(A00(A00(C0CW.A01.A00(c58462jc), 2), 3), 4).A00 : A02(c58462jc);
    }

    public String A04(FbUserSession fbUserSession, C58462jc c58462jc) {
        C0CW c0cwA00;
        int i;
        boolean zEquals = ((FbUserSessionImpl) fbUserSession).A00.equals(A02(c58462jc));
        C0CW c0cwA002 = C0CW.A01.A00(c58462jc);
        if (zEquals) {
            c0cwA00 = A00(A00(c0cwA002, 0), 5);
            i = 6;
        } else {
            c0cwA00 = A00(A00(c0cwA002, 7), 8);
            i = 9;
        }
        return (String) A00(c0cwA00, i).A00;
    }
}
