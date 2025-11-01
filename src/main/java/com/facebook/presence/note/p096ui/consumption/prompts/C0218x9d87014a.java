package com.facebook.presence.note.p096ui.consumption.prompts;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.consumption.prompts.NotePromptConsumptionFragment$loadResponses$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0218x9d87014a extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0218x9d87014a(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("PromptConsumptionFragment", "Failed to load prompt responses", th);
    }
}
