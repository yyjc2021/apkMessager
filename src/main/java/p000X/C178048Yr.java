package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8Yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178048Yr implements InterfaceC22328Ajp {
    public final Message A00;
    public final C8YU A01;
    public final ThreadSummary A02;

    public C178048Yr(Message message, C8YU c8yu, ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 2);
        this.A01 = c8yu;
        this.A00 = message;
        this.A02 = threadSummary;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        Message message = this.A00;
        String str = message.A1f;
        if (str == null && (str = message.A1q) == null) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(786));
        }
        return AbstractC29281Ij.A00(str);
    }

    @Override // p000X.InterfaceC22328Ajp
    public Message Az3() {
        return this.A00;
    }

    @Override // p000X.InterfaceC163767kz
    public Message B38() {
        return this.A00;
    }

    @Override // p000X.InterfaceC163767kz
    public Integer BBN() {
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A03;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        if (!C24750yX.areEqual(interfaceC22329Ajq.getClass(), C178048Yr.class)) {
            return false;
        }
        Message message = this.A00;
        String str = message.A0F().A00;
        Message message2 = ((C178048Yr) interfaceC22329Ajq).A00;
        return C24750yX.areEqual(str, message2.A0F().A00) && C24750yX.areEqual(message.A0L, message2.A0L) && C24750yX.areEqual(message.A0D, message2.A0D) && C24750yX.areEqual(message.A0B, message2.A0B);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A03 == interfaceC22329Ajq.BBO() && C24750yX.areEqual(interfaceC22329Ajq.getClass(), C178048Yr.class) && Auf() == interfaceC22329Ajq.Auf();
    }
}
