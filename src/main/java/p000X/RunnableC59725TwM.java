package p000X;

import java.util.Arrays;

/* renamed from: X.TwM */
/* loaded from: classes11.dex */
public final class RunnableC59725TwM implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$11";
    public final /* synthetic */ TeX A00;
    public final /* synthetic */ C57180Si2 A01;
    public final /* synthetic */ TN2 A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ boolean A04;

    public RunnableC59725TwM(TeX teX, C57180Si2 c57180Si2, TN2 tn2, Integer num, boolean z) {
        this.A00 = teX;
        this.A02 = tn2;
        this.A03 = num;
        this.A01 = c57180Si2;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        TN2 tn2;
        TeX teX = this.A00;
        synchronized (teX.A0K) {
            C58890TeV c58890TeV = teX.A08;
            tn2 = this.A02;
            Integer num = this.A03;
            C57180Si2 c57180Si2 = this.A01;
            c58890TeV.CCs(tn2, num, c57180Si2 != null ? c57180Si2.A03 : null, this.A04);
        }
        teX.A0G.markerEnd(8716324, Arrays.hashCode(new Object[]{Integer.valueOf(teX.A00), tn2}), (short) 2);
    }
}
