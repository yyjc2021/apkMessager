package com.facebook.messaging.highlightstab.components.comments.datafetch;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AbstractC26037CPg;
import p000X.AnonymousClass001;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.highlightstab.components.comments.datafetch.FriendsTabCommentsAndReactionDataProvider$fetchCommentsAndReaction$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0144x5e862e38 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ AbstractC26037CPg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0144x5e862e38(C27r c27r, AbstractC26037CPg abstractC26037CPg) {
        super(c27r);
        this.this$0 = abstractC26037CPg;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        throw AnonymousClass001.A0R("_fetchInProgress");
    }
}
