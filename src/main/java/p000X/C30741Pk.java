package p000X;

import com.facebook.stash.core.Stash;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1Pk */
/* loaded from: classes2.dex */
public final class C30741Pk {
    public Set A00;
    public final long A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Map A04;
    public final ReentrantLock A05;
    public final ReentrantLock A06;
    public final C0K4 A07;
    public final boolean A08;

    public C30741Pk() {
        C273418w c273418wA00 = C273518x.A00(68421);
        this.A02 = c273418wA00;
        this.A08 = ((C02P) ((C19A) c273418wA00.A00.get()).A00.A00.get()).ordinal() == 1;
        this.A01 = ((C19A) this.A02.A00.get()).A00();
        this.A03 = C273318u.A00(66216);
        this.A07 = AnonymousClass016.A01(C30751Pl.A00);
        this.A05 = new ReentrantLock();
        this.A06 = new ReentrantLock();
        this.A04 = new HashMap();
    }

    public static final Set A00(C30741Pk c30741Pk) {
        Set set = c30741Pk.A00;
        if (set != null) {
            return set;
        }
        ReentrantLock reentrantLock = c30741Pk.A05;
        reentrantLock.lock();
        try {
            Set set2 = c30741Pk.A00;
            Set set3 = set2;
            if (set2 == null) {
                C02M.A05("PrefsExternalValueStorage.loadInitialExternalKeys", -2141760375);
                try {
                    HashSet hashSetA0y = C18N.A0y(((Stash) c30741Pk.A07.getValue()).getAllKeys());
                    if (C18960nH.A01.BYv(3)) {
                        hashSetA0y.size();
                        Iterator itA0z = C18N.A0z(hashSetA0y);
                        while (itA0z.hasNext()) {
                            itA0z.next();
                        }
                    }
                    C02M.A00(1453986178);
                    c30741Pk.A00 = hashSetA0y;
                    set3 = hashSetA0y;
                } catch (Throwable th) {
                    C02M.A00(2045154811);
                    throw th;
                }
            }
            return set3;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void A01(C30741Pk c30741Pk, String str) {
        ReentrantLock reentrantLock = c30741Pk.A05;
        reentrantLock.lock();
        try {
            if (A00(c30741Pk).remove(str)) {
                reentrantLock.unlock();
                ((Stash) c30741Pk.A07.getValue()).remove(str);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String A02(String str) {
        int i;
        C24750yX.A0G(str, 0);
        String str2 = null;
        if (!this.A08) {
            return null;
        }
        ReentrantLock reentrantLock = this.A06;
        reentrantLock.lock();
        try {
            C3HY c3hy = (C3HY) this.A04.get(str);
            if (c3hy != null) {
                return c3hy.A01;
            }
            reentrantLock.unlock();
            C02M.A07("readExternalValue[%s]", C1DA.A00(C1DA.A00, str, true), 195823948);
            try {
                try {
                    byte[] resourceToMemory = ((Stash) this.A07.getValue()).readResourceToMemory(str);
                    if (resourceToMemory != null) {
                        Charset charset = StandardCharsets.UTF_8;
                        C24750yX.A0D(charset);
                        str2 = new String(resourceToMemory, charset);
                    } else {
                        C18960nH.A0O("PrefsExternalValueStorage", "Value for %s not found in stash. Did it expire?", str);
                    }
                    i = -219228790;
                } catch (IOException e) {
                    C18960nH.A0K("PrefsExternalValueStorage", "Failed to read %s from stash!", e, str);
                    i = -1402204690;
                }
                C02M.A00(i);
                return str2;
            } catch (Throwable th) {
                C02M.A00(1298055277);
                throw th;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @NeverInline
    public final boolean A03(Object obj) {
        long j = this.A01;
        return j > 0 && (obj instanceof String) && ((long) ((String) obj).length()) > j;
    }
}
