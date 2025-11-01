package p000X;

import com.facebook.wearable.airshield.security.Hash;

/* renamed from: X.PuW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52851PuW {
    public Hash A00;
    public Hash A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52851PuW) {
                C52851PuW c52851PuW = (C52851PuW) obj;
                if (!C24750yX.areEqual(this.A01, c52851PuW.A01) || !C24750yX.areEqual(this.A00, c52851PuW.A00)) {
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
        sbA0k.append("Challenges(tx=");
        sbA0k.append(this.A01);
        sbA0k.append(", rx=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
