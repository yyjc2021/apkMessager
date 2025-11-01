package com.facebook.presence.note.p096ui.creation.inspiration;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C17700kr;
import p000X.C27r;
import p000X.C2JG;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.creation.inspiration.NoteCreationInspirationComponent$fetchCreationInspirationItems$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0226xfd00a338 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C2JG $creationInspirationList$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0226xfd00a338(C27r c27r, C2JG c2jg) {
        super(c27r);
        this.$creationInspirationList$inlined = c2jg;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.$creationInspirationList$inlined.A03(C17700kr.A00);
    }
}
