package p000X;

import java.util.Map;

/* renamed from: X.89Y */
/* loaded from: classes5.dex */
public final class C89Y extends AbstractC32132EzW {
    public C142996mO A00;
    public Map A01;

    @Override // p000X.AbstractC32132EzW
    public void A07(InterfaceC36417HRx interfaceC36417HRx) {
        C24750yX.A0G(interfaceC36417HRx, 0);
        Map map = this.A01;
        if (map.get(interfaceC36417HRx) == null) {
            map.put(interfaceC36417HRx, new C187878sj(this, interfaceC36417HRx, 1));
        }
        Object obj = map.get(interfaceC36417HRx);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.architecture.viper.TransactionListener<com.google.common.collect.ImmutableList<com.facebook.locationsharing.core.models.LiveLocationSharer>>");
            throw C0RU.createAndThrow();
        }
        super.A07((InterfaceC36417HRx) obj);
    }

    @Override // p000X.EGB
    /* renamed from: A08 */
    public void A06(InterfaceC36417HRx interfaceC36417HRx) {
        C24750yX.A0G(interfaceC36417HRx, 0);
        Map map = this.A01;
        if (map.get(interfaceC36417HRx) == null) {
            map.put(interfaceC36417HRx, new C187878sj(this, interfaceC36417HRx, 1));
        }
        Object obj = map.get(interfaceC36417HRx);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.architecture.viper.TransactionListener<com.google.common.collect.ImmutableList<com.facebook.locationsharing.core.models.LiveLocationSharer>>");
            throw C0RU.createAndThrow();
        }
        super.A06((HRT) obj);
        this.A01.remove(interfaceC36417HRx);
    }
}
