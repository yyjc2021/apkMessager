package p000X;

import com.facebook.messaging.memories.viewer.MemoryPostSendViewerFragment;

/* loaded from: classes6.dex */
public final class DOH implements InterfaceC30075E7m {
    public final /* synthetic */ MemoryPostSendViewerFragment A00;

    public DOH(MemoryPostSendViewerFragment memoryPostSendViewerFragment) {
        this.A00 = memoryPostSendViewerFragment;
    }

    @Override // p000X.InterfaceC30075E7m
    public void COG(float f, float f2) {
        MemoryPostSendViewerFragment memoryPostSendViewerFragment = this.A00;
        if (memoryPostSendViewerFragment.A07) {
            return;
        }
        memoryPostSendViewerFragment.A0H.execute(new RunnableC28807Dh6(memoryPostSendViewerFragment, f, f2));
    }
}
