package p000X;

import android.graphics.PointF;

/* loaded from: classes8.dex */
public class HTF extends J4C {
    public PointF A00;
    public InterfaceC84623wX A01;
    public C27803D5d A02;
    public EnumC1287164q A03;
    public JZA A04;
    public C53V A05;
    public C2C8 A06;
    public C78303kQ A07;
    public C49272Fd A08;
    public EnumC48592Cb A09;
    public C4ZN A0A;
    public Boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public HTF(HTG htg) {
        super.A00 = ((HTH) htg).A00;
        super.A01 = ((HTH) htg).A01;
        super.A02 = ((HTH) htg).A02;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C24750yX.A0D(interfaceC84623wX);
        this.A01 = interfaceC84623wX;
        this.A07 = htg.A07;
        this.A09 = htg.A09;
        this.A08 = htg.A08;
        this.A0A = htg.A0A;
        this.A06 = htg.A06;
        this.A05 = htg.A05;
        this.A02 = htg.A02;
        this.A04 = htg.A04;
        this.A01 = htg.A01;
        this.A00 = htg.A00;
        this.A0E = htg.A0E;
        this.A0D = htg.A0D;
        this.A03 = htg.A03;
        this.A0B = htg.A0B;
        this.A0C = htg.A0C;
    }

    public static void A00(HTF htf) {
        C2CA c2ca = new C2CA();
        c2ca.A07 = false;
        c2ca.A0A = false;
        htf.A06 = new C2C8(c2ca);
        htf.A0E = true;
    }

    public final void A01(InterfaceC84623wX interfaceC84623wX) {
        if (interfaceC84623wX == null) {
            interfaceC84623wX = ((HTG) C53F.A0P).A01;
        }
        this.A01 = interfaceC84623wX;
    }

    public HTF() {
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C24750yX.A0D(interfaceC84623wX);
        this.A01 = interfaceC84623wX;
    }
}
