package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function0;

/* renamed from: X.CYm */
/* loaded from: classes6.dex */
public abstract class AbstractC26205CYm {
    public long A00;

    public final int A00(Context context) {
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 66203);
        switch (A01().ordinal()) {
            case 0:
            case 4:
                return AbstractC22354AkF.A0j(c271918dA0J).Ac0();
            case 1:
                return AbstractC22354AkF.A0j(c271918dA0J).Arn();
            case 2:
                return AbstractC22354AkF.A0j(c271918dA0J).Az7();
            case 3:
                return AbstractC22354AkF.A0j(c271918dA0J).BEO();
            case 5:
                return AbstractC22354AkF.A0j(c271918dA0J).B1d();
            case 6:
                return AbstractC22354AkF.A0j(c271918dA0J).B3Y();
            default:
                throw C18N.A16();
        }
    }

    public CLK A01() {
        return this instanceof C7D ? ((C7D) this).A03 : this instanceof C7F ? ((C7F) this).A02 : ((C7E) this).A00;
    }

    public void A02(FbUserSession fbUserSession, Function0 function0) {
        if (this instanceof C7D) {
            C7D c7d = (C7D) this;
            C24750yX.A0G(fbUserSession, 0);
            SettableFuture settableFutureA00 = ((CWL) C273418w.A0D(c7d.A02)).A00(C7F.A03);
            C273418w.A0J(c7d.A01, new C28520DcA(11, fbUserSession, c7d, function0), settableFutureA00);
            return;
        }
        if (!(this instanceof C7F)) {
            C7E c7e = (C7E) this;
            C24750yX.A0G(fbUserSession, 0);
            ((AbstractC26205CYm) c7e).A00 = ((C119605kR) C273418w.A0D(c7e.A01)).A01();
        } else {
            C7F c7f = (C7F) this;
            SettableFuture settableFutureA002 = ((CWL) C273418w.A0D(c7f.A01)).A00(C7F.A03);
            C273418w.A0J(c7f.A00, new C28533DcN(function0, c7f, 26), settableFutureA002);
        }
    }
}
