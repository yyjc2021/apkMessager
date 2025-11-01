package p000X;

import java.util.List;

/* renamed from: X.BPy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23896BPy extends C0JW {
    public int A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23896BPy) {
                C23896BPy c23896BPy = (C23896BPy) obj;
                if (!C24750yX.areEqual(this.A01, c23896BPy.A01) || this.A00 != c23896BPy.A00 || !C24750yX.areEqual(this.A02, c23896BPy.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, ((C18P.A05(this.A01) * 31) + this.A00) * 31);
    }
}
