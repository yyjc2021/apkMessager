package p000X;

/* renamed from: X.Ptm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52810Ptm {
    public C132756Mc A00;
    public C6NK A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C52810Ptm c52810Ptm = (C52810Ptm) obj;
            if (!this.A01.equals(c52810Ptm.A01)) {
                return false;
            }
            C132756Mc c132756Mc = this.A00;
            C132756Mc c132756Mc2 = c52810Ptm.A00;
            if (c132756Mc != null) {
                return c132756Mc.equals(c132756Mc2);
            }
            if (c132756Mc2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AnonymousClass001.A03(this.A00);
    }
}
