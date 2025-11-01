package p000X;

import java.util.Arrays;

/* renamed from: X.1a2 */
/* loaded from: classes2.dex */
public final class C32471a2 {
    public static final C32471a2 A02 = new C32471a2(null, null);
    public final String A00;
    public final String A01;

    public C32471a2(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C32471a2 c32471a2 = (C32471a2) obj;
                if (!C24750yX.areEqual(this.A01, c32471a2.A01) || !C24750yX.areEqual(this.A00, c32471a2.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00});
    }
}
