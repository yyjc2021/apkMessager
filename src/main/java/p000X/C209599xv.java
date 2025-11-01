package p000X;

import com.google.common.base.Objects;
import redex.C$StoreFenceHelper;

/* renamed from: X.9xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209599xv {
    public static final C209599xv A04;
    public static final C209599xv A05;
    public double A00;
    public double A01;
    public int A02;
    public int A03;

    static {
        C209599xv c209599xv = new C209599xv();
        c209599xv.A02 = 0;
        c209599xv.A00 = 0.5d;
        c209599xv.A01 = 0.5d;
        c209599xv.A03 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = c209599xv;
        C209599xv c209599xv2 = new C209599xv();
        c209599xv2.A02 = 1;
        c209599xv2.A00 = 0.5d;
        c209599xv2.A01 = 0.5d;
        c209599xv2.A03 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c209599xv2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof C209599xv) && Objects.equal(Integer.valueOf(this.A02), Integer.valueOf(((C209599xv) obj).A02))) {
                Double dValueOf = Double.valueOf(0.0d);
                if (Objects.equal(dValueOf, dValueOf)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(this.A02), Double.valueOf(0.0d));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        sbA0k.append(' ');
        sbA0k.append(0.0d);
        return sbA0k.toString();
    }
}
