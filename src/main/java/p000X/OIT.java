package p000X;

import com.facebook.neko.directinstall.digitalturbine.AIDLInstallationProgress;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIT implements C44E {
    public static final OIT A00;
    public static final SerialDescriptor A01;

    static {
        OIT oit = new OIT();
        A00 = oit;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.AIDLInstallationProgress", oit, 3);
        c2woA0p.A00("value");
        c2woA0p.A00("action");
        c2woA0p.A01("status");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C55084RZx c55084RZx = C55084RZx.A00;
        OIH oih = OIH.A01;
        return new C47R[]{c55084RZx, oih, oih};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        double dAMo = 0.0d;
        int i = 0;
        int iAN0 = 0;
        int iAN02 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                AIDLInstallationProgress aIDLInstallationProgress = new AIDLInstallationProgress();
                aIDLInstallationProgress.A00 = dAMo;
                aIDLInstallationProgress.A01 = iAN02;
                if ((i & 4) != 0) {
                    aIDLInstallationProgress.A02 = iAN0;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return aIDLInstallationProgress;
            }
            if (iAMp == 0) {
                dAMo = interfaceC56098RvoABN.AMo(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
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
        AIDLInstallationProgress aIDLInstallationProgress = (AIDLInstallationProgress) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, aIDLInstallationProgress);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AQv(serialDescriptor, aIDLInstallationProgress.A00, 0);
        oz0ABO.AR1(serialDescriptor, zA0Q ? 1 : 0, aIDLInstallationProgress.A01);
        if (oz0ABO.D7h() || aIDLInstallationProgress.A02 != 0) {
            oz0ABO.AR1(serialDescriptor, 2, aIDLInstallationProgress.A02);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
