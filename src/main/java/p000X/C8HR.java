package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8HR */
/* loaded from: classes5.dex */
public final class C8HR {
    public AbstractC198729aC A00;
    public boolean A01;
    public final C273418w A02;
    public final Set A03;

    public C8HR(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A03 = new CopyOnWriteArraySet();
        this.A00 = C8G3.A00;
    }

    public void A00(AbstractC200829fv abstractC200829fv) {
        C24750yX.A0G(abstractC200829fv, 0);
        this.A03.add(abstractC200829fv);
    }

    public void A01(AbstractC200829fv abstractC200829fv) {
        C24750yX.A0G(abstractC200829fv, 0);
        this.A03.remove(abstractC200829fv);
    }

    public void A02(boolean z) {
        if (this.A01 != z) {
            this.A01 = z;
            for (AbstractC200829fv abstractC200829fv : this.A03) {
                if (abstractC200829fv instanceof C9RN) {
                    C9RN c9rn = (C9RN) abstractC200829fv;
                    if (2 - c9rn.f696$t == 0) {
                        C8KY.A01((C8KY) c9rn.A00);
                    }
                }
            }
            ((C40561pr) this.A02.A00.get()).A04(EnumC175668Hv.A0L);
        }
    }
}
