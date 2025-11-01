package p000X;

import java.util.UUID;

/* loaded from: classes10.dex */
public final class QR9 {
    public UUID A06 = null;
    public InterfaceC55743Rnn A02 = null;
    public EnumC52261PjT A04 = null;
    public UUID A05 = null;
    public InterfaceC55743Rnn A01 = null;
    public EnumC52261PjT A03 = null;
    public QNN A00 = null;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QR9) {
                QR9 qr9 = (QR9) obj;
                if (!C24750yX.areEqual(this.A06, qr9.A06) || !C24750yX.areEqual(this.A02, qr9.A02) || this.A04 != qr9.A04 || !C24750yX.areEqual(this.A05, qr9.A05) || !C24750yX.areEqual(this.A01, qr9.A01) || this.A03 != qr9.A03 || !C24750yX.areEqual(this.A00, qr9.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((AnonymousClass001.A00(this.A06) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PendingLinkSetupValues(txId=");
        sbA0k.append(this.A06);
        sbA0k.append(", txTransformer=");
        sbA0k.append(this.A02);
        sbA0k.append(", txTargetState=");
        sbA0k.append(this.A04);
        sbA0k.append(", rxId=");
        sbA0k.append(this.A05);
        sbA0k.append(", rxTransformer=");
        sbA0k.append(this.A01);
        sbA0k.append(", rxTargetState=");
        sbA0k.append(this.A03);
        sbA0k.append(", rollover=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
