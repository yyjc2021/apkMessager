package com.facebook.presence.note.notify.opener;

import android.content.Context;
import android.view.ViewGroup;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C273418w;
import p000X.C27r;
import p000X.C2SR;
import p000X.C4C8;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.notify.opener.NoteNotificationOpener$enqueue$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C0208xc4977e8f extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Context $context$inlined;
    public final /* synthetic */ Runnable $timeoutRunnable$inlined;
    public final /* synthetic */ ViewGroup $uiControllerContentView$inlined;
    public final /* synthetic */ C2SR this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0208xc4977e8f(C27r c27r, C2SR c2sr, Runnable runnable, Context context, ViewGroup viewGroup) {
        super(c27r);
        this.this$0 = c2sr;
        this.$timeoutRunnable$inlined = runnable;
        this.$context$inlined = context;
        this.$uiControllerContentView$inlined = viewGroup;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0E("NoteNotificationOpener", "Failed to fetch Note from notification");
        ((C4C8) C273418w.A0D(this.this$0.A06)).CoO(this.$timeoutRunnable$inlined);
        if (this.this$0.A0B.get()) {
            return;
        }
        C2SR.A00(this.$context$inlined, this.$uiControllerContentView$inlined, this.this$0);
    }
}
