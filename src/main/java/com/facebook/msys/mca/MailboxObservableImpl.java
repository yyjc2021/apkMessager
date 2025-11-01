package com.facebook.msys.mca;

import java.util.concurrent.Executor;
import p000X.C0RU;
import p000X.C1RM;
import p000X.C32611aK;
import p000X.C63132tN;

/* loaded from: classes3.dex */
public abstract class MailboxObservableImpl implements MailboxObservable {
    public Object mResult;
    public boolean mSetResult;
    public final C63132tN resultCallbacks;

    public MailboxObservableImpl(C63132tN c63132tN) {
        this.resultCallbacks = c63132tN;
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public synchronized MailboxObservable addResultCallback(MailboxCallback mailboxCallback) {
        if (!isDisabled() && mailboxCallback != null) {
            C63132tN c63132tN = this.resultCallbacks;
            boolean z = this.mSetResult;
            c63132tN.A02(mailboxCallback, new C32611aK(this), this.mResult, null, z);
        }
        return this;
    }

    public void beforeSetResult() {
    }

    public abstract boolean isDisabled();

    public void onResultCallbackEnd() {
    }

    public void onSetResult() {
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public final synchronized MailboxObservable removeAllResultCallbacks() {
        this.resultCallbacks.A01();
        return this;
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public final synchronized MailboxObservable removeResultCallback(MailboxCallback mailboxCallback) {
        C63132tN c63132tN = this.resultCallbacks;
        synchronized (c63132tN) {
            c63132tN.A00.remove(mailboxCallback);
        }
        return this;
    }

    public synchronized MailboxObservable setResult(Object obj) {
        beforeSetResult();
        this.mResult = obj;
        this.mSetResult = true;
        onSetResult();
        this.resultCallbacks.A03(new C32611aK(this), this.mResult);
        onResultCallbackEnd();
        return this;
    }

    @Override // com.facebook.msys.mca.MailboxObservable
    public synchronized MailboxObservable addResultCallback(Executor executor, MailboxCallback mailboxCallback) {
        if (!isDisabled()) {
            C63132tN c63132tN = this.resultCallbacks;
            if (mailboxCallback != null) {
                if (executor != null) {
                    boolean z = this.mSetResult;
                    c63132tN.A02(mailboxCallback, new C32611aK(this), this.mResult, executor, z);
                } else {
                    C1RM.A00(executor);
                }
            } else {
                C1RM.A00(mailboxCallback);
            }
            throw C0RU.createAndThrow();
        }
        return this;
    }
}
