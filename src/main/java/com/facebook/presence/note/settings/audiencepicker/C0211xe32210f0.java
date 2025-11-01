package com.facebook.presence.note.settings.audiencepicker;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C23353B4z;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.settings.audiencepicker.NotesAudiencePickerFragment$notesAudiencePickerListener$1$onApplyButtonClicked$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0211xe32210f0 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0211xe32210f0(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H(C23353B4z.__redex_internal_original_name, "Failed custom audience mutation", th);
    }
}
