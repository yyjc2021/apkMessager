package p000X;

import android.net.Uri;
import com.facebook.presence.api.model.GIFMetadata;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes7.dex */
public final class HH2 implements C47R {
    public static final HH2 A00 = new HH2();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A00("GIFMetadata", HLA.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        Uri uriA0H = null;
        int iAN0 = 0;
        int iAN02 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                if (uriA0H == null) {
                    throw new C79363mS("Missing field");
                }
                GIFMetadata gIFMetadata = new GIFMetadata(uriA0H, iAN0, iAN02);
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return gIFMetadata;
            }
            if (iAMp == 0) {
                uriA0H = AbstractC93734aB.A0H(interfaceC56098RvoABN.AND(serialDescriptor, 0));
            } else if (iAMp == 1) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 1);
            } else {
                if (iAMp != 2) {
                    throw new C79363mS(AbstractC10760Rg.A0V("Unexpected index ", iAMp));
                }
                iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        GIFMetadata gIFMetadata = (GIFMetadata) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, gIFMetadata);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(C24750yX.A03(gIFMetadata.A02), serialDescriptor, 0);
        oz0ABO.AR1(serialDescriptor, zA0Q ? 1 : 0, gIFMetadata.A01);
        oz0ABO.AR1(serialDescriptor, 2, gIFMetadata.A00);
        oz0ABO.ARW();
    }
}
