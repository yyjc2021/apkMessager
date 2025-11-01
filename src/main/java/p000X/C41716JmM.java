package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.JmM */
/* loaded from: classes8.dex */
public final class C41716JmM {
    public static volatile C29W A03;
    public final int A00;
    public final C29W A01;
    public final Set A02;

    public C41716JmM(C29W c29w, Set set, int i) {
        this.A00 = i;
        this.A01 = c29w;
        this.A02 = Collections.unmodifiableSet(set);
    }

    private C29W A00() {
        if (this.A02.contains("textAlignment")) {
            return this.A01;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = C29W.A04;
                }
            }
        }
        return A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41716JmM) {
                C41716JmM c41716JmM = (C41716JmM) obj;
                if (this.A00 != c41716JmM.A00 || A00() != c41716JmM.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = 923521 + this.A00;
        return (i * 31) + AbstractC165647oU.A08(A00());
    }
}
