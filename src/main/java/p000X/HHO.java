package p000X;

import com.facebook.messaging.modularsync.models.MessengerMessageModel;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHO implements C44E {
    public static final HHO A00;
    public static final SerialDescriptor A01;

    static {
        HHO hho = new HHO();
        A00 = hho;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.modularsync.models.MessengerMessageModel", hho, 6);
        c2woA0p.A01("id");
        c2woA0p.A00("threadKey");
        c2woA0p.A00("senderId");
        c2woA0p.A00("text");
        c2woA0p.A00("timestampMs");
        c2woA0p.A01("reactions");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = MessengerMessageModel.A06;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv, c5iv, C5IY.A01, c47rArr[5]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = MessengerMessageModel.A06;
        String strAND = null;
        String strAND2 = null;
        List list = null;
        long jAN4 = 0;
        int i = 0;
        String strAND3 = null;
        String strAND4 = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (30 != (i & 30)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 30);
                        throw C0RU.createAndThrow();
                    }
                    MessengerMessageModel messengerMessageModel = new MessengerMessageModel();
                    if ((i & 1) == 0) {
                        strAND = "messenger_message";
                    }
                    messengerMessageModel.A01 = strAND;
                    messengerMessageModel.A04 = strAND3;
                    messengerMessageModel.A02 = strAND4;
                    messengerMessageModel.A03 = strAND2;
                    messengerMessageModel.A00 = jAN4;
                    if ((i & 32) == 0) {
                        list = C17700kr.A00;
                    }
                    messengerMessageModel.A05 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return messengerMessageModel;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND4 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 5);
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
        MessengerMessageModel messengerMessageModel = (MessengerMessageModel) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, messengerMessageModel);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = MessengerMessageModel.A06;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(messengerMessageModel.A01, "messenger_message")) {
            oz0ABO.ARA(messengerMessageModel.A01, serialDescriptor, 0);
        }
        oz0ABO.ARA(messengerMessageModel.A04, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(messengerMessageModel.A02, serialDescriptor, 2);
        oz0ABO.ARA(messengerMessageModel.A03, serialDescriptor, 3);
        oz0ABO.AR3(serialDescriptor, 4, messengerMessageModel.A00);
        if (zD7h || !C24750yX.areEqual(messengerMessageModel.A05, C17700kr.A00)) {
            oz0ABO.AR6(messengerMessageModel.A05, c47rArr[5], serialDescriptor, 5);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
