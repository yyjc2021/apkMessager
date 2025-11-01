package com.facebook.presence.note.tray;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AnonymousClass214;
import p000X.C122775qE;
import p000X.C273418w;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.tray.NotesTrayReactionManager$fetchReactions$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes4.dex */
public final class C0214x35d821c0 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C122775qE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0214x35d821c0(C27r c27r, C122775qE c122775qE) {
        super(c27r);
        this.this$0 = c122775qE;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        ((AnonymousClass214) C273418w.A0D(this.this$0.A02)).A01("NotesTrayReactionManager", "Coroutine exception in notes tray reaction fetch", th);
    }
}
