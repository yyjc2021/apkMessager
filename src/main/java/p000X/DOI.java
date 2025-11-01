package p000X;

import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;

/* loaded from: classes6.dex */
public final class DOI implements InterfaceC30075E7m {
    public final /* synthetic */ MemoryPresendViewerFragment A00;

    public DOI(MemoryPresendViewerFragment memoryPresendViewerFragment) {
        this.A00 = memoryPresendViewerFragment;
    }

    @Override // p000X.InterfaceC30075E7m
    public void COG(float f, float f2) {
        MemoryPresendViewerFragment memoryPresendViewerFragment = this.A00;
        if (memoryPresendViewerFragment.A09) {
            return;
        }
        memoryPresendViewerFragment.A0L.execute(new RunnableC28810Dh9(memoryPresendViewerFragment, f, f2));
    }
}
