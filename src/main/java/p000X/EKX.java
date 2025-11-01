package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes7.dex */
public abstract class EKX {
    public FbUserSession A00;
    public AtomicReference A01;

    public final C95624dp A00() {
        C95624dp c95624dp;
        boolean z;
        String str;
        String str2;
        boolean zA1X = false;
        long jA0B = 0;
        long j = 0;
        long jA0B2 = 0;
        long jA0B3 = 0;
        AtomicReference atomicReference = this.A01;
        C95624dp c95624dp2 = (C95624dp) atomicReference.get();
        if (c95624dp2 != null) {
            return c95624dp2;
        }
        synchronized (this) {
            c95624dp = (C95624dp) atomicReference.get();
            if (c95624dp == null) {
                c95624dp = null;
                C95444dW c95444dW = (C95444dW) this;
                if (((FbUserSessionImpl) this.A00).A04) {
                    str = c95444dW.A09;
                    str2 = "No config for logged out user";
                } else {
                    if (C18N.A1X((C4A5) C273418w.A0D(c95444dW.A05), 72340288785355471L)) {
                        jA0B2 = C18N.A0B((C4A5) C273418w.A0D(c95444dW.A05), 72621763762193233L);
                        jA0B3 = C18N.A0B((C4A5) C273418w.A0D(c95444dW.A05), 72621763762258770L);
                        jA0B = C18N.A0B((C4A5) C273418w.A0D(c95444dW.A05), 72621763762127696L);
                        zA1X = C18N.A1X((C4A5) C273418w.A0D(c95444dW.A05), 72340288785617616L);
                        z = true;
                        j = 86400;
                    } else {
                        C18960nH.A01(4, c95444dW.A09, "Sync not enabled for user");
                        z = false;
                    }
                    str = c95444dW.A09;
                    if (z) {
                        C18960nH.A01(4, str, "Sync enabled for user");
                        long j2 = jA0B >= 3 ? jA0B : 3L;
                        if (jA0B2 < 60) {
                            jA0B2 = 60;
                        }
                        if (jA0B3 < 60) {
                            jA0B3 = 60;
                        }
                        if (j < 15) {
                            j = 15;
                        }
                        c95624dp = new C95624dp(jA0B2, jA0B3, j2, j, zA1X);
                        atomicReference.set(c95624dp);
                    } else {
                        str2 = "Sync not enabled for user";
                    }
                }
                C18960nH.A01(4, str, str2);
            }
        }
        return c95624dp;
    }
}
