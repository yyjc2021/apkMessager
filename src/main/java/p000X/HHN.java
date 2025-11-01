package p000X;

import com.facebook.messaging.modularsync.models.MessengerContactModel;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHN implements C44E {
    public static final HHN A00;
    public static final SerialDescriptor A01;

    static {
        HHN hhn = new HHN();
        A00 = hhn;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.modularsync.models.MessengerContactModel", hhn, 3);
        c2woA0p.A01("id");
        c2woA0p.A00("name");
        c2woA0p.A00("profilePictureUrl");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (6 != (i & 6)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 6);
                    throw C0RU.createAndThrow();
                }
                MessengerContactModel messengerContactModel = new MessengerContactModel();
                if ((i & 1) == 0) {
                    strAND = "messenger_contact";
                }
                messengerContactModel.A00 = strAND;
                messengerContactModel.A01 = strAND3;
                messengerContactModel.A02 = strAND2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return messengerContactModel;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MessengerContactModel messengerContactModel = (MessengerContactModel) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, messengerContactModel);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        if (oz0ABO.D7h() || !C24750yX.areEqual(messengerContactModel.A00, "messenger_contact")) {
            oz0ABO.ARA(messengerContactModel.A00, serialDescriptor, 0);
        }
        oz0ABO.ARA(messengerContactModel.A01, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(messengerContactModel.A02, serialDescriptor, 2);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
