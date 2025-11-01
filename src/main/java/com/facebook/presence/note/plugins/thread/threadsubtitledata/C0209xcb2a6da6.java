package com.facebook.presence.note.plugins.thread.threadsubtitledata;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass214;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.plugins.thread.threadsubtitledata.NotesThreadSubtitleData$updateNotes$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes5.dex */
public final class C0209xcb2a6da6 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ NotesThreadSubtitleData this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0209xcb2a6da6(C27r c27r, NotesThreadSubtitleData notesThreadSubtitleData) {
        super(c27r);
        this.this$0 = notesThreadSubtitleData;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        ((AnonymousClass214) AbstractC29061Hl.A06(this.this$0.A01, 66117)).A01("NotesThreadSubtitleData", "failed to load notes", th);
    }
}
