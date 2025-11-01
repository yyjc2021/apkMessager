package com.facebook.presence.note.p096ui.creation;

import androidx.fragment.app.FragmentActivity;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AbstractC33471FqA;
import p000X.AbstractC33472FqB;
import p000X.C27r;
import p000X.C31727ErS;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.creation.NotesCreationFragment$createPrompt$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0222x426847d3 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ FragmentActivity $activity$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0222x426847d3(C27r c27r, FragmentActivity fragmentActivity) {
        super(c27r);
        this.$activity$inlined = fragmentActivity;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        FragmentActivity fragmentActivity = this.$activity$inlined;
        C31727ErS c31727ErSA00 = AbstractC33471FqA.A00(th);
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        AbstractC33472FqB.A00(fragmentActivity, c31727ErSA00);
    }
}
