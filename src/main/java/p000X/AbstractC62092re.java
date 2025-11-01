package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.Execution;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.2re */
/* loaded from: classes2.dex */
public abstract class AbstractC62092re extends MailboxObservableImpl implements C4AO {
    public boolean A00;
    public final C63132tN A01;

    public AbstractC62092re(Executor executor) {
        super(new C1Ux(executor, true));
        this.A01 = new C63132tN(executor, true);
    }

    @NeverInline
    public static int A00(MailboxCallback mailboxCallback, C1070751e c1070751e, String str) {
        int iA00 = AbstractC1070851f.A00(str, "direct_db_procedures");
        c1070751e.A00 = iA00;
        c1070751e.D4A(mailboxCallback);
        return iA00;
    }

    public static int A01(MailboxCallback mailboxCallback, C1070751e c1070751e, String str) {
        int iA00 = AbstractC1070851f.A00(str, "direct_db_procedures");
        c1070751e.A00 = iA00;
        if (mailboxCallback != null) {
            c1070751e.D4A(mailboxCallback);
        }
        return iA00;
    }

    @NeverInline
    public static int A02(C1070751e c1070751e, String str) {
        int iA00 = AbstractC1070851f.A00(str, "direct_db_procedures");
        c1070751e.A00 = iA00;
        return iA00;
    }

    @NeverInline
    public static int A03(C1070751e c1070751e, String str) {
        int iA00 = AbstractC1070851f.A00(str, "mca");
        c1070751e.A00 = iA00;
        return iA00;
    }

    public static MailboxFutureImpl A04(InterfaceExecutorC879147r interfaceExecutorC879147r) {
        return new MailboxFutureImpl(interfaceExecutorC879147r);
    }

    public static MailboxFutureImpl A05(InterfaceExecutorC879147r interfaceExecutorC879147r, MailboxCallback mailboxCallback) {
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147r);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        return mailboxFutureImpl;
    }

    @NeverInline
    public static MailboxFutureImpl A06(InterfaceExecutorC879147r interfaceExecutorC879147r, MailboxCallback mailboxCallback) {
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147r);
        mailboxFutureImpl.D4A(mailboxCallback);
        return mailboxFutureImpl;
    }

    public static C1070751e A07(InterfaceExecutorC879147r interfaceExecutorC879147r) {
        return new C1070751e(interfaceExecutorC879147r);
    }

    public final synchronized void A08() {
        cancel(false);
    }

    @Override // p000X.C4AO
    public final synchronized C4AO A5X(MailboxCallback mailboxCallback, Executor executor) {
        this.A01.A02(mailboxCallback, new C41961sc(this), null, executor, isCancelled());
        return this;
    }

    @Override // p000X.C4AO
    @Deprecated
    public synchronized C4AO Cwv(Executor executor) {
        C1Ux c1Ux = (C1Ux) this.resultCallbacks;
        boolean z = this.A00;
        synchronized (c1Ux) {
            if (c1Ux.A03) {
                throw AnonymousClass001.A0P("Cannot set multiple executors");
            }
            if (c1Ux.A02) {
                throw AnonymousClass001.A0P("Executor can only be set before setting a callback");
            }
            c1Ux.A03 = true;
            if (!z) {
                if (executor == null) {
                    C1RM.A00(executor);
                    throw C0RU.createAndThrow();
                }
                c1Ux.A01 = executor;
            }
        }
        return this;
    }

    @Override // p000X.C4AO
    @Deprecated
    public synchronized C4AO D4A(MailboxCallback mailboxCallback) {
        C1Ux c1Ux = (C1Ux) this.resultCallbacks;
        boolean z = this.A00;
        C22Q c22q = new C22Q(this);
        boolean z2 = this.mSetResult;
        Object obj = this.mResult;
        synchronized (c1Ux) {
            if (c1Ux.A02) {
                throw AnonymousClass001.A0P("Cannot set multiple callbacks");
            }
            c1Ux.A02 = true;
            if (!z) {
                if (mailboxCallback == null) {
                    C1RM.A00(mailboxCallback);
                    throw C0RU.createAndThrow();
                }
                c1Ux.A00 = mailboxCallback;
                if (!c22q.A00.isDisabled()) {
                    c1Ux.A02(c1Ux.A00, c22q, obj, c1Ux.A01, z2);
                }
            }
        }
        return this;
    }

    @Override // com.facebook.msys.mca.MailboxObservableImpl
    public synchronized void beforeSetResult() {
        if (this.mSetResult) {
            throw AnonymousClass001.A0P("Cannot set multiple results");
        }
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean cancel(boolean z) {
        boolean z2;
        boolean zIsDone = isDone();
        z2 = !zIsDone;
        if (!this.A00) {
            this.A00 = true;
            ((C1Ux) this.resultCallbacks).A01();
            cancelNotificationCallback(z);
            if (!zIsDone) {
                this.A01.A03(new C41961sc(this), null);
            }
        }
        return z2;
    }

    public abstract void cancelNotificationCallback(boolean z);

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws TimeoutException {
        Object obj;
        synchronized (this) {
            if (this.mSetResult) {
                return this.mResult;
            }
            if (this.A00) {
                throw new CancellationException();
            }
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this;
            if (MailboxFutureImpl.UI_THREAD.equals(Thread.currentThread())) {
                C18960nH.A0G("MailboxFutureImpl", "Do not block on Mailbox API calls from the UI thread because it will result in hangs in the UI.");
            }
            if (Execution.getExecutionContext() != 0) {
                throw AnonymousClass001.A0P("The task cannot run on any MSYS thread");
            }
            mailboxFutureImpl.mCompletionCV.block(TimeUnit.MILLISECONDS.convert(j, timeUnit));
            synchronized (this) {
                if (!this.mSetResult) {
                    if (this.A00) {
                        throw new CancellationException();
                    }
                    throw new TimeoutException();
                }
                obj = this.mResult;
            }
            return obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x000a  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean isCancelled() {
        boolean z;
        if (this.A00) {
            z = this.mSetResult ? false : true;
        }
        return z;
    }

    @Override // com.facebook.msys.mca.MailboxObservableImpl
    public final synchronized boolean isDisabled() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x000c  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean isDone() {
        boolean z;
        if (!this.mSetResult) {
            z = isCancelled();
        }
        return z;
    }

    @Override // com.facebook.msys.mca.MailboxObservableImpl
    public void onSetResult() {
        this.A01.A01();
    }

    @Override // p000X.C4AO
    public final void cancel() {
        cancel(true);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            return get(0L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            throw new IllegalStateException(e);
        }
    }
}
