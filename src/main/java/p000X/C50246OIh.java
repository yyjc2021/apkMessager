package p000X;

import com.facebook.pairingmanager.api.SimplePairedStateData;
import com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo;
import com.facebook.wearable.companion.connectivity.interfaces.data.DeviceRecord;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* renamed from: X.OIh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50246OIh implements C44E {
    public static final C50246OIh A00;
    public static final /* synthetic */ C2WO A01;

    static {
        C50246OIh c50246OIh = new C50246OIh();
        A00 = c50246OIh;
        C2WO c2woA1J = ECK.A1J("com.facebook.wearable.companion.connectivity.interfaces.data.DeviceRecord", c50246OIh, 9);
        c2woA1J.A00("name");
        c2woA1J.A00("type");
        c2woA1J.A00("userData");
        c2woA1J.A00("pairedStateData");
        c2woA1J.A01("observingPresence");
        c2woA1J.A01("customName");
        c2woA1J.A01("customDeviceInfo");
        c2woA1J.A01("productRegistry");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public C47R[] childSerializers() {
        C47R[] c47rArr = DeviceRecord.A09;
        C5IV c5iv = C5IV.A01;
        OIH oih = OIH.A01;
        return new C47R[]{c5iv, c5iv, oih, AbstractC53297QAy.A00(c47rArr[3]), AbstractC53297QAy.A00(C50243OIe.A00), C55081RZu.A01, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c47rArr[7]), oih};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        C2WO c2wo = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(c2wo);
        C47R[] c47rArr = DeviceRecord.A09;
        CustomDeviceInfo customDeviceInfo = null;
        String strA0j = null;
        SimplePairedStateData simplePairedStateData = null;
        List list = null;
        String strAND = null;
        String strAND2 = null;
        boolean zAMi = false;
        int i = 0;
        int iAN0 = 0;
        int iAN02 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(c2wo);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(c2wo);
                    if (31 != (i & 31)) {
                        AbstractC33497Fqa.A00(c2wo, i, 31);
                        throw C0RU.createAndThrow();
                    }
                    DeviceRecord deviceRecord = new DeviceRecord();
                    deviceRecord.A05 = strAND;
                    deviceRecord.A06 = strAND2;
                    deviceRecord.A01 = iAN02;
                    deviceRecord.A07 = list;
                    deviceRecord.A02 = simplePairedStateData;
                    if ((i & 32) == 0) {
                        deviceRecord.A08 = false;
                    } else {
                        deviceRecord.A08 = zAMi;
                    }
                    if ((i & 64) == 0) {
                        deviceRecord.A04 = null;
                    } else {
                        deviceRecord.A04 = strA0j;
                    }
                    if ((i & 128) == 0) {
                        deviceRecord.A03 = null;
                    } else {
                        deviceRecord.A03 = customDeviceInfo;
                    }
                    if ((i & 256) == 0) {
                        deviceRecord.A00 = 0;
                    } else {
                        deviceRecord.A00 = iAN0;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return deviceRecord;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(c2wo, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND2 = interfaceC56098RvoABN.AND(c2wo, 1);
                    i |= 2;
                    break;
                case 2:
                    iAN02 = interfaceC56098RvoABN.AN0(c2wo, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) interfaceC56098RvoABN.AN6(c47rArr[3], c2wo, 3);
                    i |= 8;
                    break;
                case 4:
                    simplePairedStateData = (SimplePairedStateData) interfaceC56098RvoABN.AN6(C50243OIe.A00, c2wo, 4);
                    i |= 16;
                    break;
                case 5:
                    zAMi = interfaceC56098RvoABN.AMi(c2wo, 5);
                    i |= 32;
                    break;
                case 6:
                    strA0j = ECJ.A0j(C5IV.A01, c2wo, interfaceC56098RvoABN, 6);
                    i |= 64;
                    break;
                case 7:
                    customDeviceInfo = (CustomDeviceInfo) interfaceC56098RvoABN.AN6(c47rArr[7], c2wo, 7);
                    i |= 128;
                    break;
                case 8:
                    iAN0 = interfaceC56098RvoABN.AN0(c2wo, 8);
                    i |= 256;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        DeviceRecord deviceRecord = (DeviceRecord) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, deviceRecord);
        C2WO c2wo = A01;
        OZ0 oz0ABO = encoder.ABO(c2wo);
        C47R[] c47rArr = DeviceRecord.A09;
        oz0ABO.ARA(deviceRecord.A05, c2wo, 0);
        oz0ABO.ARA(deviceRecord.A06, c2wo, zA0Q ? 1 : 0);
        oz0ABO.AR1(c2wo, 2, deviceRecord.A01);
        oz0ABO.AR5(deviceRecord.A07, c47rArr[3], c2wo, 3);
        oz0ABO.AR5(deviceRecord.A02, C50243OIe.A00, c2wo, 4);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || deviceRecord.A08) {
            oz0ABO.AQs(c2wo, 5, deviceRecord.A08);
        }
        if (zD7h || deviceRecord.A04 != null) {
            oz0ABO.AR5(deviceRecord.A04, C5IV.A01, c2wo, 6);
        }
        if (zD7h || deviceRecord.A03 != null) {
            oz0ABO.AR5(deviceRecord.A03, c47rArr[7], c2wo, 7);
        }
        if (zD7h || deviceRecord.A00 != 0) {
            oz0ABO.AR1(c2wo, 8, deviceRecord.A00);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
