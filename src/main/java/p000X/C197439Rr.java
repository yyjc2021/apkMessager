package p000X;

import com.facebook.messaging.model.messages.GenericAdminMessageInfo;

/* renamed from: X.9Rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197439Rr extends C99J implements InterfaceC22329Ajq {
    public GenericAdminMessageInfo A00;
    public String A01;
    public String A02;

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return AbstractC29281Ij.A00(this.A01);
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A02;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C197439Rr.class)) {
            return false;
        }
        C197439Rr c197439Rr = (C197439Rr) interfaceC22329Ajq;
        return C24750yX.areEqual(this.A02, c197439Rr.A02) && C24750yX.areEqual(this.A00, c197439Rr.A00);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A02 == interfaceC22329Ajq.BBO() && C24750yX.areEqual(interfaceC22329Ajq.getClass(), C197439Rr.class) && AbstractC29281Ij.A00(this.A01) == interfaceC22329Ajq.Auf();
    }
}
