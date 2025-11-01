package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.3yH */
/* loaded from: classes3.dex */
public final class C85343yH {
    public volatile int A03;
    public volatile boolean A04;
    public volatile boolean A05;
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(98432);
    public final C273418w A00 = C273518x.A00(65727);

    public C85343yH() {
        if (C272118f.A01(131141) == C02P.A0Q) {
            try {
                AppContext.A01();
                this.A05 = true;
                A00(this).CmV(new Runnable() { // from class: X.3yI
                    public static final String __redex_internal_original_name = "MessengerSOAPAccountsStorageHandler$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C85343yH c85343yH = this.A00;
                        if (c85343yH.A04) {
                            return;
                        }
                        if (c85343yH.A05 && c85343yH.A04) {
                            return;
                        }
                        C85343yH.A00(c85343yH);
                        C85343yH.A01(c85343yH);
                    }
                });
                return;
            } catch (IllegalStateException unused) {
            }
        }
        this.A05 = false;
    }

    public static final FbSharedPreferences A00(C85343yH c85343yH) {
        return (FbSharedPreferences) c85343yH.A02.A00.get();
    }

    public static final void A01(C85343yH c85343yH) {
        int size;
        synchronized (c85343yH) {
            C02M.A05("MessengerSOAPAccountsStorageHandler.<get-accountEntriesCount>", 1852164031);
            try {
                size = A00(c85343yH).AmS(C30721Ph.A0D).entrySet().size();
                C02M.A00(-1986573579);
            } catch (Throwable th) {
                C02M.A00(1607051896);
                throw th;
            }
        }
        c85343yH.A03 = size;
        c85343yH.A04 = true;
    }

    public final void A02() {
        A00(this);
        synchronized (this) {
            C48c c48cEdit = A00(this).edit();
            c48cEdit.Cph(C30721Ph.A0D);
            c48cEdit.commitImmediately();
        }
    }

    public final void A03(String str) {
        A00(this);
        C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A08, str);
        synchronized (this) {
            C18N.A1I(A00(this).edit(), c28051CdA0K, true);
        }
    }
}
