package p000X;

import java.lang.Thread;

/* renamed from: X.Twi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59747Twi implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ TRs A00;

    public C59747Twi(TRs tRs) {
        this.A00 = tRs;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        C56681SRk c56681SRk = this.A00.A0C;
        if (c56681SRk != null) {
            c56681SRk.A0K("Job execution failed", th);
        }
    }
}
