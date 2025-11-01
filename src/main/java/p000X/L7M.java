package p000X;

import android.net.Uri;

/* loaded from: classes9.dex */
public class L7M implements InterfaceC90034Hy {
    public final String A00;

    public L7M(String str) {
        if (str != null) {
            this.A00 = str;
        } else {
            C0CO.A02(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean AI6(Uri uri) {
        return this.A00.contains(uri.toString());
    }

    @Override // p000X.InterfaceC90034Hy
    public String BMF() {
        return this.A00;
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof L7M) {
            return this.A00.equals(((L7M) obj).A00);
        }
        return false;
    }

    @Override // p000X.InterfaceC90034Hy
    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return this.A00;
    }
}
