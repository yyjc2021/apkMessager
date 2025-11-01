package p000X;

/* renamed from: X.Omi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51208Omi {
    public final C0U4[] A00;

    public C51208Omi(C0U4[] c0u4Arr) {
        this.A00 = c0u4Arr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C51208Omi) {
            C0U4[] c0u4Arr = ((C51208Omi) obj).A00;
            long j = c0u4Arr[0].A00;
            C0U4[] c0u4Arr2 = this.A00;
            if (j == c0u4Arr2[0].A00 && c0u4Arr[1].A00 == c0u4Arr2[1].A00) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (int) this.A00[0].A00;
    }
}
