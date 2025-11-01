package com.facebook.presence.note.loader;

import com.facebook.auth.usersession.FbUserSession;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass214;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.loader.NotesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C0206x6906caf3 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ FbUserSession $fbUserSession$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0206x6906caf3(C27r c27r, FbUserSession fbUserSession) {
        super(c27r);
        this.$fbUserSession$inlined = fbUserSession;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        ((AnonymousClass214) AbstractC29061Hl.A06(this.$fbUserSession$inlined, 66117)).A01("NotesLoader", "error fetching notes on demand", th);
    }
}
