package p000X;

/* renamed from: X.2Ew */
/* loaded from: classes2.dex */
public final class C49202Ew {
    public final InterfaceC49092El A00;
    public final C49182Eu[] A01;

    public C49202Ew(InterfaceC49092El interfaceC49092El, C49182Eu[] c49182EuArr) {
        this.A00 = interfaceC49092El;
        this.A01 = c49182EuArr;
    }

    public static C49182Eu A00(C49202Ew c49202Ew, String str) {
        C49182Eu[] c49182EuArr = c49202Ew.A01;
        if (c49182EuArr != null) {
            InterfaceC49092El interfaceC49092El = c49202Ew.A00;
            int iB4K = interfaceC49092El.B4K(str);
            if (iB4K < 0) {
                if (str.equals("legacy_zero")) {
                    iB4K = 0;
                } else {
                    interfaceC49092El.Cqz(str, "Requested param not found");
                }
            }
            return c49182EuArr[iB4K];
        }
        return null;
    }

    public double A01(String str, double d) {
        C49182Eu c49182EuA00 = A00(this, str);
        if (c49182EuA00 == null) {
            return d;
        }
        try {
            d = c49182EuA00.A01();
            return d;
        } catch (C79383mU e) {
            this.A00.Cqz(str, e.getMessage());
            return d;
        }
    }

    public long A02(String str, long j) {
        C49182Eu c49182EuA00 = A00(this, str);
        if (c49182EuA00 == null) {
            return j;
        }
        try {
            j = c49182EuA00.A02();
            return j;
        } catch (C79383mU e) {
            this.A00.Cqz(str, e.getMessage());
            return j;
        }
    }

    public boolean A03(String str, boolean z) throws C79383mU {
        C49182Eu c49182EuA00 = A00(this, str);
        if (c49182EuA00 == null) {
            return z;
        }
        try {
            if (c49182EuA00.A01.equals("BOOL")) {
                return c49182EuA00.A02;
            }
            throw new C79383mU("Invalid value type");
        } catch (C79383mU e) {
            this.A00.Cqz(str, e.getMessage());
            return z;
        }
    }
}
