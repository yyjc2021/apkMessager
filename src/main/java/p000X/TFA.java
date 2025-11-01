package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class TFA {
    public static final int[] A05 = {C01932._name_removed__res_0x7f1e04bf, C01932._name_removed__res_0x7f1e04d1, C01932._name_removed__res_0x7f1e04d8, C01932._name_removed__res_0x7f1e04de, C01932._name_removed__res_0x7f1e04cd, C01932._name_removed__res_0x7f1e04d0, C01932._name_removed__res_0x7f1e04ce, C01932._name_removed__res_0x7f1e04e1, C01932._name_removed__res_0x7f1e04aa};
    public Context A00;
    public LayoutInflater A01;
    public FbUserSession A02;
    public C273418w A03;
    public AtomicBoolean A04;

    public final void A00() {
        Executor executorA0E;
        LayoutInflater layoutInflater = this.A01;
        if (layoutInflater == null || (executorA0E = C273418w.A0E(((C58339TAn) C273418w.A0D(this.A03)).A00)) == null || !this.A04.compareAndSet(false, true)) {
            return;
        }
        executorA0E.execute(new TtM(layoutInflater));
    }
}
