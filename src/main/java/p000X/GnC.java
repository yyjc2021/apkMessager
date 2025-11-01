package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.lists.model.FTSMessageIndexProgress;

/* loaded from: classes7.dex */
public final class GnC implements InterfaceC75823dg {

    /* renamed from: $t */
    public final int f1878$t;
    public final Object A00;
    public final Object A01;

    public GnC(Object obj, Object obj2, int i) {
        this.f1878$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75823dg
    public final void Bwh(FTSMessageIndexProgress fTSMessageIndexProgress) {
        int i = this.f1878$t;
        C24750yX.A0G(fTSMessageIndexProgress, 0);
        int i2 = fTSMessageIndexProgress.A01;
        if (i != 0) {
            if (i2 > fTSMessageIndexProgress.A00) {
                ((EWE) this.A01).A06 = C0RG.A00;
            }
            EWE.A02((EWE) this.A01);
            return;
        }
        if (i2 == 0 || i2 > fTSMessageIndexProgress.A00) {
            AbstractC123785sD.A00((FbUserSession) this.A01);
        }
    }
}
