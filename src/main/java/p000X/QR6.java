package p000X;

import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QR6 {
    public QNN A00;
    public InterfaceC55743Rnn A01;
    public InterfaceC55743Rnn A02;
    public EnumC52261PjT A03;
    public UUID A04;
    public UUID A05;

    public static final QR6 A00(QNN qnn, InterfaceC55743Rnn interfaceC55743Rnn, InterfaceC55743Rnn interfaceC55743Rnn2, EnumC52261PjT enumC52261PjT, UUID uuid, UUID uuid2) {
        AbstractC93764aE.A13(uuid, uuid2, interfaceC55743Rnn);
        C24750yX.A0G(interfaceC55743Rnn2, 3);
        QR6 qr6 = new QR6();
        qr6.A05 = uuid;
        qr6.A04 = uuid2;
        qr6.A02 = interfaceC55743Rnn;
        qr6.A01 = interfaceC55743Rnn2;
        qr6.A03 = enumC52261PjT;
        qr6.A00 = qnn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qr6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QR6) {
                QR6 qr6 = (QR6) obj;
                if (!C24750yX.areEqual(this.A05, qr6.A05) || !C24750yX.areEqual(this.A04, qr6.A04) || !C24750yX.areEqual(this.A02, qr6.A02) || !C24750yX.areEqual(this.A01, qr6.A01) || this.A03 != qr6.A03 || !C24750yX.areEqual(this.A00, qr6.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A04, C18N.A06(this.A05))))) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SetLinkResult(txId=");
        sbA0k.append(this.A05);
        sbA0k.append(", rxId=");
        sbA0k.append(this.A04);
        sbA0k.append(", txTransformer=");
        sbA0k.append(this.A02);
        sbA0k.append(", rxTransformer=");
        sbA0k.append(this.A01);
        sbA0k.append(", targetState=");
        sbA0k.append(this.A03);
        sbA0k.append(", rollover=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
