package p000X;

import java.net.Proxy;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.5Kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111425Kk {
    public static volatile Proxy.Type A04;
    public final int A00;
    public final String A01;
    public final Proxy.Type A02;
    public final Set A03;

    public C111425Kk(String str, Proxy.Type type, Set set, int i) {
        this.A01 = str;
        this.A00 = i;
        this.A02 = type;
        this.A03 = Collections.unmodifiableSet(set);
    }

    public Proxy.Type A00() {
        if (this.A03.contains("type")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = Proxy.Type.DIRECT;
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C111425Kk) {
                C111425Kk c111425Kk = (C111425Kk) obj;
                if (!C24750yX.areEqual(this.A01, c111425Kk.A01) || this.A00 != c111425Kk.A00 || A00() != c111425Kk.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (C2N6.A03(this.A01) * 31) + this.A00;
        Proxy.Type typeA00 = A00();
        return (iA03 * 31) + (typeA00 == null ? -1 : typeA00.ordinal());
    }
}
