package p000X;

import java.util.List;

/* renamed from: X.7TQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TQ {
    public String A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7TQ) {
                C7TQ c7tq = (C7TQ) obj;
                if (!C24750yX.areEqual(this.A00, c7tq.A00) || !C24750yX.areEqual(this.A02, c7tq.A02) || !C24750yX.areEqual(this.A01, c7tq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadSurfingItem(entity=");
        sbA0k.append(this.A00);
        sbA0k.append(", prompts=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(146));
        sbA0k.append((String) null);
        sbA0k.append(", entityType=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
