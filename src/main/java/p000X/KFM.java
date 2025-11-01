package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;

/* loaded from: classes8.dex */
public final class KFM implements OUL {
    public final NLC A02 = (NLC) AbstractC272018e.A05(132114);
    public final C6UO A01 = AbstractC36440HSv.A0Q();
    public final Context A00 = AbstractC272018e.A00();

    @Override // p000X.OUL
    public void ABn(FbUserSession fbUserSession, C62082rd c62082rd, C48698NLi c48698NLi) {
        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) c62082rd.A1Q();
        C58462jc c58462jcA02 = c48698NLi.A02();
        if (c62082rd instanceof C37762Hx2) {
            ((C37762Hx2) c62082rd).A02 = new KF9(fbUserSession, this, c48698NLi);
            return;
        }
        if (c62082rd instanceof LTX) {
            ((LTX) c62082rd).A08 = new C48110Mtu(fbUserSession, c58462jcA02, this, c48698NLi);
            return;
        }
        if (c62082rd instanceof C37781HxN) {
            C37781HxN c37781HxN = (C37781HxN) c62082rd;
            C40776JRv c40776JRv = new C40776JRv(fbUserSession, this, c48698NLi);
            c37781HxN.A00 = c40776JRv;
            if (c37781HxN.A01) {
                c40776JRv.A02.A03();
                return;
            }
            return;
        }
        if (c62082rd instanceof C37782HxO) {
            C37782HxO c37782HxO = (C37782HxO) c62082rd;
            c37782HxO.A02 = new C49716Nva(fbUserSession, c37782HxO, this, c48698NLi);
            return;
        }
        if (c62082rd instanceof LTC) {
            ((LTC) c62082rd).A05 = new KFQ(fbUserSession, fbFragmentActivity, c58462jcA02, this, c48698NLi);
        } else if (c62082rd instanceof LTH) {
            ((LTH) c62082rd).A0D = new Nw7(fbUserSession, fbFragmentActivity, this, c48698NLi);
        } else if (c62082rd instanceof C37764Hx4) {
            ((C37764Hx4) c62082rd).A00 = new C40775JRu(fbUserSession, this, c48698NLi);
        }
    }
}
