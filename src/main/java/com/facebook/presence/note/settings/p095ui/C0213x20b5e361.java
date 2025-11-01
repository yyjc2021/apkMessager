package com.facebook.presence.note.settings.p095ui;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.B52;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.settings.ui.NotesSettingsFragment$fetchSelectedAudienceCount$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0213x20b5e361 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ B52 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0213x20b5e361(C27r c27r, B52 b52) {
        super(c27r);
        this.this$0 = b52;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("NotesPreferenceFragment", "Failed custom audience operation", th);
        B52.A02(this.this$0, 0);
    }
}
