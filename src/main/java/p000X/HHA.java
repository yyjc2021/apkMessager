package p000X;

import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHA implements C44E {
    public static final HHA A00;
    public static final SerialDescriptor A01;

    static {
        HHA hha = new HHA();
        A00 = hha;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.aibot.botpicker.ugcbot.logging.UgcAiBotPickerLogger.CapabilityLoggingData", hha, 2);
        c2woA0p.A00("name");
        c2woA0p.A00("isEnabled");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01, C55081RZu.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        boolean zAMi = false;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                C23909BQm c23909BQm = new C23909BQm();
                c23909BQm.A00 = strAND;
                c23909BQm.A01 = zAMi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23909BQm;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 1);
                i |= 2;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C23909BQm c23909BQm = (C23909BQm) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c23909BQm);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(c23909BQm.A00, serialDescriptor, 0);
        oz0ABO.AQs(serialDescriptor, zA0Q ? 1 : 0, c23909BQm.A01);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
