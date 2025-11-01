package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55068RZh implements C47R {
    public C47R A00;
    public C47R A01;
    public C47R A02;
    public SerialDescriptor A03;

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(this.A03);
        Object obj = QCX.A00;
        Object objAN8 = obj;
        Object objAN82 = obj;
        Object objAN83 = obj;
        while (true) {
            SerialDescriptor serialDescriptor = this.A03;
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (objAN8 == obj) {
                    throw new C79363mS("Element 'first' is missing");
                }
                if (objAN82 == obj) {
                    throw new C79363mS("Element 'second' is missing");
                }
                if (objAN83 != obj) {
                    return new C0MK(objAN8, objAN82, objAN83);
                }
                throw new C79363mS("Element 'third' is missing");
            }
            if (iAMp == 0) {
                objAN8 = interfaceC56098RvoABN.AN8(this.A00, serialDescriptor, 0);
            } else if (iAMp == 1) {
                objAN82 = interfaceC56098RvoABN.AN8(this.A01, serialDescriptor, 1);
            } else {
                if (iAMp != 2) {
                    throw new C79363mS(AbstractC10760Rg.A0V("Unexpected index ", iAMp));
                }
                objAN83 = interfaceC56098RvoABN.AN8(this.A02, serialDescriptor, 2);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return this.A03;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C0MK c0mk = (C0MK) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c0mk);
        SerialDescriptor serialDescriptor = this.A03;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(c0mk.first, this.A00, serialDescriptor, 0);
        oz0ABO.AR6(c0mk.second, this.A01, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR6(c0mk.third, this.A02, serialDescriptor, 2);
        oz0ABO.ARW();
    }
}
