package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.GDv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34233GDv {
    public static volatile CharSequence A03;
    public static volatile CharSequence A04;
    public final CharSequence A00;
    public final CharSequence A01;
    public final Set A02;

    public C34233GDv(CharSequence charSequence, CharSequence charSequence2, Set set) {
        this.A00 = charSequence;
        this.A01 = charSequence2;
        this.A02 = Collections.unmodifiableSet(set);
    }

    public CharSequence A00() {
        if (this.A02.contains("subtitle")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = "";
                }
            }
        }
        return A03;
    }

    public CharSequence A01() {
        if (this.A02.contains("title")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = "";
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34233GDv) {
                C34233GDv c34233GDv = (C34233GDv) obj;
                if (!C24750yX.areEqual(A00(), c34233GDv.A00()) || !C24750yX.areEqual(A01(), c34233GDv.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A03(A00()));
    }
}
