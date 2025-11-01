package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.79v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1521379v {
    public final Uri A00;
    public final boolean A01;

    @NeverInline
    public C1521379v(boolean z, Uri uri) {
        this.A01 = z;
        this.A00 = uri;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1521379v) {
                C1521379v c1521379v = (C1521379v) obj;
                if (this.A01 != c1521379v.A01 || !C24750yX.areEqual(this.A00, c1521379v.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(2198, this.A01) * 31);
    }
}
