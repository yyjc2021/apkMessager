package p000X;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.RWc */
/* loaded from: classes10.dex */
public final class C54994RWc implements Thread.UncaughtExceptionHandler {
    public AtomicReference A00;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C24750yX.A0G(th, 1);
        RC7 rc7 = (RC7) this.A00.get();
        if (rc7 != null) {
            Q8F.A00(rc7.A0O.A0O, new Exception(th), "videolite_video_upload", "UncaughtException in MediaUploader");
            RC7.A03(rc7, new Exception(th));
        }
    }
}
