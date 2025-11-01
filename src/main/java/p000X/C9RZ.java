package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9RZ */
/* loaded from: classes5.dex */
public final class C9RZ extends C8r3 {
    public AbstractC1919993c A00;
    public C1Ae A01;
    public C273418w A02;
    public InterfaceC22214Ahr A03;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C9RZ c9rz) {
        C207299se c207299se;
        EffectAttribution effectAttribution;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c9rz.A02);
        InterfaceC76673fl interfaceC76673fl = c9rz.A01.A00.A00;
        EffectItem effectItem = ((C91K) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA04, 66492)).A00;
        if (effectItem != null) {
            InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA04, 68165);
            C8HU c8hu = (C8HU) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA04, 66018);
            if (C8r3.A0T(c9rz)) {
                ADT adt = (ADT) C8r3.A0O(c9rz);
                c207299se = new C207299se();
                C2N6.A06(adt);
                c207299se.A00 = adt.A00;
                c207299se.A01 = adt.A01;
                c207299se.A02 = adt.A02;
            } else {
                c207299se = new C207299se();
            }
            c207299se.A01 = effectItem;
            String str = ((BaseItem) effectItem).A09;
            if (str != null) {
                Map map = c8hu.A0Q;
                effectAttribution = map.containsKey(str) ? (EffectAttribution) map.get(str) : null;
            }
            c207299se.A00 = effectAttribution;
            c207299se.A02 = AnonymousClass001.A1P(((C8GR) interfaceC22289Aj9).A02, 2);
            ADT adt2 = new ADT();
            adt2.A00 = effectAttribution;
            EffectItem effectItem2 = c207299se.A01;
            C2N6.A07(effectItem2, "effectItem");
            adt2.A01 = effectItem2;
            adt2.A02 = c207299se.A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9rz.A0a(adt2);
        }
    }
}
