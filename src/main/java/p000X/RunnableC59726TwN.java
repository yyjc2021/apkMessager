package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.TwN */
/* loaded from: classes11.dex */
public final class RunnableC59726TwN implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$12";
    public final /* synthetic */ int A00;
    public final /* synthetic */ TeX A01;
    public final /* synthetic */ TNC A02;
    public final /* synthetic */ TNC A03;
    public final /* synthetic */ ImmutableList A04;

    public RunnableC59726TwN(TeX teX, TNC tnc, TNC tnc2, ImmutableList immutableList, int i) {
        this.A01 = teX;
        this.A04 = immutableList;
        this.A00 = i;
        this.A03 = tnc;
        this.A02 = tnc2;
    }

    @Override // java.lang.Runnable
    public void run() {
        TeX teX = this.A01;
        synchronized (teX.A0K) {
            teX.A08.BzI(this.A03, this.A02, this.A04, this.A00);
        }
    }
}
