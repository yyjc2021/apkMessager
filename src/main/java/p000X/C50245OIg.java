package p000X;

import com.facebook.wearable.companion.connectivity.interfaces.data.DeviceIdentifiers;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* renamed from: X.OIg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50245OIg implements C44E {
    public static final C50245OIg A00;
    public static final /* synthetic */ C2WO A01;

    static {
        C50245OIg c50245OIg = new C50245OIg();
        A00 = c50245OIg;
        C2WO c2woA0p = ECJ.A0p("com.facebook.wearable.companion.connectivity.interfaces.data.DeviceIdentifiers", c50245OIg, 4);
        c2woA0p.A00("stableIdentifier");
        c2woA0p.A00("serialNumber");
        c2woA0p.A01("pairingSession");
        c2woA0p.A01("btcAddress");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv, c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        C2WO c2wo = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(c2wo);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        String strAND4 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(c2wo);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(c2wo);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(c2wo, i, 3);
                    throw C0RU.createAndThrow();
                }
                DeviceIdentifiers deviceIdentifiers = new DeviceIdentifiers();
                deviceIdentifiers.A03 = strAND;
                deviceIdentifiers.A02 = strAND4;
                if ((i & 4) == 0) {
                    deviceIdentifiers.A01 = "";
                } else {
                    deviceIdentifiers.A01 = strAND3;
                }
                if ((i & 8) == 0) {
                    deviceIdentifiers.A00 = "";
                } else {
                    deviceIdentifiers.A00 = strAND2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return deviceIdentifiers;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(c2wo, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND4 = interfaceC56098RvoABN.AND(c2wo, 1);
                i |= 2;
            } else if (iAMp == 2) {
                strAND3 = interfaceC56098RvoABN.AND(c2wo, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                strAND2 = interfaceC56098RvoABN.AND(c2wo, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        DeviceIdentifiers deviceIdentifiers = (DeviceIdentifiers) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, deviceIdentifiers);
        C2WO c2wo = A01;
        OZ0 oz0ABO = encoder.ABO(c2wo);
        oz0ABO.ARA(deviceIdentifiers.A03, c2wo, 0);
        oz0ABO.ARA(deviceIdentifiers.A02, c2wo, zA0Q ? 1 : 0);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(deviceIdentifiers.A01, "")) {
            oz0ABO.ARA(deviceIdentifiers.A01, c2wo, 2);
        }
        if (zD7h || !C24750yX.areEqual(deviceIdentifiers.A00, "")) {
            oz0ABO.ARA(deviceIdentifiers.A00, c2wo, 3);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
