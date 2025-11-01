package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public final class TCU {
    public final WeakReference A00;
    public final Executor A01;
    public final /* synthetic */ C6NO A02;

    @NeverInline
    public TCU(U6L u6l, C6NO c6no, Executor executor) {
        this.A02 = c6no;
        this.A00 = AbstractC93734aB.A1C(u6l);
        this.A01 = executor;
    }
}
