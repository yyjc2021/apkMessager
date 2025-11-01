package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.4Xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC93104Xw implements Runnable {
    public static final String __redex_internal_original_name = "Fury$FuryDefaultInstrumentationHandler$CleanUpRunnable";
    public final Runnable A00;
    public final Runnable A01;
    public final WeakReference A02;

    @NeverInline
    public RunnableC93104Xw(Runnable runnable, Runnable runnable2, Map map) {
        this.A02 = new WeakReference(map);
        this.A01 = runnable;
        this.A00 = runnable2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = (Map) this.A02.get();
        if (map != null) {
            map.remove(this.A01);
            this.A00.run();
        }
    }
}
