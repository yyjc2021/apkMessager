package p000X;

import com.facebook.neko.directinstall.digitalturbine.DTApplication;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIU implements C44E {
    public static final OIU A00;
    public static final SerialDescriptor A01;

    static {
        OIU oiu = new OIU();
        A00 = oiu;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.DTApplication", oiu, 1);
        c2woA0p.A00("packageName");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                DTApplication dTApplication = new DTApplication();
                dTApplication.A00 = strAND;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dTApplication;
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
            i = 1;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        DTApplication dTApplication = (DTApplication) obj;
        C24750yX.A0I(encoder, dTApplication);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(dTApplication.A00, serialDescriptor, 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
