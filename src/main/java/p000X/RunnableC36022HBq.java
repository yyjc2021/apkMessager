package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.HBq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36022HBq implements Runnable {
    public static final String __redex_internal_original_name = "OmnipickerRealtimeSearchViewModelController$initCommunitySize$1";
    public final /* synthetic */ C34554GbR A00;
    public final /* synthetic */ ListenableFuture A01;

    public RunnableC36022HBq(C34554GbR c34554GbR, ListenableFuture listenableFuture) {
        this.A01 = listenableFuture;
        this.A00 = c34554GbR;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [long] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        long j;
        ?? A07 = "OmnipickerRealtimeSearchViewModelController";
        try {
            A07 = AnonymousClass001.A07(this.A01.get());
            j = A07;
        } catch (InterruptedException e) {
            e = e;
            str = "InterruptedException while fetching community size.";
            str2 = A07;
            C18960nH.A0Q(str2, e, str);
            j = 0;
            this.A00.A0B = Long.valueOf(j);
        } catch (ExecutionException e2) {
            e = e2;
            str = "ExecutionException while fetching community size.";
            str2 = A07;
            C18960nH.A0Q(str2, e, str);
            j = 0;
            this.A00.A0B = Long.valueOf(j);
        }
        this.A00.A0B = Long.valueOf(j);
    }
}
