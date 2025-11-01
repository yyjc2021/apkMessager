package p000X;

import android.view.Choreographer;
import com.facebook.p116ui.choreographer.DefaultChoreographerWrapper_API16;

/* renamed from: X.TvA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59674TvA implements Runnable {
    public static final String __redex_internal_original_name = "DefaultChoreographerWrapper_API16$3";
    public final /* synthetic */ DefaultChoreographerWrapper_API16 A00;
    public final /* synthetic */ AbstractC56277RzT A01;

    public RunnableC59674TvA(DefaultChoreographerWrapper_API16 defaultChoreographerWrapper_API16, AbstractC56277RzT abstractC56277RzT) {
        this.A00 = defaultChoreographerWrapper_API16;
        this.A01 = abstractC56277RzT;
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultChoreographerWrapper_API16 defaultChoreographerWrapper_API16 = this.A00;
        Choreographer choreographer = defaultChoreographerWrapper_API16.A00;
        if (choreographer == null) {
            choreographer = Choreographer.getInstance();
            defaultChoreographerWrapper_API16.A00 = choreographer;
        }
        choreographer.removeFrameCallback(this.A01.A03());
    }
}
