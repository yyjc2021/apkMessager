package p000X;

import android.net.Uri;

/* loaded from: classes8.dex */
public final class K42 implements InterfaceC90034Hy {
    public int A00;
    public InterfaceC90034Hy A01;

    @Override // p000X.InterfaceC90034Hy
    public boolean AI6(Uri uri) {
        return this.A01.AI6(uri);
    }

    @Override // p000X.InterfaceC90034Hy
    public String BMF() {
        return null;
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof K42) {
                K42 k42 = (K42) obj;
                if (this.A00 != k42.A00 || !this.A01.equals(k42.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC90034Hy
    public int hashCode() {
        return (this.A01.hashCode() * 1013) + this.A00;
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, this.A01, "imageCacheKey");
        C82733sb.A00(c82733sbA00, String.valueOf(this.A00), "frameIndex");
        return c82733sbA00.toString();
    }
}
