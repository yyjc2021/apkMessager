package p000X;

/* renamed from: X.47o, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C47o {
    public int A00;
    public int A01;
    public int A02;

    public C47o A01() {
        return this instanceof C91884Qq ? ((C91884Qq) this).A05 : this instanceof C83073tD ? ((C83073tD) this).A05 : ((C91904Qs) this).A05;
    }

    public Object A02() {
        if (this instanceof C91884Qq) {
            return ((C91884Qq) this).A02;
        }
        if (this instanceof AbstractC91894Qr) {
            return ((AbstractC91894Qr) this).A00;
        }
        if (this instanceof C83073tD) {
            return ((C83073tD) this).A01;
        }
        return null;
    }

    public String A03() {
        return this instanceof C91884Qq ? ((C91884Qq) this).A03 : this instanceof AbstractC91894Qr ? ((AbstractC91894Qr) this).A01 : this instanceof C83073tD ? ((C83073tD) this).A02 : ((C91904Qs) this).A01;
    }

    public String A04() {
        int i = this.A02;
        return i != 0 ? i != 1 ? i != 2 ? "?" : "Object" : "Array" : "root";
    }

    public void A05(Object obj) {
        if (this instanceof C91884Qq) {
            ((C91884Qq) this).A02 = obj;
        } else if (this instanceof AbstractC91894Qr) {
            ((AbstractC91894Qr) this).A00 = obj;
        } else if (this instanceof C83073tD) {
            ((C83073tD) this).A01 = obj;
        }
    }

    public String toString() {
        char c;
        StringBuilder sbA0l = AnonymousClass001.A0l(64);
        int i = this.A02;
        if (i != 0) {
            if (i != 1) {
                sbA0l.append('{');
                String strA03 = A03();
                char c2 = '?';
                if (strA03 != null) {
                    c2 = '\"';
                    sbA0l.append('\"');
                    C38511lY.A00(sbA0l, strA03);
                }
                sbA0l.append(c2);
                c = '}';
            } else {
                sbA0l.append('[');
                int i2 = this.A00;
                if (i2 < 0) {
                    i2 = 0;
                }
                sbA0l.append(i2);
                c = ']';
            }
            sbA0l.append(c);
        } else {
            sbA0l.append("/");
        }
        return sbA0l.toString();
    }
}
