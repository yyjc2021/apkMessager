package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.50F */
/* loaded from: classes4.dex */
public final class C50F {
    public C50G A00;
    public final FbUserSession A01;
    public final C0M4 A02 = new C271818c(16536);

    @NeverInline
    public C50F(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.50F) */
    public static synchronized C50G A00(C50F c50f) {
        C50G c50g;
        synchronized (c50f) {
            c50g = c50f.A00;
            if (c50g == null) {
                c50g = new C50G((MessengerPerUserMsysMailbox) C1C7.A04(c50f.A01, 16585));
                c50f.A00 = c50g;
            }
        }
        return c50g;
    }
}
