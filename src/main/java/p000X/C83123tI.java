package p000X;

/* renamed from: X.3tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83123tI {
    public AbstractC38111ku A00;
    public Class A01;
    public boolean A02;
    public int A03;

    public C83123tI(Class cls, boolean z) {
        this.A01 = cls;
        this.A00 = null;
        this.A02 = z;
        int iHashCode = cls.getName().hashCode();
        this.A03 = z ? iHashCode + 1 : iHashCode;
    }

    public final boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj.getClass() == getClass()) {
                    C83123tI c83123tI = (C83123tI) obj;
                    if (c83123tI.A02 == this.A02) {
                        Class cls = this.A01;
                        if (cls == null) {
                            return this.A00.equals(c83123tI.A00);
                        }
                        if (c83123tI.A01 == cls) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.A03;
    }

    public final String toString() {
        Class cls = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (cls != null) {
            C18P.A1G(cls, "{class: ", sbA0k);
        } else {
            sbA0k.append("{type: ");
            sbA0k.append(this.A00);
        }
        sbA0k.append(", typed? ");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0e("}", sbA0k);
    }

    public C83123tI(AbstractC38111ku abstractC38111ku, boolean z) {
        int i;
        this.A00 = abstractC38111ku;
        this.A01 = null;
        this.A02 = z;
        int iHashCode = abstractC38111ku.hashCode();
        if (z) {
            i = iHashCode - 2;
        } else {
            i = iHashCode - 1;
        }
        this.A03 = i;
    }

    public C83123tI() {
    }
}
