package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;

/* loaded from: classes7.dex */
public final class Go8 implements HNL {

    /* renamed from: $t */
    public final int f1888$t;
    public final Object A00;

    public Go8(Object obj, int i) {
        this.f1888$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HNL
    public void CGe(FbUserSession fbUserSession, Integer num) {
        if (this.f1888$t != 0) {
            C34400GPo c34400GPo = (C34400GPo) this.A00;
            if (ECH.A1b(c34400GPo.A01)) {
                C34400GPo.A00(c34400GPo).A1e(false);
                return;
            }
            return;
        }
        C24750yX.A0G(num, 1);
        C34445GSt c34445GSt = ((FeedbackReportFragment) this.A00).A07;
        if (c34445GSt == null) {
            throw AnonymousClass001.A0O();
        }
        c34445GSt.A0B(num);
    }
}
