package p000X;

import java.lang.Thread;

/* renamed from: X.RWb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54993RWb implements Thread.UncaughtExceptionHandler {
    public InterfaceC55723RnO A00;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C24750yX.A0I(thread, th);
        Q8F.A00(this.A00, new IllegalStateException(th), "videolite-video-upload", AbstractC10760Rg.A0Z("UncaughtException in ", thread.getName()));
    }
}
