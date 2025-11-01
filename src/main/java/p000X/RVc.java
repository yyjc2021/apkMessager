package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes10.dex */
public final class RVc implements Runnable {
    public static final String __redex_internal_original_name = "LocationPackageOperation$2";
    public final /* synthetic */ C51718Oyn A00;
    public final /* synthetic */ C52698Prq A01;
    public final /* synthetic */ C51717Oym A02;
    public final /* synthetic */ C54713RJu A03;
    public final /* synthetic */ C54713RJu A04;
    public final /* synthetic */ C54713RJu A05;

    public RVc(C51718Oyn c51718Oyn, C52698Prq c52698Prq, C51717Oym c51717Oym, C54713RJu c54713RJu, C54713RJu c54713RJu2, C54713RJu c54713RJu3) {
        this.A00 = c51718Oyn;
        this.A05 = c54713RJu;
        this.A02 = c51717Oym;
        this.A01 = c52698Prq;
        this.A04 = c54713RJu2;
        this.A03 = c54713RJu3;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54713RJu c54713RJu;
        try {
            c54713RJu = this.A05;
            c54713RJu.value = this.A02.get();
        } catch (InterruptedException | CancellationException | ExecutionException unused) {
            c54713RJu = this.A05;
            c54713RJu.value = null;
        }
        C51718Oyn c51718Oyn = this.A00;
        synchronized (c51718Oyn) {
            c51718Oyn.A00 |= 2;
            C51718Oyn.A01(c51718Oyn, this.A01, this.A04.value, c54713RJu.value, this.A03.value);
        }
    }
}
