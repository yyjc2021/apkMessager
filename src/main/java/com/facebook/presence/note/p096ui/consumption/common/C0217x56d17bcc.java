package com.facebook.presence.note.p096ui.consumption.common;

import android.content.Context;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC24390xg;
import p000X.AbstractC33471FqA;
import p000X.AbstractC33472FqB;
import p000X.C0K4;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.consumption.common.NotePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0217x56d17bcc extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Context $context$inlined;
    public final /* synthetic */ C0K4 $progressDialog$delegate$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0217x56d17bcc(C27r c27r, Context context, C0K4 c0k4) {
        super(c27r);
        this.$context$inlined = context;
        this.$progressDialog$delegate$inlined = c0k4;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        AbstractC22358AkJ.A1X(this.$progressDialog$delegate$inlined);
        AbstractC33472FqB.A00(this.$context$inlined, AbstractC33471FqA.A00(th));
    }
}
