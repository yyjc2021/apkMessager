package p000X;

import android.net.Uri;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHU implements C44E {
    public static final HHU A00;
    public static final SerialDescriptor A01;

    static {
        HHU hhu = new HHU();
        A00 = hhu;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo", hhu, 6);
        c2woA0p.A00("clientMutationId");
        c2woA0p.A00("caption");
        c2woA0p.A00("creationMediaId");
        c2woA0p.A00("audienceListId");
        c2woA0p.A01("localFileUri");
        c2woA0p.A01("archive");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv, c5iv, AbstractC53297QAy.A00(C55071RZk.A00), AbstractC53297QAy.A00(HHQ.A00)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        String strAND4 = null;
        Uri uri = null;
        MsgrQuicksnapArchive msgrQuicksnapArchive = null;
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
                    MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo = new MsgrQuicksnapCreationInfo();
                    msgrQuicksnapCreationInfo.A04 = strAND;
                    msgrQuicksnapCreationInfo.A03 = strAND2;
                    msgrQuicksnapCreationInfo.A05 = strAND3;
                    msgrQuicksnapCreationInfo.A02 = strAND4;
                    if ((i & 16) == 0) {
                        msgrQuicksnapCreationInfo.A00 = null;
                    } else {
                        msgrQuicksnapCreationInfo.A00 = uri;
                    }
                    if ((i & 32) == 0) {
                        msgrQuicksnapCreationInfo.A01 = null;
                    } else {
                        msgrQuicksnapCreationInfo.A01 = msgrQuicksnapArchive;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return msgrQuicksnapCreationInfo;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strAND4 = interfaceC56098RvoABN.AND(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    uri = (Uri) interfaceC56098RvoABN.AN6(C55071RZk.A00, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    msgrQuicksnapArchive = (MsgrQuicksnapArchive) interfaceC56098RvoABN.AN6(HHQ.A00, serialDescriptor, 5);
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
        MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo = (MsgrQuicksnapCreationInfo) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, msgrQuicksnapCreationInfo);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(msgrQuicksnapCreationInfo.A04, serialDescriptor, 0);
        oz0ABO.ARA(msgrQuicksnapCreationInfo.A03, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(msgrQuicksnapCreationInfo.A05, serialDescriptor, 2);
        oz0ABO.ARA(msgrQuicksnapCreationInfo.A02, serialDescriptor, 3);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || msgrQuicksnapCreationInfo.A00 != null) {
            oz0ABO.AR5(msgrQuicksnapCreationInfo.A00, C55071RZk.A00, serialDescriptor, 4);
        }
        if (zD7h || msgrQuicksnapCreationInfo.A01 != null) {
            oz0ABO.AR5(msgrQuicksnapCreationInfo.A01, HHQ.A00, serialDescriptor, 5);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
