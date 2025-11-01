package com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC10760Rg;
import p000X.AbstractC24390xg;
import p000X.AbstractC93724aA;
import p000X.C18960nH;
import p000X.C27r;
import p000X.HO8;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler$validateUrlWithServerLookup$1$onResult$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes7.dex */
public final class C0180x551adfe2 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ HO8 $callback$inlined;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0180x551adfe2(C27r c27r, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, HO8 ho8) {
        super(c27r);
        this.this$0 = advancedSafeBrowsingUrlSyncHandler;
        this.$callback$inlined = ho8;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H(AbstractC93724aA.A00(109), "Uncaught exception during downloading black hole url from server", th);
        AdvancedSafeBrowsingUrlSyncHandler.A07(this.this$0, this.$callback$inlined, AbstractC10760Rg.A1C(AbstractC93724aA.A00(664), th));
    }
}
