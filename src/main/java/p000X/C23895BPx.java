package p000X;

/* renamed from: X.BPx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23895BPx extends C0JW {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23895BPx) {
                C23895BPx c23895BPx = (C23895BPx) obj;
                if (!C24750yX.areEqual(this.A00, c23895BPx.A00) || !C24750yX.areEqual(this.A01, c23895BPx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)) * 31 * 31 * 31;
    }
}
