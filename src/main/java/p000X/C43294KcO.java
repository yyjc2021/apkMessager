package p000X;

import java.util.TimerTask;

/* renamed from: X.KcO */
/* loaded from: classes8.dex */
public final class C43294KcO extends TimerTask {
    public static final String __redex_internal_original_name = "StripSlidingController$1";
    public final /* synthetic */ J6G A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ Integer A02;

    public C43294KcO(J6G j6g, Integer num, Integer num2) {
        this.A00 = j6g;
        this.A02 = num;
        this.A01 = num2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.A00.A06.execute(new RunnableC42923KRb(this));
    }
}
