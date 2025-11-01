package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.8uT */
/* loaded from: classes5.dex */
public final class C188428uT extends C0RQ implements Function1 {
    public final /* synthetic */ EnumC105054wK $eventTriggerType;
    public final /* synthetic */ EnumC189138ve $state;
    public final /* synthetic */ String $videoId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C188428uT(EnumC105054wK enumC105054wK, EnumC189138ve enumC189138ve, String str) {
        super(1);
        this.$videoId = str;
        this.$state = enumC189138ve;
        this.$eventTriggerType = enumC105054wK;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC22262Aii interfaceC22262AiiA0b = AbstractC165617oR.A0b(obj);
        String str = this.$videoId;
        interfaceC22262AiiA0b.CL3(this.$eventTriggerType, this.$state, str);
        return C0Es.A00;
    }
}
