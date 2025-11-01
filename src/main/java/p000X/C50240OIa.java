package p000X;

import com.facebook.neko.directinstall.digitalturbine.DTApplication;
import com.facebook.neko.directinstall.digitalturbine.DTInstallationResponse;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50240OIa implements C44E {
    public static final C50240OIa A00;
    public static final SerialDescriptor A01;

    static {
        C50240OIa c50240OIa = new C50240OIa();
        A00 = c50240OIa;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.DTInstallationResponse", c50240OIa, 2);
        c2woA0p.A00("taskId");
        c2woA0p.A00("data");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01, OIU.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        DTApplication dTApplication = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                DTInstallationResponse dTInstallationResponse = new DTInstallationResponse();
                dTInstallationResponse.A01 = strAND;
                dTInstallationResponse.A00 = dTApplication;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dTInstallationResponse;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                dTApplication = (DTApplication) interfaceC56098RvoABN.AN8(OIU.A00, serialDescriptor, 1);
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
        DTInstallationResponse dTInstallationResponse = (DTInstallationResponse) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, dTInstallationResponse);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(dTInstallationResponse.A01, serialDescriptor, 0);
        oz0ABO.AR6(dTInstallationResponse.A00, OIU.A00, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
