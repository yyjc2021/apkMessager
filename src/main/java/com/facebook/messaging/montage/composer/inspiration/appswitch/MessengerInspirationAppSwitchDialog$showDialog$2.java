package com.facebook.messaging.montage.composer.inspiration.appswitch;

import android.content.Context;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0PP;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2KN;
import p000X.C40974Ja4;
import p000X.C41843JqO;
import p000X.C6HV;
import p000X.DialogInterfaceOnClickListenerC34456GTl;
import p000X.ECJ;
import p000X.EnumC39768Iub;
import p000X.EnumC39798Iv5;
import p000X.InterfaceC09350Kg;
import p000X.JWA;

@DebugMetadata(m488c = "com.facebook.messaging.montage.composer.inspiration.appswitch.MessengerInspirationAppSwitchDialog$showDialog$2", m489f = "MessengerInspirationAppSwitchDialog.kt", i = {}, m490l = {207}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class MessengerInspirationAppSwitchDialog$showDialog$2 extends C0NU implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Integer $descriptionId;
    public final /* synthetic */ EnumC39768Iub $dialogMode;
    public final /* synthetic */ EnumC39798Iv5 $dialogType;
    public final /* synthetic */ C6HV $entrypoint;
    public final /* synthetic */ MessengerStoryCreationLoggerData $loggerData;
    public final /* synthetic */ int $negativeButtonId;
    public final /* synthetic */ int $positiveButtonId;
    public final /* synthetic */ int $titleId;
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ JWA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerInspirationAppSwitchDialog$showDialog$2(Context context, EnumC39768Iub enumC39768Iub, EnumC39798Iv5 enumC39798Iv5, JWA jwa, C6HV c6hv, MessengerStoryCreationLoggerData messengerStoryCreationLoggerData, Integer num, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        super(2, interfaceC09350Kg);
        this.this$0 = jwa;
        this.$context = context;
        this.$entrypoint = c6hv;
        this.$dialogMode = enumC39768Iub;
        this.$dialogType = enumC39798Iv5;
        this.$titleId = i;
        this.$negativeButtonId = i2;
        this.$positiveButtonId = i3;
        this.$descriptionId = num;
        this.$loggerData = messengerStoryCreationLoggerData;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        JWA jwa = this.this$0;
        Context context = this.$context;
        C6HV c6hv = this.$entrypoint;
        EnumC39768Iub enumC39768Iub = this.$dialogMode;
        EnumC39798Iv5 enumC39798Iv5 = this.$dialogType;
        int i = this.$titleId;
        int i2 = this.$negativeButtonId;
        int i3 = this.$positiveButtonId;
        return new MessengerInspirationAppSwitchDialog$showDialog$2(context, enumC39768Iub, enumC39798Iv5, jwa, c6hv, this.$loggerData, this.$descriptionId, interfaceC09350Kg, i, i2, i3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MessengerInspirationAppSwitchDialog$showDialog$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        JWA jwa = this.this$0;
        Context context = this.$context;
        C6HV c6hv = this.$entrypoint;
        EnumC39768Iub enumC39768Iub = this.$dialogMode;
        EnumC39798Iv5 enumC39798Iv5 = this.$dialogType;
        int i2 = this.$titleId;
        int i3 = this.$negativeButtonId;
        int i4 = this.$positiveButtonId;
        Integer num = this.$descriptionId;
        MessengerStoryCreationLoggerData messengerStoryCreationLoggerData = this.$loggerData;
        this.L$0 = jwa;
        this.L$1 = context;
        this.L$2 = c6hv;
        this.L$3 = enumC39768Iub;
        this.L$4 = enumC39798Iv5;
        this.L$5 = num;
        this.L$6 = messengerStoryCreationLoggerData;
        this.I$0 = i2;
        this.I$1 = i3;
        this.I$2 = i4;
        this.label = 1;
        C0PP c0ppA15 = AbstractC22357AkI.A15(this);
        C23061AwO c23061AwOA0Q = ECJ.A0Q(context, jwa.A01);
        C41843JqO c41843JqO = (C41843JqO) C273418w.A0D(jwa.A00);
        AbstractC93754aD.A1N(c6hv, enumC39768Iub, 1);
        C24750yX.A0G(enumC39798Iv5, 2);
        ((C40974Ja4) C273418w.A0D(c41843JqO.A00)).A03(C2KN.A0T, C41843JqO.A00(enumC39768Iub), C41843JqO.A01(enumC39798Iv5), c6hv);
        c23061AwOA0Q.A0M(i2);
        c23061AwOA0Q.A0B(new DialogInterfaceOnClickListenerC34456GTl(1, enumC39798Iv5, jwa, messengerStoryCreationLoggerData, c6hv, enumC39768Iub, c0ppA15), i3);
        c23061AwOA0Q.A0D(new DialogInterfaceOnClickListenerC34456GTl(2, enumC39798Iv5, jwa, messengerStoryCreationLoggerData, c6hv, enumC39768Iub, c0ppA15), i4);
        if (num != null) {
            c23061AwOA0Q.A05(num.intValue());
        }
        c23061AwOA0Q.A0L();
        c23061AwOA0Q.A03();
        Object objA00 = c0ppA15.A00();
        return objA00 == c0ay ? c0ay : objA00;
    }
}
