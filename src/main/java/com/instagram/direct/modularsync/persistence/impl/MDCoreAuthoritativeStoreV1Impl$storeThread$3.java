package com.instagram.direct.modularsync.persistence.impl;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C46115Lqi;
import p000X.InterfaceC09350Kg;
import p000X.NOC;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl$storeThread$3", m489f = "MDCoreAuthoritativeStoreV1Impl.kt", i = {}, m490l = {637}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MDCoreAuthoritativeStoreV1Impl$storeThread$3 extends C0NU implements Function2 {
    public final /* synthetic */ String $folder;
    public final /* synthetic */ long $lastActivityTimestampMs;
    public final /* synthetic */ Long $sequenceId;
    public final /* synthetic */ String $tags;
    public final /* synthetic */ byte[] $threadBlob;
    public final /* synthetic */ String $threadId;
    public int label;
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDCoreAuthoritativeStoreV1Impl$storeThread$3(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, Long l, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr, long j) {
        super(2, interfaceC09350Kg);
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
        this.$threadId = str;
        this.$lastActivityTimestampMs = j;
        this.$folder = str2;
        this.$tags = str3;
        this.$threadBlob = bArr;
        this.$sequenceId = l;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl = this.this$0;
        String str = this.$threadId;
        long j = this.$lastActivityTimestampMs;
        return new MDCoreAuthoritativeStoreV1Impl$storeThread$3(mDCoreAuthoritativeStoreV1Impl, this.$sequenceId, str, this.$folder, this.$tags, interfaceC09350Kg, this.$threadBlob, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MDCoreAuthoritativeStoreV1Impl$storeThread$3) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            NOC noc = this.this$0.A02;
            String str = this.$threadId;
            C46115Lqi[] c46115LqiArr = {new C46115Lqi(this.$lastActivityTimestampMs, str, this.$folder, this.$threadBlob, this.$tags)};
            this.label = 1;
            if (noc.A04(this, c46115LqiArr) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        String strA08 = MDCoreAuthoritativeStoreV1Impl.A08(this.this$0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Successfully updated DB for thread ");
        sbA0k.append(this.$threadId);
        sbA0k.append(" with delta[seqId=");
        sbA0k.append(this.$sequenceId);
        C24750yX.A0I(strA08, C18P.A0p(sbA0k));
        return C0Es.A00;
    }
}
