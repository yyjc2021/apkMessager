package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.6Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135136Vj implements InterfaceC22118Ag0 {
    public InterfaceC187048r6 A00;
    public final InterfaceC164577mQ A01;

    public C135136Vj(InterfaceC164577mQ interfaceC164577mQ) {
        this.A01 = interfaceC164577mQ;
    }

    @Override // p000X.InterfaceC22118Ag0
    public void CdS(Message message, int i) {
        InterfaceC187048r6 interfaceC187048r6 = this.A00;
        if (interfaceC187048r6 != null) {
            this.A01.D5T(interfaceC187048r6);
        }
        this.A01.Cfj(message, i);
    }

    @Override // p000X.InterfaceC22118Ag0
    public void D6Z(InterfaceC187048r6 interfaceC187048r6) {
        this.A00 = interfaceC187048r6;
    }
}
