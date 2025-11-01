package p000X;

import android.net.Uri;

/* renamed from: X.62k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1283262k extends C0JW implements InterfaceC90034Hy {
    public Uri A00;
    public C3La A01;
    public final boolean A02;
    public final Uri A03;

    public C1283262k(boolean z, Uri uri) {
        this.A03 = uri;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean AI6(Uri uri) {
        Uri uri2;
        String string;
        return this.A03.equals(uri) || !((uri2 = this.A00) == null || (string = uri2.toString()) == null || !AbstractC18130li.A0V(string, C24750yX.A03(uri), false));
    }

    @Override // p000X.InterfaceC90034Hy
    public String BMF() {
        String string = this.A03.toString();
        C24750yX.A0C(string);
        return string;
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1283262k) {
                C1283262k c1283262k = (C1283262k) obj;
                if (!C24750yX.areEqual(this.A03, c1283262k.A03) || this.A02 != c1283262k.A02) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC90034Hy
    public int hashCode() {
        return (this.A03.hashCode() * 31) + AbstractC56782gY.A02(this.A02);
    }
}
