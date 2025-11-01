package com.facebook.messaging.mentions.xma;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC22810u3;
import p000X.AbstractC24390xg;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C23092Awy;
import p000X.C26927Clq;
import p000X.C273418w;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.mentions.xma.MentionXMAReshareViewModel$fetchStoryDetails$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0151xc2c2896a extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Function1 $onFetch$inlined;
    public final /* synthetic */ C23092Awy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0151xc2c2896a(C27r c27r, C23092Awy c23092Awy, Function1 function1) {
        super(c27r);
        this.this$0 = c23092Awy;
        this.$onFetch$inlined = function1;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) throws IOException {
        C26927Clq c26927Clq = (C26927Clq) C273418w.A0D(this.this$0.A00);
        String strA00 = AbstractC22810u3.A00(th);
        C273418w.A0C(c26927Clq.A00).markerPoint(481239365, "launch_failure");
        C273418w.A0C(c26927Clq.A00).markerAnnotate(481239365, "error", strA00);
        C273418w.A0C(c26927Clq.A00).markerEnd(481239365, (short) 3);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failed to launch: ");
        C18960nH.A0E("MentionXMAReshareViewModel", AnonymousClass001.A0b(th.getCause(), sbA0k));
        this.$onFetch$inlined.invoke(null);
    }
}
