package p000X;

import com.facebook.neko.directinstall.digitalturbine.DTInstallationError;
import com.facebook.neko.directinstall.digitalturbine.DTInstallationErrorResponse;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIZ implements C44E {
    public static final OIZ A00;
    public static final SerialDescriptor A01;

    static {
        OIZ oiz = new OIZ();
        A00 = oiz;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.DTInstallationErrorResponse", oiz, 2);
        c2woA0p.A00("data");
        c2woA0p.A01("taskId");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{OIY.A00, AbstractC53297QAy.A00(C5IV.A01)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        DTInstallationError dTInstallationError = null;
        String strA0k = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                DTInstallationErrorResponse dTInstallationErrorResponse = new DTInstallationErrorResponse();
                dTInstallationErrorResponse.A00 = dTInstallationError;
                if ((i & 2) != 0) {
                    dTInstallationErrorResponse.A01 = strA0k;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dTInstallationErrorResponse;
            }
            if (iAMp == 0) {
                dTInstallationError = (DTInstallationError) interfaceC56098RvoABN.AN8(OIY.A00, serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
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
        DTInstallationErrorResponse dTInstallationErrorResponse = (DTInstallationErrorResponse) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, dTInstallationErrorResponse);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(dTInstallationErrorResponse.A00, OIY.A00, serialDescriptor, 0);
        if (oz0ABO.D7h() || dTInstallationErrorResponse.A01 != null) {
            oz0ABO.AR5(dTInstallationErrorResponse.A01, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
