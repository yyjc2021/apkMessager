package p000X;

import com.facebook.messaging.model.messages.Message;

/* loaded from: classes6.dex */
public final class DX8 implements InterfaceC21900AcK {
    public Message A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DX8) {
                DX8 dx8 = (DX8) obj;
                if (this.A02 != dx8.A02 || !C24750yX.areEqual(this.A00, dx8.A00) || !C24750yX.areEqual(this.A01, dx8.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A02(1268, this.A02)));
    }
}
