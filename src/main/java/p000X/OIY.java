package p000X;

import com.facebook.neko.directinstall.digitalturbine.DTApplication;
import com.facebook.neko.directinstall.digitalturbine.DTInstallationError;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIY implements C44E {
    public static final OIY A00;
    public static final SerialDescriptor A01;

    static {
        OIY oiy = new OIY();
        A00 = oiy;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.DTInstallationError", oiy, 3);
        c2woA0p.A00("code");
        c2woA0p.A00("message");
        c2woA0p.A01("application");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{OIH.A01, C5IV.A01, AbstractC53297QAy.A00(OIU.A00)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        DTApplication dTApplication = null;
        int iAN0 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                DTInstallationError dTInstallationError = new DTInstallationError();
                dTInstallationError.A00 = iAN0;
                dTInstallationError.A02 = strAND;
                if ((i & 4) != 0) {
                    dTInstallationError.A01 = dTApplication;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dTInstallationError;
            }
            if (iAMp == 0) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                dTApplication = (DTApplication) interfaceC56098RvoABN.AN6(OIU.A00, serialDescriptor, 2);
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
        DTInstallationError dTInstallationError = (DTInstallationError) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, dTInstallationError);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR1(serialDescriptor, 0, dTInstallationError.A00);
        oz0ABO.ARA(dTInstallationError.A02, serialDescriptor, zA0Q ? 1 : 0);
        if (oz0ABO.D7h() || dTInstallationError.A01 != null) {
            oz0ABO.AR5(dTInstallationError.A01, OIU.A00, serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
