package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.IJj */
/* loaded from: classes8.dex */
public final class C38386IJj extends AbstractC88894Cm {
    public C38697IVm A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C38697IVm A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C38697IVm c38697IVm = this.A00;
        C52052Sj c52052SjNewEventTrigger = c38697IVm.A01;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A01, c38697IVm, -967750011);
        }
        this.A00.A01 = c52052SjNewEventTrigger;
        A0D();
        return this.A00;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A00.A00 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(C40916JXt c40916JXt) {
        this.A00.A02 = c40916JXt;
        this.A02.set(1);
    }

    public void A2R(String str) {
        this.A00.A03 = str;
        this.A02.set(2);
    }
}
