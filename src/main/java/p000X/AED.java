package p000X;

import com.facebook.messaging.model.messages.Message;

/* loaded from: classes5.dex */
public final class AED implements InterfaceC22329Ajq {
    public long A00;
    public Message A01;

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC163767kz
    public Message B38() {
        return this.A01;
    }

    @Override // p000X.InterfaceC163767kz
    public Integer BBN() {
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A07;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), AED.class)) {
            return false;
        }
        String strA13 = AbstractC93734aB.A13(this.A01);
        String strA132 = AbstractC93734aB.A13(((AED) interfaceC22329Ajq).A01);
        if (strA13 == null) {
            return strA132 == null;
        }
        if (strA132 != null) {
            return AbstractC18130li.A0V(strA13, strA132, false);
        }
        return false;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A07 == interfaceC22329Ajq.BBO() && C24750yX.areEqual(interfaceC22329Ajq.getClass(), AED.class) && this.A00 == ((AED) interfaceC22329Ajq).A00;
    }
}
