package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TGg */
/* loaded from: classes11.dex */
public final class C58447TGg {
    public static final C58447TGg A02;
    public static final C58447TGg A03;
    public int A00;
    public boolean A01;

    static {
        C58447TGg c58447TGg = new C58447TGg();
        c58447TGg.A00 = 2;
        c58447TGg.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c58447TGg;
        C58447TGg c58447TGg2 = new C58447TGg();
        c58447TGg2.A00 = 1;
        c58447TGg2.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c58447TGg2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58447TGg) {
                C58447TGg c58447TGg = (C58447TGg) obj;
                if (this.A00 != c58447TGg.A00 || this.A01 != c58447TGg.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(this.A00 * 31, this.A01);
    }

    public String toString() {
        return equals(A02) ? "TextMotion.Static" : equals(A03) ? "TextMotion.Animated" : "Invalid";
    }
}
