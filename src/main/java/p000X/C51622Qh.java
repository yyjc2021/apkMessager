package p000X;

/* renamed from: X.2Qh */
/* loaded from: classes2.dex */
public final class C51622Qh {
    public int A00;
    public int A01;
    public int A02;
    public Object A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51622Qh) {
                C51622Qh c51622Qh = (C51622Qh) obj;
                int i = this.A00;
                if (i == c51622Qh.A00) {
                    if (i == 8) {
                        int i2 = this.A01;
                        int i3 = this.A02;
                        if (Math.abs(i2 - i3) != 1 || i2 != c51622Qh.A02 || i3 != c51622Qh.A01) {
                        }
                    }
                    if (this.A01 == c51622Qh.A01 && this.A02 == c51622Qh.A02) {
                        Object obj2 = this.A03;
                        Object obj3 = c51622Qh.A03;
                        if (obj2 != null) {
                            if (!obj2.equals(obj3)) {
                                return false;
                            }
                        } else if (obj3 != null) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00 * 31) + this.A02) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C18N.A1Q(sbA0k, System.identityHashCode(this));
        sbA0k.append("[");
        int i = this.A00;
        sbA0k.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sbA0k.append(",s:");
        sbA0k.append(this.A02);
        sbA0k.append("c:");
        sbA0k.append(this.A01);
        sbA0k.append(",p:");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
