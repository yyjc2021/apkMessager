package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3aR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC74033aR implements Runnable, C0M5 {
    public static final String __redex_internal_original_name = "ExecutorsUserScopeExecutorNotify$1";
    public final /* synthetic */ C1BT A00;
    public final /* synthetic */ C4FG A01;
    public final /* synthetic */ C1C0 A02;
    public final /* synthetic */ Runnable A03;

    @NeverInline
    public RunnableC74033aR(C1BT c1bt, C4FG c4fg, C1C0 c1c0, Runnable runnable) {
        this.A00 = c1bt;
        this.A03 = runnable;
        this.A02 = c1c0;
        this.A01 = c4fg;
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this.A03;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1C0 c1c0 = this.A02;
        C4FG c4fg = this.A01;
        c1c0.A02(c4fg);
        try {
            this.A03.run();
        } finally {
            c1c0.A01(c4fg);
        }
    }
}
