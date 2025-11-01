package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8w9 */
/* loaded from: classes5.dex */
public final class C189438w9 extends C0JW {
    public final int A00;
    public final boolean A01;

    @NeverInline
    public C189438w9(boolean z, int i) {
        this.A01 = z;
        this.A00 = i;
    }

    public final boolean A00() {
        return this.A01 || this.A00 != 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189438w9) {
                C189438w9 c189438w9 = (C189438w9) obj;
                if (this.A01 != c189438w9.A01 || this.A00 != c189438w9.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ScreenShareState(isScreenShareInitiating=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaSourceState=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    public C189438w9() {
        this(false, 0);
    }
}
