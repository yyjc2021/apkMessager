package com.facebook.msys.mca;

import android.os.ConditionVariable;
import android.os.Looper;
import com.facebook.msys.util.NotificationScope;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C1RM;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes2.dex */
public class MailboxFutureImpl extends AbstractC62092re {
    public static final Thread UI_THREAD = Looper.getMainLooper().getThread();
    public final ConditionVariable mCompletionCV;
    public final InterfaceExecutorC879147r mMailboxApiHandleProvider;
    public String mNotificationName;
    public NotificationScope mNotificationScope;

    public MailboxFutureImpl(InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.mCompletionCV = new ConditionVariable();
        this.mMailboxApiHandleProvider = interfaceExecutorC879147r;
    }

    @Override // p000X.AbstractC62092re
    public void cancelNotificationCallback(boolean z) {
        cancelNotificationCallback();
        this.mCompletionCV.open();
    }

    @Override // p000X.AbstractC62092re, com.facebook.msys.mca.MailboxObservableImpl
    public synchronized void onSetResult() {
        super.onSetResult();
        this.mCompletionCV.open();
    }

    public synchronized MailboxFutureImpl setNotification(String str, NotificationScope notificationScope) {
        if (this.mNotificationName != null || this.mNotificationScope != null) {
            throw AnonymousClass001.A0P("Cannot set multiple notifications");
        }
        if (str == null) {
            C1RM.A00(str);
            throw C0RU.createAndThrow();
        }
        this.mNotificationName = str;
        this.mNotificationScope = notificationScope;
        if (this.A00) {
            cancelNotificationCallback();
        }
        return this;
    }

    private synchronized void cancelNotificationCallback() {
        NotificationScope notificationScope;
        String str = this.mNotificationName;
        if (str != null && (notificationScope = this.mNotificationScope) != null) {
            this.mMailboxApiHandleProvider.AEB(notificationScope, str);
        }
    }
}
