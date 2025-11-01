package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.EJa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC30343EJa implements Runnable {
    public static final String __redex_internal_original_name = "MsysMontageViewerLoader$loadMontageCardsByUserId$1$1";
    public final /* synthetic */ InterfaceC88814Cc A00;
    public final /* synthetic */ C56562g1 A01;
    public final /* synthetic */ ListenableFuture A02;

    public RunnableC30343EJa(InterfaceC88814Cc interfaceC88814Cc, C56562g1 c56562g1, ListenableFuture listenableFuture) {
        this.A00 = interfaceC88814Cc;
        this.A02 = listenableFuture;
        this.A01 = c56562g1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList.Builder builder;
        try {
            this.A00.CBv(ECF.A1D(this.A02));
        } catch (InterruptedException e) {
            e = e;
            builder = ImmutableList.builder();
            int i = 0;
            while (true) {
                C56562g1 c56562g1 = this.A01;
                if (i >= C18N.A04(c56562g1)) {
                    break;
                }
                builder.add((Object) ECG.A0o(c56562g1.mResultSet, i, 5));
                i++;
            }
            C18960nH.A0M("MsysMontageViewerLoader", "Unable to read story viewers for stories: %s", e, builder.build().toString());
        } catch (ExecutionException e2) {
            e = e2;
            builder = ImmutableList.builder();
            int i2 = 0;
            while (true) {
                C56562g1 c56562g12 = this.A01;
                if (i2 >= C18N.A04(c56562g12)) {
                    break;
                }
                builder.add((Object) ECG.A0o(c56562g12.mResultSet, i2, 5));
                i2++;
            }
            C18960nH.A0M("MsysMontageViewerLoader", "Unable to read story viewers for stories: %s", e, builder.build().toString());
        }
    }
}
