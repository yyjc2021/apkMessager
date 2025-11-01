package p000X;

/* renamed from: X.5mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120695mX {
    public final EnumC34131dQ A00;
    public final CharSequence A01;

    public C120695mX(EnumC34131dQ enumC34131dQ, CharSequence charSequence) {
        this.A00 = enumC34131dQ;
        this.A01 = charSequence;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C120695mX) {
                C120695mX c120695mX = (C120695mX) obj;
                if (this.A00 != c120695mX.A00 || !C24750yX.areEqual(this.A01, c120695mX.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        EnumC34131dQ enumC34131dQ = this.A00;
        return C2N6.A04(this.A01, (enumC34131dQ == null ? -1 : enumC34131dQ.ordinal()) + 31);
    }
}
