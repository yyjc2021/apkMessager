package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.3La */
/* loaded from: classes2.dex */
public final class C3La {
    public static final C0K4 A02 = AnonymousClass016.A01(C3c2.A00);
    public int A00;
    public int A01;

    public C3La(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final String A00() {
        int i = this.A00;
        String strValueOf = i == Integer.MAX_VALUE ? "" : String.valueOf(i);
        int i2 = this.A01;
        return C18N.A0x(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{strValueOf, i2 == Integer.MAX_VALUE ? "" : String.valueOf(i2)}, 2));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
                C3La c3La = (C3La) obj;
                if (this.A00 != c3La.A00 || this.A01 != c3La.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }

    public String toString() {
        int i = this.A00;
        String strValueOf = i == Integer.MAX_VALUE ? "" : String.valueOf(i);
        int i2 = this.A01;
        return C18N.A0x(null, "%s-%s", Arrays.copyOf(new Object[]{strValueOf, i2 == Integer.MAX_VALUE ? "" : String.valueOf(i2)}, 2));
    }
}
