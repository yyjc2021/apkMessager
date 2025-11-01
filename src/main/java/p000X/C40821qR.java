package p000X;

import android.graphics.Rect;

/* renamed from: X.1qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40821qR {
    public final C0A1 A00;
    public final C40811qQ A01;

    public C40821qR(C0A1 c0a1, C40811qQ c40811qQ) {
        C24750yX.A0G(c0a1, 2);
        this.A01 = c40811qQ;
        this.A00 = c0a1;
    }

    public final Rect A00() {
        C40811qQ c40811qQ = this.A01;
        return new Rect(c40811qQ.A01, c40811qQ.A03, c40811qQ.A02, c40811qQ.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
                C40821qR c40821qR = (C40821qR) obj;
                if (!C24750yX.areEqual(this.A01, c40821qR.A01) || !C24750yX.areEqual(this.A00, c40821qR.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WindowMetrics( bounds=");
        sbA0k.append(this.A01);
        sbA0k.append(", windowInsetsCompat=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
