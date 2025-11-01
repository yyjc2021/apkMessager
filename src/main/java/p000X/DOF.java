package p000X;

import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DOF implements E9Y {
    public final /* synthetic */ MemoryPresendViewerFragment A00;
    public final /* synthetic */ Function0 A01;

    public DOF(MemoryPresendViewerFragment memoryPresendViewerFragment, Function0 function0) {
        this.A00 = memoryPresendViewerFragment;
        this.A01 = function0;
    }

    @Override // p000X.E9Y
    public void C5E() {
        MemoryPresendViewerFragment memoryPresendViewerFragment = this.A00;
        C273418w.A0E(memoryPresendViewerFragment.A0K).execute(new RunnableC28609Ddk(memoryPresendViewerFragment));
    }

    @Override // p000X.E9Y
    public void C5P(MemoryViewModel memoryViewModel) {
        MemoryPresendViewerFragment memoryPresendViewerFragment = this.A00;
        C273418w.A0E(memoryPresendViewerFragment.A0K).execute(new RunnableC28808Dh7(memoryViewModel, memoryPresendViewerFragment, this.A01));
    }
}
