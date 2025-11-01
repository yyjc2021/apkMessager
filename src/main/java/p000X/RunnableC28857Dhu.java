package p000X;

import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dhu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28857Dhu implements Runnable {
    public static final String __redex_internal_original_name = "MemoryPresendViewerFragment$loadMemoryMessageFromServer$1$onFetchSuccess$1$1";
    public final /* synthetic */ MemoryPresendViewerFragment A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ Function0 A02;
    public final /* synthetic */ C03G A03;

    public RunnableC28857Dhu(MemoryPresendViewerFragment memoryPresendViewerFragment, List list, Function0 function0, C03G c03g) {
        this.A00 = memoryPresendViewerFragment;
        this.A03 = c03g;
        this.A01 = list;
        this.A02 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MemoryPresendViewerFragment.A0A((EnumC198219Yb) this.A03.element, this.A00, this.A01);
        this.A02.invoke();
    }
}
