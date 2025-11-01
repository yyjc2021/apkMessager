package p000X;

/* renamed from: X.C3u, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25683C3u extends AbstractC26033CPc {
    public long A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C25683C3u) {
                C25683C3u c25683C3u = (C25683C3u) obj;
                if (this.A00 != c25683C3u.A00 || this.A01 != c25683C3u.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC22358AkJ.A03(this.A00), this.A01);
    }
}
