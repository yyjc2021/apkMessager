package p000X;

import com.facebook.messaging.avatar.hotlike.plugins.impl.HotLikeAvatarExtensionImplementation;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.948 */
/* loaded from: classes5.dex */
public final class AnonymousClass948 extends LZK {

    /* renamed from: $t */
    public final int f640$t;
    public final Object A00;

    public AnonymousClass948(Object obj, int i) {
        this.f640$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C180748eo.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        C180748eo c180748eo = (C180748eo) interfaceC21871Abq;
        if (this.f640$t != 0) {
            C78353kW c78353kWA0W = AbstractC165617oR.A0W(c180748eo);
            MGE mge = c180748eo.A00;
            c78353kWA0W.A05("AvatarInRtcSharedStateImpl", "New Avatar editor event: %s", mge.name());
            if (mge == MGE.A02) {
                Iterator it = ((C8I7) this.A00).A0Q.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                return;
            } else {
                if (mge == MGE.A03) {
                    Iterator it2 = ((C8I7) this.A00).A0Q.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                    }
                    return;
                }
                return;
            }
        }
        C24750yX.A0G(c180748eo, 0);
        HotLikeAvatarExtensionImplementation hotLikeAvatarExtensionImplementation = (HotLikeAvatarExtensionImplementation) this.A00;
        if (((C113975Wi) C1C7.A05(hotLikeAvatarExtensionImplementation.A02, 67754)).A01()) {
            MGE mge2 = MGE.A02;
            MGE mge3 = MGE.A03;
            Set setA07 = AbstractC23750vr.A07(mge2, mge3);
            MGE mge4 = c180748eo.A00;
            if (setA07.contains(mge4)) {
                ((C146096ru) C273418w.A0D(hotLikeAvatarExtensionImplementation.A03)).A08.clear();
            }
            if (AbstractC23750vr.A07(mge2, mge3, MGE.A05).contains(mge4)) {
                InterfaceC187048r6 interfaceC187048r6 = hotLikeAvatarExtensionImplementation.A07.A00.A0P;
                HotLikeAvatarExtensionImplementation.A02(hotLikeAvatarExtensionImplementation, interfaceC187048r6.Ars(), interfaceC187048r6.Aaj());
            }
        }
    }
}
