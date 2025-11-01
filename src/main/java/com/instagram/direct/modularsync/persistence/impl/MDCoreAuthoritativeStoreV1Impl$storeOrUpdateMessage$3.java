package com.instagram.direct.modularsync.persistence.impl;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C46095Lq4;
import p000X.C50239OHz;
import p000X.C79B;
import p000X.InterfaceC09350Kg;
import p000X.NOC;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl$storeOrUpdateMessage$3", m489f = "MDCoreAuthoritativeStoreV1Impl.kt", i = {}, m490l = {964, 966}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MDCoreAuthoritativeStoreV1Impl$storeOrUpdateMessage$3 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $insertIfMissing;
    public final /* synthetic */ byte[] $messageBlob;
    public final /* synthetic */ String $messageId;
    public final /* synthetic */ long $messageTimestampMs;
    public final /* synthetic */ String $threadId;
    public int label;
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDCoreAuthoritativeStoreV1Impl$storeOrUpdateMessage$3(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr, long j, boolean z) {
        super(2, interfaceC09350Kg);
        this.$messageId = str;
        this.$threadId = str2;
        this.$messageTimestampMs = j;
        this.$messageBlob = bArr;
        this.$insertIfMissing = z;
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str = this.$messageId;
        String str2 = this.$threadId;
        long j = this.$messageTimestampMs;
        return new MDCoreAuthoritativeStoreV1Impl$storeOrUpdateMessage$3(this.this$0, str, str2, interfaceC09350Kg, this.$messageBlob, j, this.$insertIfMissing);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MDCoreAuthoritativeStoreV1Impl$storeOrUpdateMessage$3) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C79B c79b;
        int i;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            C46095Lq4 c46095Lq4 = new C46095Lq4(this.$messageId, this.$messageTimestampMs, this.$threadId, this.$messageBlob);
            boolean z = this.$insertIfMissing;
            NOC noc = this.this$0.A02;
            C46095Lq4[] c46095Lq4Arr = {c46095Lq4};
            if (z) {
                this.label = 1;
                c79b = noc.A0B;
                i = 20;
            } else {
                this.label = 2;
                c79b = noc.A0B;
                i = 23;
            }
            if (DBUtil__DBUtil_androidKt.A01(c79b, this, new C50239OHz(c46095Lq4Arr, noc, i), false, true) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
