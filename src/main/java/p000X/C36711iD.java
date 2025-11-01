package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1iD */
/* loaded from: classes2.dex */
public final class C36711iD {
    public final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((Boolean) AbstractC272018e.A05(98344)).booleanValue() && C18N.A1X(C1CO.A08(), 36316327899573272L);
    }

    @NeverInline
    public final boolean A01(FbUserSession fbUserSession) {
        return A00(fbUserSession) && C18N.A1X(C1CO.A08(), 36316327899835417L);
    }

    public final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (A00(fbUserSession)) {
            return C18N.A1V(C1DO.A07, C1CO.A08(), 36316327900359709L);
        }
        return false;
    }

    @NeverInline
    public final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A00(fbUserSession) && C18N.A1X(C1CO.A08(), 36322203414842029L);
    }

    public final boolean A04(FbUserSession fbUserSession) {
        return A00(fbUserSession) && C18N.A1X(C1CO.A08(), 36316327899966490L) && C18N.A1X(C1CO.A08(), 36316327900032027L);
    }

    public final boolean A05(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return !A01(fbUserSession) && A04(fbUserSession) && C18N.A1X(C1CO.A08(), 36316327900163100L);
    }

    @NeverInline
    public final boolean A06(FbUserSession fbUserSession) {
        return A01(fbUserSession) || A05(fbUserSession);
    }
}
