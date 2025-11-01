package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.CzH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27646CzH {
    public static volatile String A05;
    public static volatile String A06;
    public static volatile String A07;
    public final int A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final Set A04;

    public C27646CzH(String str, String str2, String str3, Set set, int i) {
        this.A01 = str;
        this.A00 = i;
        this.A02 = str2;
        this.A03 = str3;
        this.A04 = Collections.unmodifiableSet(set);
    }

    public String A00() {
        if (this.A04.contains("id")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = "";
                }
            }
        }
        return A05;
    }

    public String A01() {
        if (this.A04.contains("name")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = "";
                }
            }
        }
        return A06;
    }

    public String A02() {
        if (this.A04.contains("profilePicUrl")) {
            return this.A03;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = "";
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27646CzH) {
                C27646CzH c27646CzH = (C27646CzH) obj;
                if (!C24750yX.areEqual(A00(), c27646CzH.A00()) || this.A00 != c27646CzH.A00 || !C24750yX.areEqual(A01(), c27646CzH.A01()) || !C24750yX.areEqual(A02(), c27646CzH.A02())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A02(), C2N6.A04(A01(), (C2N6.A03(A00()) * 31) + this.A00));
    }
}
