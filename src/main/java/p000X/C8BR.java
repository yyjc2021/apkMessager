package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8BR */
/* loaded from: classes5.dex */
public final class C8BR extends AbstractC191508zu {
    public final int A00;
    public final String A01;

    @NeverInline
    public C8BR(int i, String str) {
        super(false, AbstractC10760Rg.A0F(i, "Ended: ", " - ", str));
        this.A00 = i;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8BR) {
                C8BR c8br = (C8BR) obj;
                if (this.A00 != c8br.A00 || !C24750yX.areEqual(this.A01, c8br.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Ended(reason=");
        sbA0k.append(this.A00);
        sbA0k.append(", subReason=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
