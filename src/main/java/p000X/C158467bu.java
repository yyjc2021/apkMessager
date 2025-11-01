package p000X;

import android.net.Uri;

/* renamed from: X.7bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158467bu implements InterfaceC90034Hy {
    public String A00;
    public boolean A01;

    @Override // p000X.InterfaceC90034Hy
    public boolean AI6(Uri uri) {
        return C24750yX.A0W(this.A00, 1, C24750yX.A03(uri));
    }

    @Override // p000X.InterfaceC90034Hy
    public String BMF() {
        return this.A00;
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean equals(Object obj) {
        if (!this.A01) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C158467bu) obj).A00);
    }

    @Override // p000X.InterfaceC90034Hy
    public int hashCode() {
        return !this.A01 ? super.hashCode() : this.A00.hashCode();
    }
}
