package com.facebook.messaging.internalprefs.presence;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity$loadAndCombineUsersWithPresenceData$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0146x1db085af extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0146x1db085af(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0Q("MessengerInternalPresenceDebugActivity", th, "notesRepository.fetchNotes() failed");
    }
}
