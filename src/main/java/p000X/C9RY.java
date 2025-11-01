package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import redex.C$StoreFenceHelper;

/* renamed from: X.9RY */
/* loaded from: classes5.dex */
public final class C9RY extends C8r3 {
    public AbstractC1919993c A00;
    public C1Ae A01;
    public C273418w A02;
    public C9RA A03;

    public static final void A00(FbUserSession fbUserSession, C9RY c9ry) {
        C205339oh c205339oh;
        EffectItem effectItem = ((C199789cO) AbstractC165617oR.A0m(c9ry.A01, fbUserSession, 69534)).A01;
        if (effectItem != null) {
            if (C8r3.A0T(c9ry)) {
                ADR adr = (ADR) C8r3.A0O(c9ry);
                c205339oh = new C205339oh();
                C2N6.A06(adr);
                c205339oh.A00 = adr.A00;
            } else {
                c205339oh = new C205339oh();
            }
            c205339oh.A00 = effectItem;
            C24750yX.A0G(fbUserSession, 0);
            boolean zA1P = AnonymousClass001.A1P(((C8GR) ((InterfaceC22289Aj9) AbstractC93754aD.A0m(c9ry.A01, fbUserSession, 68165))).A02, 2);
            ADR adr2 = new ADR();
            adr2.A00 = c205339oh.A00;
            adr2.A01 = zA1P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9ry.A0a(adr2);
        }
    }
}
