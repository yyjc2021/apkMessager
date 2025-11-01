package p000X;

import com.facebook.presence.note.models.MentionData;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes7.dex */
public final class HH3 implements C47R {
    public static final HH3 A00 = new HH3();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A00("MentionData", HLB.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        int iAN0 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                if (strAND == null || strAND2 == null) {
                    throw new C79363mS("Missing field");
                }
                MentionData mentionData = new MentionData(strAND, strAND2, iAN0);
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return mentionData;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
            } else if (iAMp == 1) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
            } else {
                if (iAMp != 2) {
                    throw new C79363mS(AbstractC10760Rg.A0V("Unexpected index ", iAMp));
                }
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MentionData mentionData = (MentionData) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, mentionData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(mentionData.A04, serialDescriptor, 0);
        oz0ABO.ARA(mentionData.A03, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR1(serialDescriptor, 2, mentionData.A00);
        oz0ABO.ARW();
    }
}
