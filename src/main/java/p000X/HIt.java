package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HIt extends C0L1 implements C08U {

    /* renamed from: $t */
    public final int f2083$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public HIt(Object obj, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        this.f2083$t = i;
        if (i != 0) {
            str = "logUnblockOnMessengerFailed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
            i2 = 0;
            i3 = 8;
            str2 = "logUnblockOnMessengerFailed";
        } else {
            str = "logBlockOnMessengerFailed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
            i2 = 0;
            i3 = 8;
            str2 = "logBlockOnMessengerFailed";
        }
        super(i3, obj, C34447GSv.class, str2, str, i2);
    }

    @Override // p000X.C08U
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        if (this.f2083$t != 0) {
            String str = (String) obj2;
            FNA fna = (FNA) obj5;
            EnumC32520FNw enumC32520FNw = (EnumC32520FNw) obj6;
            AbstractC22361AkM.A0y(1, str, fna, enumC32520FNw);
            C34447GSv c34447GSv = (C34447GSv) this.receiver;
            c34447GSv.A0G(enumC32520FNw, (ThreadKey) obj, fna, (EnumC32502FMu) obj7, (Long) obj8, str, (String) obj3, (String) obj4);
        } else {
            String str2 = (String) obj2;
            FNA fna2 = (FNA) obj5;
            EnumC32520FNw enumC32520FNw2 = (EnumC32520FNw) obj6;
            AbstractC22361AkM.A0y(1, str2, fna2, enumC32520FNw2);
            C34447GSv c34447GSv2 = (C34447GSv) this.receiver;
            c34447GSv2.A0F(enumC32520FNw2, (ThreadKey) obj, fna2, (EnumC32502FMu) obj7, (Long) obj8, str2, (String) obj3, (String) obj4);
        }
        return C0Es.A00;
    }
}
