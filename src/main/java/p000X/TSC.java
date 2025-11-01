package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public final class TSC {
    public final AtomicReference A00;
    public final C0Js A01;

    @NeverInline
    public TSC(C0Js c0Js) {
        C24750yX.A0G(c0Js, 1);
        this.A01 = c0Js;
        this.A00 = new AtomicReference();
    }

    public static final TLD A00(TLD tld, TSC tsc, boolean z) {
        TLD tld2 = new TLD(tld);
        long jNow = tsc.A01.now();
        if (z) {
            tld2.A02 = jNow;
            tld2.A00++;
        } else {
            tld2.A01 += (int) (jNow - tld2.A02);
        }
        tld2.A05 = z;
        tld2.A04 = z;
        return tld2;
    }

    public static final TLD A01(TSC tsc) {
        AtomicReference atomicReference = tsc.A00;
        TLD tld = (TLD) atomicReference.get();
        if (tld != null) {
            return tld;
        }
        TLD tld2 = new TLD();
        atomicReference.set(tld2);
        return tld2;
    }

    public final TEm A02() {
        int i;
        TEm tEm = new TEm();
        TLD tldA01 = A01(this);
        tEm.A00 = tldA01.A00;
        long jNow = this.A01.now();
        if (tldA01.A05) {
            i = tldA01.A01 + ((int) (jNow - tldA01.A02));
        } else {
            i = tldA01.A01;
        }
        tEm.A01 = i;
        return tEm;
    }

    public final void A03(boolean z) {
        TLD tldA01;
        do {
            tldA01 = A01(this);
            if (tldA01.A05 == z && tldA01.A04 == z) {
                return;
            }
        } while (!C1GT.A00(this.A00, tldA01, A00(tldA01, this, z)));
    }
}
