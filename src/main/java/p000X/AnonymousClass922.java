package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* renamed from: X.922 */
/* loaded from: classes5.dex */
public final class AnonymousClass922 {
    public final C0M4 A00;
    public final InterfaceC50553OYf A01;
    public final C5v8 A02;

    public AnonymousClass922(FbUserSession fbUserSession) {
        C5v8 c5v8 = (C5v8) C272118f.A01(67672);
        this.A00 = AbstractC93734aB.A0L(fbUserSession, 65744);
        this.A02 = c5v8;
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(1200L, TimeUnit.SECONDS);
        c31701Wa.A03(c5v8.A00(60, 200));
        this.A01 = c31701Wa.A02();
    }
}
