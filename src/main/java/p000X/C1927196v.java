package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.96v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1927196v implements InterfaceC22329Ajq {
    public final C152537Bm A00;
    public final boolean A01;
    public final boolean A02;

    public C1927196v(C152537Bm c152537Bm, boolean z, boolean z2) {
        this.A00 = c152537Bm;
        this.A01 = z;
        this.A02 = z2;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return AbstractC165607oQ.A06(this.A00);
    }

    @Override // p000X.InterfaceC163767kz
    public Message B38() {
        return ((InterfaceC163767kz) C18N.A0p(this.A00.A00)).B38();
    }

    @Override // p000X.InterfaceC163767kz
    public Integer BBN() {
        return C0RG.A0C;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A06;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return equals(interfaceC22329Ajq);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A06 == interfaceC22329Ajq.BBO() && AbstractC165607oQ.A06(this.A00) == interfaceC22329Ajq.Auf();
    }

    public boolean equals(Object obj) {
        String strA00 = AbstractC93724aA.A00(430);
        if (this != obj) {
            if (obj == null || !C24750yX.A0T(this, obj)) {
                return false;
            }
            C1927196v c1927196v = (C1927196v) obj;
            if (this.A01 != c1927196v.A01) {
                return false;
            }
            C152537Bm c152537Bm = this.A00;
            C152537Bm c152537Bm2 = c1927196v.A00;
            if (!C24750yX.areEqual(c152537Bm, c152537Bm2)) {
                return false;
            }
            try {
                InterfaceC22328Ajp interfaceC22328Ajp = (InterfaceC22328Ajp) AbstractC93744aC.A0g(c152537Bm.A00, r1.size() - 1);
                C24750yX.A0K(interfaceC22328Ajp, strA00);
                C181488gO c181488gO = (C181488gO) interfaceC22328Ajp;
                if (C2TH.A07(c181488gO.A05)) {
                    InterfaceC22328Ajp interfaceC22328Ajp2 = (InterfaceC22328Ajp) AbstractC93744aC.A0g(c152537Bm2.A00, r1.size() - 1);
                    C24750yX.A0K(interfaceC22328Ajp2, strA00);
                    return c181488gO.equals((C181488gO) interfaceC22328Ajp2);
                }
            } catch (ClassCastException unused) {
            }
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, Boolean.valueOf(this.A01));
    }
}
