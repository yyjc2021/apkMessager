package p000X;

/* loaded from: classes11.dex */
public final class S41 extends AbstractC57119Sem {
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof S41) {
                AbstractC57119Sem abstractC57119Sem = (AbstractC57119Sem) obj;
                if (!C24750yX.areEqual(abstractC57119Sem.A01, this.A01) || !C24750yX.areEqual(abstractC57119Sem.A00, this.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A03(this.A01) * 31 * 31);
    }
}
