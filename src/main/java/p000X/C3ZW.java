package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3ZW, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3ZW implements Runnable {
    public static final String __redex_internal_original_name = "DebugOverlayController$$ExternalSyntheticLambda0";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C1XE A01;
    public final /* synthetic */ C28R A02;
    public final /* synthetic */ String A03;

    @NeverInline
    public /* synthetic */ C3ZW(FbUserSession fbUserSession, C1XE c1xe, C28R c28r, String str) {
        this.A01 = c1xe;
        this.A00 = fbUserSession;
        this.A02 = c28r;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1XE c1xe = this.A01;
        FbUserSession fbUserSession = this.A00;
        C28R c28r = this.A02;
        String str = this.A03;
        c1xe.A02();
        c1xe.A03(fbUserSession, c28r, str);
    }
}
