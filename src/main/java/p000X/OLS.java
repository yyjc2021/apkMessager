package p000X;

import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import com.facebook.messaging.wellbeing.ondevicenudity.odml.inferencing.MessengerNudityProtectionODMLInferencing;

/* loaded from: classes9.dex */
public final class OLS extends C0M7 {

    /* renamed from: $t */
    public final int f3039$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLS(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f3039$t = i;
        this.A07 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f3039$t;
        this.A06 = obj;
        this.A01 |= Integer.MIN_VALUE;
        Object obj2 = this.A07;
        return i != 0 ? ((MessengerNudityProtectionODMLInferencing) obj2).A01(null, null, this, null) : CutoutStickerODMLService.A00(null, (CutoutStickerODMLService) obj2, null, null, this);
    }
}
