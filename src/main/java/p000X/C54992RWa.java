package p000X;

import java.lang.Thread;
import java.lang.ref.WeakReference;

/* renamed from: X.RWa */
/* loaded from: classes10.dex */
public final class C54992RWa implements Thread.UncaughtExceptionHandler {
    public WeakReference A00;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C54137Qq0 c54137Qq0 = (C54137Qq0) this.A00.get();
        if (c54137Qq0 != null) {
            c54137Qq0.A04.CE5(AnonymousClass001.A0U(th));
        }
    }
}
