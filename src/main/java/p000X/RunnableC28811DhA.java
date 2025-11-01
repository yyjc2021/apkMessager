package p000X;

import com.facebook.messaging.memories.model.MemoryViewModel;

/* renamed from: X.DhA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28811DhA implements Runnable {
    public static final String __redex_internal_original_name = "MemoryViewerListenerImpl$onHideMenuClick$1$memoryViewerHideBottomSheetListener$1$onMemoryHide$1";
    public final /* synthetic */ MemoryViewModel A00;
    public final /* synthetic */ C27337Csw A01;
    public final /* synthetic */ D9D A02;

    public RunnableC28811DhA(MemoryViewModel memoryViewModel, C27337Csw c27337Csw, D9D d9d) {
        this.A01 = c27337Csw;
        this.A02 = d9d;
        this.A00 = memoryViewModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.invoke();
        C120065lK.A02(AbstractC22358AkJ.A0i(this.A02.A04), this.A00, null, 81L, false);
    }
}
