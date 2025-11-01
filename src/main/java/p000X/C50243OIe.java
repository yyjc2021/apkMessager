package p000X;

import com.facebook.pairingmanager.api.BluetoothDeviceState;
import com.facebook.pairingmanager.api.BluetoothPairingType;
import com.facebook.pairingmanager.api.PairingType;
import com.facebook.pairingmanager.api.SimplePairedStateData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIe */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50243OIe implements C44E {
    public static final C50243OIe A00;
    public static final SerialDescriptor A01;

    static {
        C50243OIe c50243OIe = new C50243OIe();
        A00 = c50243OIe;
        C2WO c2woA0p = ECJ.A0p("com.facebook.pairingmanager.api.SimplePairedStateData", c50243OIe, 6);
        c2woA0p.A00("address");
        c2woA0p.A00("pairingType");
        c2woA0p.A00("pairingComplete");
        c2woA0p.A01("grantedDozeExemption");
        c2woA0p.A00("bluetoothPairingType");
        c2woA0p.A00("bluetoothDeviceState");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = SimplePairedStateData.A06;
        C5IV c5iv = C5IV.A01;
        C47R c47r = c47rArr[1];
        C55081RZu c55081RZu = C55081RZu.A01;
        return new C47R[]{c5iv, c47r, c55081RZu, c55081RZu, c47rArr[4], c47rArr[5]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = SimplePairedStateData.A06;
        BluetoothDeviceState bluetoothDeviceState = null;
        String strAND = null;
        PairingType pairingType = null;
        BluetoothPairingType bluetoothPairingType = null;
        boolean zAMi = false;
        int i = 0;
        boolean zAMi2 = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (55 != (i & 55)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 55);
                        throw C0RU.createAndThrow();
                    }
                    SimplePairedStateData simplePairedStateData = new SimplePairedStateData();
                    simplePairedStateData.A03 = strAND;
                    simplePairedStateData.A02 = pairingType;
                    simplePairedStateData.A05 = zAMi2;
                    if ((i & 8) == 0) {
                        simplePairedStateData.A04 = false;
                    } else {
                        simplePairedStateData.A04 = zAMi;
                    }
                    simplePairedStateData.A01 = bluetoothPairingType;
                    simplePairedStateData.A00 = bluetoothDeviceState;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return simplePairedStateData;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    pairingType = (PairingType) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
                    i |= 2;
                    break;
                case 2:
                    zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    bluetoothPairingType = (BluetoothPairingType) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 4);
                    i |= 16;
                    break;
                case 5:
                    bluetoothDeviceState = (BluetoothDeviceState) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 5);
                    i |= 32;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        SimplePairedStateData simplePairedStateData = (SimplePairedStateData) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, simplePairedStateData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = SimplePairedStateData.A06;
        oz0ABO.ARA(simplePairedStateData.A03, serialDescriptor, 0);
        oz0ABO.AR6(simplePairedStateData.A02, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AQs(serialDescriptor, 2, simplePairedStateData.A05);
        if (oz0ABO.D7h() || simplePairedStateData.A04) {
            oz0ABO.AQs(serialDescriptor, 3, simplePairedStateData.A04);
        }
        oz0ABO.AR6(simplePairedStateData.A01, c47rArr[4], serialDescriptor, 4);
        oz0ABO.AR6(simplePairedStateData.A00, c47rArr[5], serialDescriptor, 5);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
