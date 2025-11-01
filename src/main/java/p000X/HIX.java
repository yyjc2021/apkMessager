package p000X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler", m489f = "AdvancedSafeBrowsingUrlSyncHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, m490l = {308}, m491m = "downloadRelevantBlackholeUrlsFromServer", n = {"this", "url", "urlLookupRequest", "oprfRequest", "payload", "teeKey", "timeIntervalSinceRulesetSync", "callback", "serverPayloadRequest", DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, "deidentifiedRequestParams", "networkRequestTimeoutThreashold", "isNetworkRequestTimeoutEnabled"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "Z$0"})
/* loaded from: classes7.dex */
public final class HIX extends C0M7 {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$11;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIX(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = advancedSafeBrowsingUrlSyncHandler;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AdvancedSafeBrowsingUrlSyncHandler.A00(null, this.this$0, null, null, null, null, null, null, null, null, this);
    }
}
