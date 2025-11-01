package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class ACO implements InterfaceC22103Afl {

    /* renamed from: $t */
    public final int f773$t;
    public final Object A00;
    public final Object A01;

    public ACO(Object obj, Object obj2, int i) {
        this.f773$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1X(EffectItem effectItem) {
        switch (this.f773$t) {
            case 0:
                ((AbstractC36549HYc) this.A01).A01(C9YP.SYSTEM, new R5J(this.A00, effectItem, 0), effectItem, "messenger_face_detection");
                break;
            case 1:
                K57.A00((FbUserSession) this.A00, (K57) this.A01);
                break;
            case 2:
                C24750yX.A0G(effectItem, 0);
                QXU.A01((FbUserSession) this.A00, (QXU) this.A01, effectItem);
                break;
            default:
                AbstractC165617oR.A0W(effectItem).A05("AvatarInRtcController", "effect download complete: %d", C18N.A1a(effectItem.A01()));
                C8IB.A02(effectItem, (C8IB) this.A01);
                break;
        }
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1d(EffectItem effectItem, Throwable th) {
        switch (this.f773$t) {
            case 0:
                return;
            case 1:
                K57.A00((FbUserSession) this.A00, (K57) this.A01);
                return;
            case 2:
                QXU qxu = (QXU) this.A01;
                qxu.A09.A00(0);
                C273418w.A0C(QXU.A00(qxu).A00).markerEnd(5505185, (short) 3);
                return;
            default:
                C24750yX.A0I(effectItem, th);
                C78343kV.A03.A05("AvatarInRtcController", "effect download failed: %d", C18N.A1a(effectItem.A01()));
                C8IB c8ib = (C8IB) this.A01;
                EffectItem effectItem2 = C8IB.A00(c8ib).A02;
                if (effectItem2 == null || effectItem2.A01() != ((BaseItem) this.A00).A01()) {
                    return;
                }
                ((C201669ha) AbstractC29061Hl.A06(c8ib.A04, 67108)).A02("assets_loading_failure", th.toString());
                C206019pw c206019pw = c8ib.A01;
                if (c206019pw == null) {
                    C24750yX.A0O("stateUpdateDelegate");
                    throw C0RU.createAndThrow();
                }
                c206019pw.A00.A0D(th);
                return;
        }
    }
}
