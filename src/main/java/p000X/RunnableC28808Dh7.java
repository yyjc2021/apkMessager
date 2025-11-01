package p000X;

import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dh7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28808Dh7 implements Runnable {
    public static final String __redex_internal_original_name = "MemoryPresendViewerFragment$loadE2eeMemory$1$onFetchSuccess$1";
    public final /* synthetic */ MemoryViewModel A00;
    public final /* synthetic */ MemoryPresendViewerFragment A01;
    public final /* synthetic */ Function0 A02;

    public RunnableC28808Dh7(MemoryViewModel memoryViewModel, MemoryPresendViewerFragment memoryPresendViewerFragment, Function0 function0) {
        this.A01 = memoryPresendViewerFragment;
        this.A00 = memoryViewModel;
        this.A02 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A06 = this.A00;
        this.A02.invoke();
    }
}
