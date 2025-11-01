package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3LN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3LN {
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public final C0M4 A05 = C271818c.A00(16655);
    public final C0M4 A02 = C271818c.A00(65663);
    public final C0M4 A04 = C271818c.A00(16414);
    public final C0M4 A01 = C271818c.A00(131160);
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public List mReferenceHolder = AnonymousClass001.A0t();
    public Map mLeakTypeMap = AnonymousClass001.A0w();
    public boolean A00 = false;

    static {
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A04, "hprof/");
        A07 = c28051CdA0S;
        C28051Cd c28051CdA0S2 = C18N.A0S(c28051CdA0S, "next/");
        A08 = c28051CdA0S2;
        A06 = C18N.A0S(c28051CdA0S2, "leak/");
    }

    public C3LN() {
        C19510oB.A04(new C49297Nlc(this, 0), false);
    }

    public void A00() {
        if (this.A00) {
            this.A05.get();
            if (C33991dA.A01()) {
                long jA0D = C18P.A0D(this.A01);
                C0M4 c0m4 = this.A02;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C28051Cd c28051Cd = A06;
                if (jA0D < fbSharedPreferencesA0Q.AxM(c28051Cd, jA0D) || !this.A03.compareAndSet(false, true)) {
                    return;
                }
                C48c c48cA0V = C18P.A0V(c0m4);
                c48cA0V.CkB(c28051Cd, jA0D + 86400000);
                c48cA0V.commit();
                C18N.A14(this.A04).execute(new Runnable() { // from class: X.3WA
                    public static final String __redex_internal_original_name = "LeakMemoryDumper$2";

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C80473oP.A00().A02().A06("Leak", null, 0);
                            Thread.sleep(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        } catch (InterruptedException unused) {
                        } catch (Throwable th) {
                            C3LN c3ln = this.A00;
                            C28051Cd c28051Cd2 = C3LN.A06;
                            c3ln.mReferenceHolder.clear();
                            c3ln.A00 = false;
                            c3ln.A03.set(false);
                            throw th;
                        }
                        C3LN c3ln2 = this.A00;
                        C28051Cd c28051Cd3 = C3LN.A06;
                        c3ln2.mReferenceHolder.clear();
                        c3ln2.A00 = false;
                        c3ln2.A03.set(false);
                    }
                });
            }
        }
    }
}
