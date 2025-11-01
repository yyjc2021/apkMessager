package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.FbAvatarEditorBaseActivity;

/* renamed from: X.LZs */
/* loaded from: classes9.dex */
public final class C45208LZs extends LZK {

    /* renamed from: $t */
    public final int f2747$t;
    public final Object A00;

    public C45208LZs(Object obj, int i) {
        this.f2747$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C180748eo.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        switch (this.f2747$t) {
            case 0:
                C180748eo c180748eo = (C180748eo) interfaceC21871Abq;
                C24750yX.A0G(c180748eo, 0);
                ((FbAvatarEditorBaseActivity) this.A00).A01 = c180748eo.A00;
                break;
            case 1:
                C180748eo c180748eo2 = (C180748eo) interfaceC21871Abq;
                C24750yX.A0G(c180748eo2, 0);
                LTS lts = (LTS) this.A00;
                MGE mge = c180748eo2.A00;
                lts.A00 = mge;
                if (MGE.A03 == mge) {
                    ((C208359us) C273418w.A0D(lts.A08)).A00((FbUserSession) lts.A0D.getValue(), false);
                    break;
                }
                break;
            case 2:
                C180748eo c180748eo3 = (C180748eo) interfaceC21871Abq;
                C24750yX.A0G(c180748eo3, 0);
                ((C49312Nlr) this.A00).A01 = c180748eo3.A00;
                break;
        }
    }
}
