package p000X;

import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dh8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28809Dh8 implements Runnable {
    public static final String __redex_internal_original_name = "MemoryPresendViewerFragment$loadMemoryMessageFromServer$1$onFetchSuccess$2";
    public final /* synthetic */ MemoryPresendViewerFragment A00;
    public final /* synthetic */ Function0 A01;
    public final /* synthetic */ C03G A02;

    public RunnableC28809Dh8(MemoryPresendViewerFragment memoryPresendViewerFragment, Function0 function0, C03G c03g) {
        this.A00 = memoryPresendViewerFragment;
        this.A02 = c03g;
        this.A01 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MemoryPresendViewerFragment.A0A((EnumC198219Yb) this.A02.element, this.A00, C17700kr.A00);
        this.A01.invoke();
    }
}
