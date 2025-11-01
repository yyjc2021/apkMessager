package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.J9b, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40306J9b {
    public Drawable A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40306J9b) {
                C40306J9b c40306J9b = (C40306J9b) obj;
                if (!C24750yX.areEqual(this.A00, c40306J9b.A00) || !C24750yX.areEqual(this.A01, c40306J9b.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ZeroPlaceholderParams(overlayDrawable=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(536));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
