package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHQ implements C44E {
    public static final HHQ A00;
    public static final SerialDescriptor A01;

    static {
        HHQ hhq = new HHQ();
        A00 = hhq;
        C2WO c2woA1J = ECK.A1J("com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive", hhq, 9);
        c2woA1J.A00("creationTimeMs");
        c2woA1J.A00("quicksnapMedia");
        c2woA1J.A00("reactions");
        c2woA1J.A00("audienceName");
        c2woA1J.A00("audienceEmoji");
        c2woA1J.A00("audienceRecipients");
        c2woA1J.A01("publishedStatus");
        c2woA1J.A01("isCloseFriendsList");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = MsgrQuicksnapArchive.A0A;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, C5IY.A01, HHV.A00, c47rArr[3], c5iv, c5iv, c47rArr[6], c47rArr[7], C55081RZu.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = MsgrQuicksnapArchive.A0A;
        FKT fkt = null;
        List list = null;
        List list2 = null;
        String strAND = null;
        String strAND2 = null;
        long jAN4 = 0;
        int i = 0;
        String strAND3 = null;
        MsgrQuicksnapMedia msgrQuicksnapMedia = null;
        boolean zAMi = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (127 != (i & StringTreeSet.OFFSET_BASE_ENCODING)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, StringTreeSet.OFFSET_BASE_ENCODING);
                        throw C0RU.createAndThrow();
                    }
                    MsgrQuicksnapArchive msgrQuicksnapArchive = new MsgrQuicksnapArchive();
                    msgrQuicksnapArchive.A05 = strAND3;
                    msgrQuicksnapArchive.A00 = jAN4;
                    msgrQuicksnapArchive.A02 = msgrQuicksnapMedia;
                    msgrQuicksnapArchive.A07 = list2;
                    msgrQuicksnapArchive.A04 = strAND;
                    msgrQuicksnapArchive.A03 = strAND2;
                    msgrQuicksnapArchive.A06 = list;
                    if ((i & 128) == 0) {
                        fkt = FKT.A03;
                    }
                    msgrQuicksnapArchive.A01 = fkt;
                    if ((i & 256) == 0) {
                        msgrQuicksnapArchive.A08 = false;
                    } else {
                        msgrQuicksnapArchive.A08 = zAMi;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return msgrQuicksnapArchive;
                case 0:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    msgrQuicksnapMedia = (MsgrQuicksnapMedia) interfaceC56098RvoABN.AN8(HHV.A00, serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    list2 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 3);
                    i |= 8;
                    break;
                case 4:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 6);
                    i |= 64;
                    break;
                case 7:
                    fkt = (FKT) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 7);
                    i |= 128;
                    break;
                case 8:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 8);
                    i |= 256;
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
        MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, msgrQuicksnapArchive);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = MsgrQuicksnapArchive.A0A;
        oz0ABO.ARA(msgrQuicksnapArchive.A05, serialDescriptor, 0);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, msgrQuicksnapArchive.A00);
        oz0ABO.AR6(msgrQuicksnapArchive.A02, HHV.A00, serialDescriptor, 2);
        oz0ABO.AR6(msgrQuicksnapArchive.A07, c47rArr[3], serialDescriptor, 3);
        oz0ABO.ARA(msgrQuicksnapArchive.A04, serialDescriptor, 4);
        oz0ABO.ARA(msgrQuicksnapArchive.A03, serialDescriptor, 5);
        oz0ABO.AR6(msgrQuicksnapArchive.A06, c47rArr[6], serialDescriptor, 6);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || msgrQuicksnapArchive.A01 != FKT.A03) {
            oz0ABO.AR6(msgrQuicksnapArchive.A01, c47rArr[7], serialDescriptor, 7);
        }
        if (zD7h || msgrQuicksnapArchive.A08) {
            oz0ABO.AQs(serialDescriptor, 8, msgrQuicksnapArchive.A08);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
