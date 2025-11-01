package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dgy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28799Dgy implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedThemeLoadingStateComponent$getTextCyclingRunnable$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C24351BeO A02;

    @NeverInline
    public RunnableC28799Dgy(C2JG c2jg, C24351BeO c24351BeO, long j) {
        this.A01 = c2jg;
        this.A02 = c24351BeO;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2JG c2jg = this.A01;
        C24351BeO c24351BeO = this.A02;
        c2jg.A06(new C22395Akv(c24351BeO, 7));
        c24351BeO.A00.postDelayed(this, this.A00);
    }
}
