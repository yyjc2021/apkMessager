package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.D5d */
/* loaded from: classes6.dex */
public final class C27803D5d {
    public static final C27803D5d A03 = new C27803D5d(0, null, false);
    public final int A00;
    public final String A01;
    public final boolean A02;

    public C27803D5d(int i, String str, boolean z) {
        this.A00 = i;
        this.A01 = str;
        this.A02 = z;
    }

    public final boolean A00() {
        String str = this.A01;
        return (str == null || str.length() == 0 || this.A00 == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        C27803D5d c27803D5d;
        if (this != obj) {
            if (!C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null) || !(obj instanceof C27803D5d) || (c27803D5d = (C27803D5d) obj) == null || this.A00 != c27803D5d.A00 || !C24750yX.areEqual(this.A01, c27803D5d.A01) || this.A02 != c27803D5d.A02) {
                return false;
            }
        }
        return true;
    }

    @NeverInline
    public int hashCode() {
        return AbstractC93734aB.A00(((this.A00 * 31) + C18P.A06(this.A01)) * 31, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnimatedOptions(loopCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", thumbnailUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", disableAnimation=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
