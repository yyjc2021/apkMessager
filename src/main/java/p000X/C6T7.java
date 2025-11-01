package p000X;

import java.util.UUID;

/* renamed from: X.6T7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6T7 {
    public InterfaceC187048r6 A00;
    public UUID A01 = null;
    public boolean A02;
    public final InterfaceC162357ib A03;
    public final C6T6 A04;

    public C6T7(InterfaceC162357ib interfaceC162357ib, C6T6 c6t6) {
        this.A03 = interfaceC162357ib;
        this.A04 = c6t6;
    }

    public void A00() {
        InterfaceC187048r6 interfaceC187048r6 = this.A00;
        if (interfaceC187048r6 == null || this.A02) {
            return;
        }
        InterfaceC162357ib interfaceC162357ib = this.A03;
        interfaceC187048r6.A6K(interfaceC162357ib);
        this.A02 = true;
        UUID uuid = this.A01;
        if (uuid == null || uuid.equals(this.A00.DKB())) {
            return;
        }
        interfaceC162357ib.CZz();
    }

    public void A01() {
        InterfaceC187048r6 interfaceC187048r6 = this.A00;
        if (interfaceC187048r6 == null || !this.A02) {
            return;
        }
        interfaceC187048r6.Cot(this.A03);
        this.A01 = this.A00.DKB();
        this.A02 = false;
    }

    public void A02(InterfaceC187048r6 interfaceC187048r6) {
        InterfaceC187048r6 interfaceC187048r62 = this.A00;
        if (interfaceC187048r62 != interfaceC187048r6) {
            if (interfaceC187048r62 != null && this.A02) {
                interfaceC187048r62.Cot(this.A03);
                this.A01 = this.A00.DKB();
                this.A02 = false;
            }
            this.A00 = interfaceC187048r6;
            this.A01 = null;
            if (interfaceC187048r6 != null) {
                if (!this.A02) {
                    interfaceC187048r6.A6K(this.A03);
                    this.A02 = true;
                    if (this.A01 != null) {
                        this.A00.DKB();
                    }
                }
                if (this.A04 == null) {
                    this.A03.CZz();
                }
            }
        }
    }
}
