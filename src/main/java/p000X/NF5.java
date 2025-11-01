package p000X;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NF5 {
    public static NF5 A03;
    public GoogleSignInAccount A00;
    public GoogleSignInOptions A01;
    public NOG A02;

    public static synchronized NF5 A00(Context context) {
        return A01(context.getApplicationContext());
    }

    public static synchronized NF5 A01(Context context) {
        NF5 nf5;
        nf5 = A03;
        if (nf5 == null) {
            nf5 = new NF5();
            NOG nogA00 = NOG.A00(context);
            nf5.A02 = nogA00;
            nf5.A00 = nogA00.A04();
            nf5.A01 = nogA00.A05();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A03 = nf5;
        }
        return nf5;
    }

    public final synchronized void A02() {
        NOG nog = this.A02;
        Lock lock = nog.A01;
        lock.lock();
        try {
            nog.A00.edit().clear().apply();
            lock.unlock();
            this.A00 = null;
            this.A01 = null;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
