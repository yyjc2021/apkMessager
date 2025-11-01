package p000X;

/* loaded from: classes8.dex */
public final class J8H {
    public JNQ A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof J8H)) {
                J8H j8h = (J8H) obj;
                if (C24750yX.areEqual(this.A01, j8h.A01)) {
                    JNQ jnq = this.A00;
                    JNQ jnq2 = j8h.A00;
                    if (jnq != null) {
                        if (!jnq.equals(jnq2)) {
                        }
                    } else if (jnq2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
