package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHT implements C44E {
    public static final HHT A00;
    public static final SerialDescriptor A01;

    static {
        HHT hht = new HHT();
        A00 = hht;
        C2WO c2woA1J = ECK.A1J("com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList", hht, 6);
        c2woA1J.A00("audienceList");
        c2woA1J.A00("icon");
        c2woA1J.A00("listName");
        c2woA1J.A01("isCloseFriendsList");
        c2woA1J.A01("iconImage");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = MsgrQuicksnapAudienceList.A06;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c47rArr[1], c5iv, c5iv, C55081RZu.A01, AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = MsgrQuicksnapAudienceList.A06;
        String strA0j = null;
        String strAND = null;
        List list = null;
        String strAND2 = null;
        String strAND3 = null;
        boolean zAMi = false;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (15 != (i & 15)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 15);
                        throw C0RU.createAndThrow();
                    }
                    MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = new MsgrQuicksnapAudienceList();
                    msgrQuicksnapAudienceList.A02 = strAND;
                    msgrQuicksnapAudienceList.A04 = list;
                    msgrQuicksnapAudienceList.A00 = strAND2;
                    msgrQuicksnapAudienceList.A03 = strAND3;
                    if ((i & 16) == 0) {
                        zAMi = false;
                    }
                    msgrQuicksnapAudienceList.A05 = zAMi;
                    if ((i & 32) == 0) {
                        msgrQuicksnapAudienceList.A01 = null;
                    } else {
                        msgrQuicksnapAudienceList.A01 = strA0j;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return msgrQuicksnapAudienceList;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 5);
                    i |= 32;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = (MsgrQuicksnapAudienceList) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, msgrQuicksnapAudienceList);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = MsgrQuicksnapAudienceList.A06;
        oz0ABO.ARA(msgrQuicksnapAudienceList.A02, serialDescriptor, 0);
        oz0ABO.AR6(msgrQuicksnapAudienceList.A04, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(msgrQuicksnapAudienceList.A00, serialDescriptor, 2);
        oz0ABO.ARA(msgrQuicksnapAudienceList.A03, serialDescriptor, 3);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || msgrQuicksnapAudienceList.A05) {
            oz0ABO.AQs(serialDescriptor, 4, msgrQuicksnapAudienceList.A05);
        }
        if (zD7h || msgrQuicksnapAudienceList.A01 != null) {
            oz0ABO.AR5(msgrQuicksnapAudienceList.A01, C5IV.A01, serialDescriptor, 5);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
