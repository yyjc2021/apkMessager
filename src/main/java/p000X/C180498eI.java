package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8eI */
/* loaded from: classes5.dex */
public final class C180498eI {
    public final C273418w A00;
    public final FbUserSession A01;

    public C180498eI(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67855);
    }

    @NeverInline
    public final boolean A00(long j) {
        C0M4 c0m4 = this.A00.A00;
        return ((C52712Wn) c0m4.get()).A00(52, j) && ((C52712Wn) c0m4.get()).A00(1, j);
    }
}
