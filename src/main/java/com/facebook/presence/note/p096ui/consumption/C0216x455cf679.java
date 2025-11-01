package com.facebook.presence.note.p096ui.consumption;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.B55;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.consumption.NoteViewerConsumptionFragment$setLifecycleSafeNoteInteraction$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0216x455cf679 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0216x455cf679(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H(B55.__redex_internal_original_name, "Failed set note interaction", th);
    }
}
