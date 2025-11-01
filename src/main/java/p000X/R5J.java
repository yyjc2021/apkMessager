package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes10.dex */
public final class R5J implements InterfaceC22104Afm {

    /* renamed from: $t */
    public final int f3167$t;
    public final Object A00;
    public final Object A01;

    public R5J(Object obj, Object obj2, int i) {
        this.f3167$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22104Afm
    public void C2X(String str) {
    }

    @Override // p000X.InterfaceC22104Afm
    public void C2Z(EffectItem effectItem, C209529xi c209529xi) {
        if (this.f3167$t == 0) {
            C18N.A14(((C92144Sn) this.A00).A01).execute(new RunnableC43002KUc(c209529xi, this));
        } else {
            QXU qxu = (QXU) this.A01;
            AbstractC93754aD.A0I(qxu.A06).post(new RTR((FbUserSession) this.A00, qxu, c209529xi));
        }
    }
}
