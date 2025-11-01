package com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C92434Tx;
import p000X.HO8;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler$validateUrlWithServerLookup$1$onResult$1", m489f = "AdvancedSafeBrowsingUrlSyncHandler.kt", i = {}, m490l = {207}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler$validateUrlWithServerLookup$1$onResult$1 */
/* loaded from: classes7.dex */
public final class C0181x193fa472 extends C0NU implements Function2 {
    public final /* synthetic */ HO8 $callback;
    public final /* synthetic */ C92434Tx $deIdentifiedRequestParams;
    public final /* synthetic */ String $oprfRequest;
    public final /* synthetic */ C03G $serverPayloadRequestForTee;
    public final /* synthetic */ byte[] $teePublicKey;
    public final /* synthetic */ String $teeQuery;
    public final /* synthetic */ Number $timeIntervalSinceLastRulesetSync;
    public final /* synthetic */ String $url;
    public final /* synthetic */ Object $urlLookUpRequest;
    public int label;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0181x193fa472(C92434Tx c92434Tx, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, HO8 ho8, Number number, Object obj, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, C03G c03g, byte[] bArr) {
        super(2, interfaceC09350Kg);
        this.this$0 = advancedSafeBrowsingUrlSyncHandler;
        this.$url = str;
        this.$urlLookUpRequest = obj;
        this.$oprfRequest = str2;
        this.$teeQuery = str3;
        this.$teePublicKey = bArr;
        this.$timeIntervalSinceLastRulesetSync = number;
        this.$callback = ho8;
        this.$serverPayloadRequestForTee = c03g;
        this.$deIdentifiedRequestParams = c92434Tx;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.this$0;
        String str = this.$url;
        Object obj2 = this.$urlLookUpRequest;
        String str2 = this.$oprfRequest;
        String str3 = this.$teeQuery;
        byte[] bArr = this.$teePublicKey;
        Number number = this.$timeIntervalSinceLastRulesetSync;
        return new C0181x193fa472(this.$deIdentifiedRequestParams, advancedSafeBrowsingUrlSyncHandler, this.$callback, number, obj2, str, str2, str3, interfaceC09350Kg, this.$serverPayloadRequestForTee, bArr);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0181x193fa472) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.this$0;
            String str = this.$url;
            Object obj2 = this.$urlLookUpRequest;
            String str2 = this.$oprfRequest;
            String str3 = this.$teeQuery;
            byte[] bArr = this.$teePublicKey;
            String string = bArr != null ? bArr.toString() : null;
            Number number = this.$timeIntervalSinceLastRulesetSync;
            Integer num = number != null ? new Integer(number.intValue()) : null;
            HO8 ho8 = this.$callback;
            Integer num2 = (Integer) this.$serverPayloadRequestForTee.element;
            C92434Tx c92434Tx = this.$deIdentifiedRequestParams;
            this.label = 1;
            if (AdvancedSafeBrowsingUrlSyncHandler.A00(c92434Tx, advancedSafeBrowsingUrlSyncHandler, ho8, num, num2, obj2, str, str2, str3, string, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
