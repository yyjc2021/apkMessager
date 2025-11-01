package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.8VE */
/* loaded from: classes5.dex */
public final class C8VE {
    public final C273418w A00 = C273518x.A00(66086);

    public final boolean A00(FbUserSession fbUserSession, User user) {
        if (!((C41321rL) this.A00.A00.get()).A0A(fbUserSession)) {
            return false;
        }
        C2LD c2ld = user.A0g;
        return c2ld == C2LD.A05 || c2ld == C2LD.A06 || c2ld == C2LD.A0F;
    }
}
