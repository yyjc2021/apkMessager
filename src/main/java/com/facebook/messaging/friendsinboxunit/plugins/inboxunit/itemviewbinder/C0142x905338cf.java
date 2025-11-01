package com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder.FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$run$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0142x905338cf extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0142x905338cf(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H(C18M.A00(284), "Failed to fetch notes for chained viewer", th);
    }
}
