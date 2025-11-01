package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxObservable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;

/* renamed from: X.2C3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2C3 implements C4AO, ListenableFuture {
    public final C4AO A00;

    public C2C3(C4AO c4ao) {
        this.A00 = c4ao;
    }

    @Override // p000X.C4AO
    public C4AO A5X(MailboxCallback mailboxCallback, Executor executor) {
        return this.A00.A5X(mailboxCallback, executor);
    }

    @Override // p000X.C4AO
    public C4AO Cwv(Executor executor) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AO
    @Deprecated(message = "Deprecated in Java")
    public C4AO D4A(MailboxCallback mailboxCallback) {
        return this.A00.D4A(mailboxCallback);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        C24750yX.A0G(runnable, 0);
        C24750yX.A0G(executor, 1);
        C4AO c4ao = this.A00;
        synchronized (c4ao) {
            c4ao.addResultCallback(executor, new C62232rt(runnable, 21));
            c4ao.A5X(new C62232rt(runnable, 22), executor);
        }
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public /* bridge */ /* synthetic */ MailboxObservable addResultCallback(MailboxCallback mailboxCallback) {
        return this.A00.addResultCallback(mailboxCallback);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.A00.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.A00.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.A00.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.A00.isDone();
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public /* bridge */ /* synthetic */ MailboxObservable removeAllResultCallbacks() {
        return this.A00.removeAllResultCallbacks();
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public /* bridge */ /* synthetic */ MailboxObservable removeResultCallback(MailboxCallback mailboxCallback) {
        return this.A00.removeResultCallback(mailboxCallback);
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public /* bridge */ /* synthetic */ MailboxObservable addResultCallback(Executor executor, MailboxCallback mailboxCallback) {
        return this.A00.addResultCallback(executor, mailboxCallback);
    }

    @Override // p000X.C4AO
    public void cancel() {
        this.A00.cancel();
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.A00.get();
    }
}
