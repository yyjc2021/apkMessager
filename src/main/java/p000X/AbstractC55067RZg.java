package p000X;

import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.RZg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC55067RZg implements C47R {
    public C47R A00;
    public C47R A01;

    @Override // p000X.C4DL
    public Object deserialize(Decoder decoder) {
        Object objA17;
        C24750yX.A0G(decoder, 0);
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(descriptor);
        Object obj = QCX.A00;
        Object objAN8 = obj;
        Object objAN82 = obj;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(getDescriptor());
            if (iAMp == -1) {
                if (objAN8 == obj) {
                    throw new C79363mS("Element 'key' is missing");
                }
                if (objAN82 == obj) {
                    throw new C79363mS("Element 'value' is missing");
                }
                if (this instanceof C55425Rhf) {
                    objA17 = C18N.A17(objAN8, objAN82);
                } else {
                    C55019RXg c55019RXg = new C55019RXg();
                    c55019RXg.A00 = objAN8;
                    c55019RXg.A01 = objAN82;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA17 = c55019RXg;
                }
                interfaceC56098RvoABN.ARV(descriptor);
                return objA17;
            }
            if (iAMp == 0) {
                objAN8 = interfaceC56098RvoABN.AN8(this.A00, getDescriptor(), 0);
            } else {
                if (iAMp != 1) {
                    throw new C79363mS(AbstractC10760Rg.A0V("Invalid index: ", iAMp));
                }
                objAN82 = interfaceC56098RvoABN.AN8(this.A01, getDescriptor(), 1);
            }
        }
    }

    @Override // p000X.InterfaceC874545e
    public void serialize(Encoder encoder, Object obj) {
        Object key;
        Object value;
        C24750yX.A0G(encoder, 0);
        OZ0 oz0ABO = encoder.ABO(getDescriptor());
        SerialDescriptor descriptor = getDescriptor();
        C47R c47r = this.A00;
        boolean z = this instanceof C55425Rhf;
        if (z) {
            C03R c03r = (C03R) obj;
            C24750yX.A0G(c03r, 0);
            key = c03r.first;
        } else {
            Map.Entry entry = (Map.Entry) obj;
            C24750yX.A0G(entry, 0);
            key = entry.getKey();
        }
        oz0ABO.AR6(key, c47r, descriptor, 0);
        SerialDescriptor descriptor2 = getDescriptor();
        C47R c47r2 = this.A01;
        if (z) {
            C03R c03r2 = (C03R) obj;
            C24750yX.A0G(c03r2, 0);
            value = c03r2.second;
        } else {
            Map.Entry entry2 = (Map.Entry) obj;
            C24750yX.A0G(entry2, 0);
            value = entry2.getValue();
        }
        oz0ABO.AR6(value, c47r2, descriptor2, 1);
        getDescriptor();
        oz0ABO.ARW();
    }
}
