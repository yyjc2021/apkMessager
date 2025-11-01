package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mci.SessionedNotificationCenter;

/* renamed from: X.2XD */
/* loaded from: classes2.dex */
public final class C2XD {
    public SessionedNotificationCenter A01;
    public String A02;
    public final FbUserSession A03;
    public final C0M4 A05;
    public final C0M4 A07;
    public final C0M4 A08 = new C271818c(16755);
    public final C0M4 A04 = new C271818c(16422);
    public C4BH A00 = null;
    public final C0M4 A06 = new C271818c(16494);

    public C2XD(FbUserSession fbUserSession) {
        this.A07 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 67049);
        this.A02 = null;
        this.A01 = null;
        this.A03 = fbUserSession;
        Integer num = C1C7.A00;
        this.A05 = new C29931Lm(fbUserSession, 65703);
    }
}
