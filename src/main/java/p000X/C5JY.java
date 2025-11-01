package p000X;

import android.app.Notification;

/* renamed from: X.5JY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5JY extends C0JW {
    public final int A00;
    public final Notification A01;
    public final String A02;

    public C5JY(String str, int i, Notification notification) {
        this.A00 = i;
        this.A02 = str;
        this.A01 = notification;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5JY) {
                C5JY c5jy = (C5JY) obj;
                if (this.A00 != c5jy.A00 || !C24750yX.areEqual(this.A02, c5jy.A02) || !C24750yX.areEqual(this.A01, c5jy.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, ((this.A00 * 31) + C18P.A05(this.A02)) * 31);
    }
}
