package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.RVb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54971RVb implements Runnable {
    public static final String __redex_internal_original_name = "LocationPackageOperation$1";
    public final /* synthetic */ C45197LWs A00;
    public final /* synthetic */ C51718Oyn A01;
    public final /* synthetic */ C52698Prq A02;
    public final /* synthetic */ C54713RJu A03;
    public final /* synthetic */ C54713RJu A04;
    public final /* synthetic */ C54713RJu A05;

    public RunnableC54971RVb(C45197LWs c45197LWs, C51718Oyn c51718Oyn, C52698Prq c52698Prq, C54713RJu c54713RJu, C54713RJu c54713RJu2, C54713RJu c54713RJu3) {
        this.A01 = c51718Oyn;
        this.A04 = c54713RJu;
        this.A00 = c45197LWs;
        this.A02 = c52698Prq;
        this.A05 = c54713RJu2;
        this.A03 = c54713RJu3;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54713RJu c54713RJu;
        try {
            c54713RJu = this.A04;
            c54713RJu.value = this.A00.get();
        } catch (InterruptedException | CancellationException | ExecutionException unused) {
            c54713RJu = this.A04;
            c54713RJu.value = null;
        }
        C51718Oyn c51718Oyn = this.A01;
        synchronized (c51718Oyn) {
            c51718Oyn.A00 |= 1;
            C51718Oyn.A01(c51718Oyn, this.A02, c54713RJu.value, this.A05.value, this.A03.value);
        }
    }
}
