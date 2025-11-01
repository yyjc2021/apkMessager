package com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation$maybeShowBackgroundAccountNotificationNux$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes4.dex */
public final class C0167x8eeeb19a extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0167x8eeeb19a(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("InboxLifecycleNotificationsPermissionImplementation", "uncaught exception when fetching nux state", th);
    }
}
