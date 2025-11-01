package com.facebook.pushlite.suppression;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.C46109LqY;
import p000X.C47884Mpu;
import p000X.C48055Msp;
import p000X.C50239OHz;
import p000X.InterfaceC09350Kg;
import p000X.MPL;

@DebugMetadata(m488c = "com.facebook.pushlite.suppression.SuppressionUtils$insertThreadLastMessageTimestamp$1", m489f = "SuppressionUtils.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class SuppressionUtils$insertThreadLastMessageTimestamp$1 extends C0NU implements Function2 {
    public final /* synthetic */ long $messageTimestamp;
    public final /* synthetic */ String $threadId;
    public int label;
    public final /* synthetic */ MPL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuppressionUtils$insertThreadLastMessageTimestamp$1(MPL mpl, String str, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.this$0 = mpl;
        this.$threadId = str;
        this.$messageTimestamp = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new SuppressionUtils$insertThreadLastMessageTimestamp$1(this.this$0, this.$threadId, interfaceC09350Kg, this.$messageTimestamp);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((SuppressionUtils$insertThreadLastMessageTimestamp$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C47884Mpu c47884Mpu = this.this$0.A00;
        String str = this.$threadId;
        long j = this.$messageTimestamp;
        C24750yX.A0G(str, 0);
        C46109LqY c46109LqY = new C46109LqY(str, j);
        C48055Msp c48055MspA0H = c47884Mpu.A00.A0H();
        DBUtil__DBUtil_androidKt.A02(c48055MspA0H.A02, new C50239OHz(c46109LqY, c48055MspA0H, 4), false, true);
        return C0Es.A00;
    }
}
