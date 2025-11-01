package p000X;

import java.util.Arrays;

/* renamed from: X.Tuh */
/* loaded from: classes11.dex */
public final class RunnableC59651Tuh implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$3$1";
    public final /* synthetic */ C45191LWl A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC59651Tuh(C45191LWl c45191LWl, Throwable th) {
        this.A00 = c45191LWl;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zA00;
        Throwable th;
        C45191LWl c45191LWl = this.A00;
        TeX teX = (TeX) c45191LWl.A00;
        synchronized (teX.A0M) {
            TEV tev = teX.A06;
            zA00 = tev.A00();
            if (!zA00) {
                C58533TMd c58533TMd = (C58533TMd) teX.A0E.get();
                C57180Si2 c57180Si2 = (C57180Si2) c45191LWl.A03;
                synchronized (c58533TMd) {
                    try {
                        c58533TMd.A02.remove(c57180Si2);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                synchronized (tev) {
                    try {
                        Integer num = tev.A00;
                        if (num != C0RG.A0N && num != C0RG.A01) {
                            tev.A00 = C0RG.A0C;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        if (!zA00) {
            synchronized (teX.A0K) {
                C58890TeV c58890TeV = teX.A08;
                C57180Si2 c57180Si22 = (C57180Si2) c45191LWl.A03;
                TN2 tn2 = c57180Si22.A01;
                Integer num2 = c57180Si22.A02;
                Object obj = c45191LWl.A04;
                th = this.A01;
                c58890TeV.CCJ(tn2, num2, obj, th);
            }
            TeX.A02(teX, (C4LW) c45191LWl.A01, th);
        }
        teX.A0G.markerEnd(8716324, Arrays.hashCode(new Object[]{Integer.valueOf(teX.A00), ((C57180Si2) c45191LWl.A03).A01}), (short) 3);
    }
}
