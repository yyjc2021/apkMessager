package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.8BF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8BF extends C0RQ implements Function1 {
    public final /* synthetic */ String $loggingTraceId;
    public final /* synthetic */ boolean $mqttAvailable;
    public final /* synthetic */ boolean $noNetwork;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8BF(String str, boolean z, boolean z2) {
        super(1);
        this.$loggingTraceId = str;
        this.$noNetwork = z;
        this.$mqttAvailable = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C24750yX.A0G(obj, 0);
        EnumC78313kS enumC78313kS = EnumC78313kS.A1T;
        String str = this.$loggingTraceId;
        AbstractC78323kT.A00(enumC78313kS, null, str, null, C05A.A0D(new C03R("LoggingTraceId", String.valueOf(str)), new C03R("NetworkAvailable", String.valueOf(!this.$noNetwork)), new C03R("ChatDAvailable", String.valueOf(C1SM.A00().A02())), new C03R("MQTTAvailable", String.valueOf(this.$mqttAvailable)), new C03R("DnsResolver", obj)));
        return C0Es.A00;
    }
}
