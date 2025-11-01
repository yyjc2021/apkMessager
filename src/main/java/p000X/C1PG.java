package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1PG */
/* loaded from: classes2.dex */
public final class C1PG {
    public int A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final InterfaceC90164Io A0C;

    public C1PG(int i) {
    }

    public boolean A00() {
        if (this.A0A) {
            return this.A0B;
        }
        boolean zAcD = ((MobileConfigUnsafeContext) this.A0C).AcD(C1DO.A09, 36319119628319674L);
        this.A0B = zAcD;
        this.A0A = true;
        return zAcD;
    }

    public C1PG() {
        this.A0A = false;
        this.A09 = false;
        this.A07 = false;
        this.A03 = false;
        this.A05 = false;
        this.A02 = false;
        this.A0C = C1CO.A08();
    }
}
