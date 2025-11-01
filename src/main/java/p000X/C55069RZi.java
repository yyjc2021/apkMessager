package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55069RZi implements C47R {
    public C47R A00;
    public SerialDescriptor A01;

    @Override // p000X.C4DL
    public Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        if (decoder.AN5()) {
            return decoder.AN9(this.A00);
        }
        return null;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && C24750yX.areEqual(this.A00, ((C55069RZi) obj).A00));
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return this.A01;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.InterfaceC874545e
    public void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        if (obj != null) {
            encoder.AR7(obj, this.A00);
        } else {
            encoder.AR4();
        }
    }
}
