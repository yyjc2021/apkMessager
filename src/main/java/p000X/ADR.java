package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class ADR implements InterfaceC21880Abz {
    public EffectItem A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ADR) {
                ADR adr = (ADR) obj;
                if (!C24750yX.areEqual(this.A00, adr.A00) || this.A01 != adr.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A03(this.A00), this.A01);
    }
}
