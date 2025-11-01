package p000X;

import com.facebook.messaging.modularsync.models.MessengerMessageReactionModel;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHP implements C44E {
    public static final HHP A00;
    public static final SerialDescriptor A01;

    static {
        HHP hhp = new HHP();
        A00 = hhp;
        C2WO c2woA1J = ECK.A1J("com.facebook.messaging.modularsync.models.MessengerMessageReactionModel", hhp, 4);
        c2woA1J.A00("senderId");
        c2woA1J.A00("emoji");
        c2woA1J.A00("timestampMs");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv, C5IY.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        long jAN4 = 0;
        int i = 0;
        String strAND3 = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (15 != (i & 15)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 15);
                    throw C0RU.createAndThrow();
                }
                MessengerMessageReactionModel messengerMessageReactionModel = new MessengerMessageReactionModel();
                messengerMessageReactionModel.A02 = strAND;
                messengerMessageReactionModel.A03 = strAND2;
                messengerMessageReactionModel.A01 = strAND3;
                messengerMessageReactionModel.A00 = jAN4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return messengerMessageReactionModel;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MessengerMessageReactionModel messengerMessageReactionModel = (MessengerMessageReactionModel) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, messengerMessageReactionModel);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(messengerMessageReactionModel.A02, serialDescriptor, 0);
        oz0ABO.ARA(messengerMessageReactionModel.A03, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(messengerMessageReactionModel.A01, serialDescriptor, 2);
        oz0ABO.AR3(serialDescriptor, 3, messengerMessageReactionModel.A00);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
