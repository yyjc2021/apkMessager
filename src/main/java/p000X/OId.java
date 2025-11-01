package p000X;

import com.facebook.neko.directinstall.digitalturbine.InstallationProgress;
import com.facebook.neko.directinstall.digitalturbine.InstallationProgressData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OId implements C44E {
    public static final OId A00;
    public static final SerialDescriptor A01;

    static {
        OId oId = new OId();
        A00 = oId;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.InstallationProgressData", oId, 4);
        c2woA0p.A00("data");
        c2woA0p.A00("taskId");
        c2woA0p.A01("value");
        c2woA0p.A01("action");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C50242OIc.A00, C5IV.A01, C55084RZx.A00, OIH.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        InstallationProgress installationProgress = null;
        double dAMo = 0.0d;
        int iAN0 = 0;
        String strAND = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                InstallationProgressData installationProgressData = new InstallationProgressData();
                installationProgressData.A02 = installationProgress;
                installationProgressData.A03 = strAND;
                if ((i & 4) == 0) {
                    installationProgressData.A00 = installationProgress.A00.A00;
                } else {
                    installationProgressData.A00 = dAMo;
                }
                if ((i & 8) == 0) {
                    installationProgressData.A01 = installationProgress.A00.A01;
                } else {
                    installationProgressData.A01 = iAN0;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return installationProgressData;
            }
            if (iAMp == 0) {
                installationProgress = (InstallationProgress) interfaceC56098RvoABN.AN8(C50242OIc.A00, serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                dAMo = interfaceC56098RvoABN.AMo(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 3);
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
        InstallationProgressData installationProgressData = (InstallationProgressData) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, installationProgressData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        InterfaceC874545e interfaceC874545e = C50242OIc.A00;
        InstallationProgress installationProgress = installationProgressData.A02;
        oz0ABO.AR6(installationProgress, interfaceC874545e, serialDescriptor, 0);
        oz0ABO.ARA(installationProgressData.A03, serialDescriptor, zA0Q ? 1 : 0);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || Double.compare(installationProgressData.A00, installationProgress.A00.A00) != 0) {
            oz0ABO.AQv(serialDescriptor, installationProgressData.A00, 2);
        }
        if (zD7h || installationProgressData.A01 != installationProgress.A00.A01) {
            oz0ABO.AR1(serialDescriptor, 3, installationProgressData.A01);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
