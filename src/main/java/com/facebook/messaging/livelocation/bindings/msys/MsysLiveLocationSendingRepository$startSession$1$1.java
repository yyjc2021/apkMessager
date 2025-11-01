package com.facebook.messaging.livelocation.bindings.msys;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.msys.mca.MailboxNullable;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18960nH;
import p000X.C28038DJj;
import p000X.C2N6;
import p000X.ECE;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC36417HRx;

@DebugMetadata(m488c = "com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSendingRepository$startSession$1$1", m489f = "MsysLiveLocationSendingRepository.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MsysLiveLocationSendingRepository$startSession$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ long $currentTimeMillis;
    public final /* synthetic */ long $expirationTimeMillis;
    public final /* synthetic */ String $groupishId;
    public final /* synthetic */ MailboxNullable $it;
    public final /* synthetic */ InterfaceC36417HRx $listener;
    public int label;
    public final /* synthetic */ C28038DJj this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysLiveLocationSendingRepository$startSession$1$1(InterfaceC36417HRx interfaceC36417HRx, C28038DJj c28038DJj, MailboxNullable mailboxNullable, String str, InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        super(2, interfaceC09350Kg);
        this.$it = mailboxNullable;
        this.$listener = interfaceC36417HRx;
        this.$expirationTimeMillis = j;
        this.$groupishId = str;
        this.$currentTimeMillis = j2;
        this.this$0 = c28038DJj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MailboxNullable mailboxNullable = this.$it;
        InterfaceC36417HRx interfaceC36417HRx = this.$listener;
        long j = this.$expirationTimeMillis;
        return new MsysLiveLocationSendingRepository$startSession$1$1(interfaceC36417HRx, this.this$0, mailboxNullable, this.$groupishId, interfaceC09350Kg, j, this.$currentTimeMillis);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MsysLiveLocationSendingRepository$startSession$1$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Object obj2 = this.$it.value;
        if (obj2 != null) {
            InterfaceC36417HRx interfaceC36417HRx = this.$listener;
            long j = this.$expirationTimeMillis;
            String str = this.$groupishId;
            C2N6.A07(str, ECE.A00(167));
            String strValueOf = String.valueOf(obj2);
            C2N6.A07(strValueOf, "sessionId");
            interfaceC36417HRx.onSuccess(new LiveLocationSession(null, null, str, null, null, strValueOf, "", 0, j, this.$currentTimeMillis, true));
        } else {
            C18960nH.A0E(this.this$0.A02, "Failed to start live location session");
            this.$listener.onError(new UnsupportedOperationException("Unable to start live location session"));
        }
        return C0Es.A00;
    }
}
