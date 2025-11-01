package p000X;

import java.util.concurrent.Future;

/* loaded from: classes7.dex */
public final class HCS implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerLoaderController$RemovePendingFutureAfterCompletionCallback";
    public final Future A00;
    public final /* synthetic */ EH2 A01;

    public HCS(EH2 eh2, Future future) {
        this.A01 = eh2;
        this.A00 = future;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A0I.remove(this.A00);
    }
}
