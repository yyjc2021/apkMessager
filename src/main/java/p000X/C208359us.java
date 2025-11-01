package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.9us */
/* loaded from: classes5.dex */
public final class C208359us {
    public void A00(FbUserSession fbUserSession, boolean z) {
        EffectItem effectItem;
        C24750yX.A0G(fbUserSession, 0);
        C2WE c2we = (C2WE) C1C7.A02(null, fbUserSession, 66241);
        C8I7 c8i7 = (C8I7) C1C7.A02(null, fbUserSession, 66475);
        A5W a5w = (A5W) C1C7.A02(null, fbUserSession, 66939);
        c2we.A00 = null;
        if (z) {
            c2we.A03 = false;
            c2we.A02 = null;
            C208729vu c208729vu = c2we.A01;
            if (c208729vu != null) {
                c208729vu.A00();
            }
            C2WE.A00(c2we);
            return;
        }
        c2we.A03 = true;
        if (c8i7.A0F() && (effectItem = c8i7.A02) != null && effectItem.A07()) {
            AbstractC165627oS.A0f(a5w.A04).A08();
            C8I7 c8i7A0f = AbstractC165627oS.A0f(a5w.A04);
            Integer numA00 = C8I7.A00(c8i7A0f);
            c8i7A0f.A04 = numA00;
            EffectItem effectItem2 = numA00 != C0RG.A01 ? ((C2WE) C273418w.A0D(AbstractC165627oS.A0f(a5w.A04).A0F)).A00 : (EffectItem) AbstractC12100Xa.A0V(AbstractC165627oS.A0O(a5w.A05).A07(C8I3.AVATAR_SDK_PRESETS));
            if (effectItem2 != null) {
                c8i7.A09(effectItem2, false, true);
            }
        }
    }
}
