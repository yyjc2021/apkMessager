package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.DiJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28882DiJ implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNullStateView$startDonutRotateAnimation$2";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C23065AwW A03;
    public final /* synthetic */ Function0 A04;

    public RunnableC28882DiJ(C23065AwW c23065AwW, Function0 function0, float f, int i, long j) {
        this.A01 = i;
        this.A03 = c23065AwW;
        this.A00 = f;
        this.A02 = j;
        this.A04 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.A01;
        if (i <= 1) {
            this.A04.invoke();
            return;
        }
        C23065AwW.A05(this.A03, this.A04, this.A00, i - 1, this.A02, 0L);
    }
}
