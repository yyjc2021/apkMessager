package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.MzM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48327MzM {
    public final C273418w A00;
    public final FbUserSession A01;

    @NeverInline
    public C48327MzM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C18N.A0L();
    }

    public void A00(String str) {
        C24750yX.A0G(str, 0);
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.Co4(C18O.A0K(AbstractC28041Cc.A04, str));
        c48cA0A.commit();
    }
}
