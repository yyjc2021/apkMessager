package p000X;

import java.util.List;

/* renamed from: X.Dhc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28839Dhc implements Runnable {
    public static final String __redex_internal_original_name = "TextStreamingComponent$updateText$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C2JG A02;

    public RunnableC28839Dhc(C2JG c2jg, C2JG c2jg2, int i) {
        this.A01 = c2jg;
        this.A02 = c2jg2;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A03(((List) this.A02.A00()).get(this.A00));
    }
}
