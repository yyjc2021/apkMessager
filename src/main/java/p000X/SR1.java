package p000X;

/* loaded from: classes11.dex */
public final class SR1 extends TBL {
    public static C58534TMe A02;
    public float A00;
    public float A01;

    static {
        SR1 sr1 = new SR1();
        sr1.A01 = 0.0f;
        sr1.A00 = 0.0f;
        C58534TMe c58534TMeA00 = C58534TMe.A00(sr1, 256);
        A02 = c58534TMeA00;
        c58534TMeA00.A00 = 0.5f;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof SR1) {
                    SR1 sr1 = (SR1) obj;
                    if (this.A01 != sr1.A01 || this.A00 != sr1.A00) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A01) ^ Float.floatToIntBits(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01);
        sbA0k.append("x");
        sbA0k.append(this.A00);
        return sbA0k.toString();
    }
}
