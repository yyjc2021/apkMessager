package p000X;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.72f */
/* loaded from: classes4.dex */
public final class C1513372f extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $includeCornersOutlineDecorator = true;
    public final /* synthetic */ boolean $isAvatarPowerUpEnabled;
    public final /* synthetic */ C140626hx $this_textMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1513372f(C140626hx c140626hx, boolean z) {
        super(1);
        this.$this_textMessageFeature = c140626hx;
        this.$isAvatarPowerUpEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C1508770g c1508770g = (C1508770g) obj;
        C24750yX.A0G(c1508770g, 0);
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0e;
        InterfaceC165467o1 interfaceC165467o1BN3 = ((InterfaceC22255Aib) this.$this_textMessageFeature.A08()).BN3();
        EnumC149266xR enumC149266xR = EnumC149266xR.A0n;
        boolean z = this.$isAvatarPowerUpEnabled;
        C149336xY c149336xYA01 = C186848qi.A01(enumC149266xR, new C168117th(z), new C8qO(2, this.$this_textMessageFeature, z));
        InterfaceC22349AkA interfaceC22349AkA = this.$this_textMessageFeature.A00;
        c1508770g.A01(anonymousClass709, AbstractC12100Xa.A0e(((InterfaceC22255Aib) this.$this_textMessageFeature.A08()).Aj7(), AbstractC061004r.A0C(new InterfaceC165467o1[]{interfaceC165467o1BN3, c149336xYA01, new C168137tj(interfaceC22349AkA.AqS(), interfaceC22349AkA.Af7(), AbstractC144746pK.A01, 255), this.$includeCornersOutlineDecorator ? ((InterfaceC22255Aib) this.$this_textMessageFeature.A08()).Agl() : null, ((InterfaceC22255Aib) this.$this_textMessageFeature.A08()).BO1()})));
        AnonymousClass709 anonymousClass7092 = AnonymousClass709.A0A;
        List listSingletonList = Collections.singletonList(((InterfaceC22255Aib) this.$this_textMessageFeature.A08()).BO1());
        C24750yX.A0C(listSingletonList);
        c1508770g.A01(anonymousClass7092, AbstractC12100Xa.A0e(((InterfaceC22255Aib) this.$this_textMessageFeature.A08()).AjF(), listSingletonList));
        return C0Es.A00;
    }
}
