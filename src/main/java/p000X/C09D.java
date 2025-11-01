package p000X;

import java.util.Arrays;

/* renamed from: X.09D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09D {
    public final int A00;
    public final C0Lj A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public boolean equals(Object obj) {
        String str;
        String str2;
        Object obj2;
        Object obj3;
        String str3;
        String str4;
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C09D c09d = (C09D) obj;
                if (this.A04 != c09d.A04 || this.A05 != c09d.A05 || this.A00 != c09d.A00 || (((str = this.A02) != (str2 = c09d.A02) && (str == null || !str.equals(str2))) || (((obj2 = this.A01.get()) != (obj3 = c09d.A01.get()) && (obj2 == null || !obj2.equals(obj3))) || ((str3 = this.A03) != (str4 = c09d.A03) && (str3 == null || !str3.equals(str4)))))) {
                }
            }
            return false;
        }
        return true;
    }

    public static C09D A00(String str, String str2) {
        C09E c09e = new C09E();
        c09e.A02 = str;
        c09e.A03 = str2;
        return new C09D(c09e);
    }

    public static C09E A01(String str, String str2) {
        C09E c09e = new C09E();
        c09e.A02 = str;
        c09e.A03 = str2;
        return c09e;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A03, Boolean.valueOf(this.A04), Integer.valueOf(this.A00)});
    }

    public C09D(final C09E c09e) {
        this.A02 = c09e.A02;
        this.A03 = c09e.A03;
        this.A04 = c09e.A05;
        this.A00 = c09e.A00;
        this.A05 = c09e.A06;
        final C0Lj c0Lj = new C0Lj() { // from class: X.09F
            @Override // p000X.C0Lj
            public final Object get() {
                C09E c09e2 = c09e;
                Throwable th = c09e2.A04;
                if (th != null) {
                    return th;
                }
                C0Lj c0Lj2 = c09e2.A01;
                if (c0Lj2 != null) {
                    return c0Lj2.get();
                }
                return null;
            }
        };
        this.A01 = new C0Lj(c0Lj) { // from class: X.09G
            public Object A00;
            public boolean A01 = false;
            public final C0Lj A02;

            @Override // p000X.C0Lj
            public Object get() {
                if (!this.A01) {
                    this.A00 = this.A02.get();
                    this.A01 = true;
                }
                return this.A00;
            }

            {
                this.A02 = c0Lj;
            }
        };
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SoftError{mCategory='");
        sbA0k.append(this.A02);
        sbA0k.append('\'');
        sbA0k.append(", mMessage='");
        sbA0k.append(this.A03);
        sbA0k.append('\'');
        sbA0k.append(", mCause=");
        sbA0k.append(this.A01.get());
        sbA0k.append(", mFailHarder=");
        sbA0k.append(this.A04);
        sbA0k.append(", mSamplingFrequency=");
        sbA0k.append(this.A00);
        sbA0k.append(", mOnlyIfEmployeeOrBetaBuild=");
        sbA0k.append(this.A05);
        return AnonymousClass001.A0f(sbA0k);
    }
}
