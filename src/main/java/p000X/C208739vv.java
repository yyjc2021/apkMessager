package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.9vv */
/* loaded from: classes5.dex */
public final class C208739vv {
    public final /* synthetic */ C8I7 A00;

    public C208739vv(C8I7 c8i7) {
        this.A00 = c8i7;
    }

    public void A00(InterfaceC22267Ain interfaceC22267Ain, InterfaceC22267Ain interfaceC22267Ain2) {
        C8I7 c8i7 = this.A00;
        EffectItem effectItem = c8i7.A02;
        if (interfaceC22267Ain != null && effectItem != null) {
            C21064A0u.A01(c8i7.A0C, (C21064A0u) C273418w.A0D(c8i7.A0O), "background_remove", "", ((BaseItem) effectItem).A09, effectItem.A0W);
        }
        if (interfaceC22267Ain2 != null && effectItem != null) {
            C21064A0u.A01(c8i7.A0C, (C21064A0u) C273418w.A0D(c8i7.A0O), "background_apply", "", ((BaseItem) effectItem).A09, effectItem.A0W);
        }
        for (AbstractC200789fr abstractC200789fr : c8i7.A0Q) {
            if (abstractC200789fr instanceof C9RG) {
                C9RG c9rg = (C9RG) abstractC200789fr;
                switch (c9rg.f691$t) {
                    case 3:
                        ((C8KY) c9rg.A00).A0d(null);
                        break;
                    case 5:
                        C9AM c9am = (C9AM) c9rg.A00;
                        C8JB c8jbA0i = AbstractC165627oS.A0i(c9am);
                        if (c8jbA0i.A0E() == C8I3.AVATAR_BACKGROUND) {
                            int iA03 = C18P.A03(c9am.A0K);
                            C9YI c9yi = C9YI.A06;
                            c9am.A0C(iA03, c9yi);
                            Integer numA0G = c8jbA0i.A0G(((A2B) AbstractC165617oR.A0n(c9am, 66396)).A08);
                            if (numA0G != null) {
                                c9am.A0C(numA0G.intValue(), c9yi);
                            }
                            c9am.A0K = numA0G;
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }
}
