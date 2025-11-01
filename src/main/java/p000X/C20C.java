package p000X;

import android.os.Looper;
import android.view.Choreographer;
import com.facebook.litho.ComponentTree;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.20C, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20C {
    public final /* synthetic */ ComponentTree A05;
    public final AtomicReference A04 = new AtomicReference();
    public final AtomicInteger A02 = new AtomicInteger(0);
    public final AtomicReference A03 = new AtomicReference("");
    public final Choreographer.FrameCallback A00 = new Choreographer.FrameCallback() { // from class: X.20D
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            C20C c20c = this.A00;
            String strA0k = (String) c20c.A03.getAndSet("");
            if (c20c.A02.getAndSet(0) > 0) {
                ComponentTree componentTree = c20c.A05;
                if (strA0k == null) {
                    strA0k = AbstractC10760Rg.A0k("<cls>", AnonymousClass001.A0Y(componentTree.A0V.A02), "</cls>");
                }
                componentTree.A0S(true, strA0k);
            }
        }
    };
    public final Runnable A01 = new Runnable() { // from class: X.20E
        public static final String __redex_internal_original_name = "ComponentTree$PostStateUpdateToChoreographerCallback$$ExternalSyntheticLambda0";

        @Override // java.lang.Runnable
        public final void run() {
            C20C c20c = this.A00;
            AtomicReference atomicReference = c20c.A04;
            atomicReference.set(Choreographer.getInstance());
            if (c20c.A02.get() > 0) {
                ((Choreographer) atomicReference.get()).postFrameCallback(c20c.A00);
            }
        }
    };

    public C20C(ComponentTree componentTree) {
        this.A05 = componentTree;
        AtomicReference atomicReference = this.A04;
        if (atomicReference.get() == null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                atomicReference.set(Choreographer.getInstance());
            } else {
                this.A05.A0B.Chq(this.A01, "Create Main Choreographer");
            }
        }
    }
}
