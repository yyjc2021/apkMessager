package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class RunnableC118855ij implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedBannerConnectionStatusMonitor$$ExternalSyntheticLambda4";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C472625x A01;
    public final /* synthetic */ EnumC472825z A02;
    public final /* synthetic */ C23M A03;

    public /* synthetic */ RunnableC118855ij(FbUserSession fbUserSession, C472625x c472625x, EnumC472825z enumC472825z, C23M c23m) {
        this.A01 = c472625x;
        this.A00 = fbUserSession;
        this.A02 = enumC472825z;
        this.A03 = c23m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C472625x c472625x = this.A01;
        EnumC472825z enumC472825z = this.A02;
        C23M c23m = this.A03;
        if (enumC472825z == EnumC472825z.A02) {
            C472625x.A02(c472625x, C23N.A04, c23m);
        }
        C472625x.A01(c472625x, enumC472825z);
    }
}
