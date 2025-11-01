package p000X;

/* renamed from: X.Qa6 */
/* loaded from: classes10.dex */
public final class C53740Qa6 {
    public final C53745QaB A00;
    public final C53745QaB A01;

    public C53740Qa6(C53745QaB c53745QaB, C53745QaB c53745QaB2) {
        AbstractC116205dI.A01(c53745QaB);
        this.A00 = c53745QaB;
        AbstractC116205dI.A01(c53745QaB2);
        this.A01 = c53745QaB2;
    }

    public static C53740Qa6 A00(C53745QaB c53745QaB, long j, long j2) {
        return new C53740Qa6(c53745QaB, new C53745QaB(j, j2));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53740Qa6 c53740Qa6 = (C53740Qa6) obj;
                if (!this.A00.equals(c53740Qa6.A00) || !this.A01.equals(c53740Qa6.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        C53745QaB c53745QaB = this.A00;
        sbA0k.append(c53745QaB);
        C53745QaB c53745QaB2 = this.A01;
        sbA0k.append(c53745QaB.equals(c53745QaB2) ? "" : AnonymousClass001.A0Z(c53745QaB2, ", ", AnonymousClass001.A0k()));
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
