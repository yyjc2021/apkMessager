package com.facebook.presence.note.settings.audiencepicker;

import com.google.common.collect.ImmutableList;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C23353B4z;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.settings.audiencepicker.NotesAudiencePickerFragment$openContactPickerFragment$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0212x42f1cdf4 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C23353B4z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0212x42f1cdf4(C27r c27r, C23353B4z c23353B4z) {
        super(c27r);
        this.this$0 = c23353B4z;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H(C23353B4z.__redex_internal_original_name, "Failed custom audience operation", th);
        C23353B4z.A02(this.this$0, ImmutableList.builder().build());
    }
}
