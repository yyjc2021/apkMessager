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
import p000X.C24750yX;
import p000X.C46095Lq4;
import p000X.C46115Lqi;
import p000X.C59827TyJ;
import p000X.InterfaceC09350Kg;
import p000X.NOC;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl$storeThreadMessage$4", m489f = "MDCoreAuthoritativeStoreV1Impl.kt", i = {}, m490l = {802}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MDCoreAuthoritativeStoreV1Impl$storeThreadMessage$4 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $insertIfMissing;
    public final /* synthetic */ C46095Lq4 $messageEntity;
    public final /* synthetic */ String $messageId;
    public final /* synthetic */ Long $sequenceId;
    public final /* synthetic */ C46115Lqi $threadEntity;
    public final /* synthetic */ String $threadId;
    public int label;
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDCoreAuthoritativeStoreV1Impl$storeThreadMessage$4(C46095Lq4 c46095Lq4, C46115Lqi c46115Lqi, MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, Long l, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
        this.$messageId = str;
        this.$threadId = str2;
        this.$sequenceId = l;
        this.$threadEntity = c46115Lqi;
        this.$messageEntity = c46095Lq4;
        this.$insertIfMissing = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl = this.this$0;
        String str = this.$messageId;
        String str2 = this.$threadId;
        Long l = this.$sequenceId;
        return new MDCoreAuthoritativeStoreV1Impl$storeThreadMessage$4(this.$messageEntity, this.$threadEntity, mDCoreAuthoritativeStoreV1Impl, l, str, str2, interfaceC09350Kg, this.$insertIfMissing);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MDCoreAuthoritativeStoreV1Impl$storeThreadMessage$4) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            String strA08 = MDCoreAuthoritativeStoreV1Impl.A08(this.this$0);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Attempting to update DB with message ");
            sbA0k.append(this.$messageId);
            sbA0k.append(" for thread ");
            sbA0k.append(this.$threadId);
            sbA0k.append(" with delta[seqId=");
            sbA0k.append(this.$sequenceId);
            C24750yX.A0I(strA08, AnonymousClass001.A0g(sbA0k, ']'));
            NOC noc = this.this$0.A02;
            C46115Lqi c46115Lqi = this.$threadEntity;
            C46095Lq4 c46095Lq4 = this.$messageEntity;
            boolean z = this.$insertIfMissing;
            this.label = 1;
            if (DBUtil__DBUtil_androidKt.A00(noc.A0B, this, new C59827TyJ(1, noc, c46115Lqi, c46095Lq4, z)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        String strA082 = MDCoreAuthoritativeStoreV1Impl.A08(this.this$0);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Successfully updated DB with message ");
        sbA0k2.append(this.$messageId);
        sbA0k2.append(" for thread ");
        sbA0k2.append(this.$threadId);
        sbA0k2.append(" with delta[seqId=");
        sbA0k2.append(this.$sequenceId);
        C24750yX.A0I(strA082, AnonymousClass001.A0g(sbA0k2, ']'));
        return C0Es.A00;
    }
}
