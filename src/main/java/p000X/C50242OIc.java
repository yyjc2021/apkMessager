package p000X;

import com.facebook.neko.directinstall.digitalturbine.AIDLInstallationProgress;
import com.facebook.neko.directinstall.digitalturbine.DTApplication;
import com.facebook.neko.directinstall.digitalturbine.InstallationProgress;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50242OIc implements C44E {
    public static final C50242OIc A00;
    public static final SerialDescriptor A01;

    static {
        C50242OIc c50242OIc = new C50242OIc();
        A00 = c50242OIc;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.InstallationProgress", c50242OIc, 2);
        c2woA0p.A00("progress");
        c2woA0p.A00("application");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{OIT.A00, OIU.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        AIDLInstallationProgress aIDLInstallationProgress = null;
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
                InstallationProgress installationProgress = new InstallationProgress();
                installationProgress.A00 = aIDLInstallationProgress;
                installationProgress.A01 = dTApplication;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return installationProgress;
            }
            if (iAMp == 0) {
                aIDLInstallationProgress = (AIDLInstallationProgress) interfaceC56098RvoABN.AN8(OIT.A00, serialDescriptor, 0);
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
        InstallationProgress installationProgress = (InstallationProgress) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, installationProgress);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(installationProgress.A00, OIT.A00, serialDescriptor, 0);
        oz0ABO.AR6(installationProgress.A01, OIU.A00, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
