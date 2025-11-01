package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.3Cv, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Cv {
    public AnonymousClass431 A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3Cv) {
                C3Cv c3Cv = (C3Cv) obj;
                if (this.A01 != c3Cv.A01 || !C24750yX.areEqual(this.A00, c3Cv.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC69173Eq.A00(this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ResizeTransformation(mode=");
        Integer num = this.A01;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "S_CONTAINS" : "P_SPILL" : StrictModeDI.empty);
        sbA0k.append(", dimensions=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
