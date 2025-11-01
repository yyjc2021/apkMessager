package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.List;

/* loaded from: classes5.dex */
public final class AEC implements InterfaceC22328Ajp {
    public final C181488gO A00;
    public final List A01;
    public final boolean A02;

    public AEC(C181488gO c181488gO, List list, boolean z) {
        this.A00 = c181488gO;
        this.A01 = list;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return this.A00.Auf();
    }

    @Override // p000X.InterfaceC22328Ajp
    public Message Az3() {
        Message message = this.A00.A03;
        C24750yX.A0B(message);
        return message;
    }

    @Override // p000X.InterfaceC163767kz
    public Message B38() {
        return this.A00.A03;
    }

    @Override // p000X.InterfaceC163767kz
    public Integer BBN() {
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0L;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), AEC.class)) {
            return false;
        }
        AEC aec = (AEC) interfaceC22329Ajq;
        C181488gO c181488gO = this.A00;
        int i = c181488gO.A00;
        C181488gO c181488gO2 = aec.A00;
        if (i != c181488gO2.A00 || !C24750yX.areEqual(this.A01, aec.A01) || this.A02 != aec.A02) {
            return false;
        }
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        String strA13 = AbstractC93734aB.A13(message);
        Message message2 = c181488gO2.A03;
        C24750yX.A0B(message2);
        if (!C24750yX.areEqual(strA13, AbstractC93734aB.A13(message2))) {
            return false;
        }
        C24750yX.A0B(message);
        return C24750yX.areEqual(message.A0D, message2.A0D);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0L == interfaceC22329Ajq.BBO() && C24750yX.areEqual(interfaceC22329Ajq.getClass(), AEC.class) && this.A00.Auf() == interfaceC22329Ajq.Auf();
    }
}
