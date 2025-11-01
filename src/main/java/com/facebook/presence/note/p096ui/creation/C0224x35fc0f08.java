package com.facebook.presence.note.p096ui.creation;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.creation.NotesCreationFragment$onFragmentCreate$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0224x35fc0f08 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0224x35fc0f08(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("NotesCreationFragment", "Failed to fetch server-driven easter egg triggers", th);
    }
}
