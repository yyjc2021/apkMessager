package p000X;

import android.net.Uri;

/* loaded from: classes9.dex */
public class L9W extends MZ9 {
    public final Uri A00;

    public L9W(Uri uri) {
        C24750yX.A0G(uri, 1);
        this.A00 = uri;
    }

    @Override // p000X.MZ9
    public InterfaceC90034Hy A00() {
        return new L7M(this.A00.toString());
    }

    @Override // p000X.MZ9
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof L9W)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((L9W) obj).A00);
    }

    @Override // p000X.MZ9
    public int hashCode() {
        return this.A00.hashCode();
    }
}
