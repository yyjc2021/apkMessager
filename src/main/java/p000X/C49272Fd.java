package p000X;

import java.util.Arrays;

/* renamed from: X.2Fd */
/* loaded from: classes2.dex */
public final class C49272Fd {
    public static final C49272Fd A02 = new C49272Fd(-1, false);
    public static final C49272Fd A03 = new C49272Fd(-2, false);
    public static final C49272Fd A04 = new C49272Fd(-1, true);
    public final int A00;
    public final boolean A01;

    public C49272Fd(int i, boolean z) {
        this.A00 = i;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C49272Fd) {
                C49272Fd c49272Fd = (C49272Fd) obj;
                if (this.A00 != c49272Fd.A00 || this.A01 != c49272Fd.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(Integer.valueOf(this.A00), Boolean.valueOf(this.A01));
    }

    public String toString() {
        return C18N.A0x(null, "%d defer:%b", Arrays.copyOf(new Object[]{Integer.valueOf(this.A00), Boolean.valueOf(this.A01)}, 2));
    }
}
