package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3Z0, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3Z0 implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionStatusNotificationController$$ExternalSyntheticLambda3";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C472025r A01;
    public final /* synthetic */ String A02;

    @NeverInline
    public /* synthetic */ C3Z0(FbUserSession fbUserSession, C472025r c472025r, String str) {
        this.A01 = c472025r;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C472025r.A01(this.A00, this.A01, this.A02);
    }
}
