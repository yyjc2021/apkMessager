package p000X;

import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* renamed from: X.OIf */
/* loaded from: classes9.dex */
public final class C50244OIf implements C44E {
    public static final C50244OIf A00;
    public static final /* synthetic */ C2WO A01;

    static {
        C50244OIf c50244OIf = new C50244OIf();
        A00 = c50244OIf;
        C2WO c2woA0p = ECJ.A0p("com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo.WiredDevice", c50244OIf, 5);
        c2woA0p.A00("address");
        c2woA0p.A00(TraceFieldType.Port);
        c2woA0p.A01("blePort");
        c2woA0p.A01("btcPort");
        c2woA0p.A01("wifiPort");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        OIH oih = OIH.A01;
        return new C47R[]{c5iv, oih, oih, oih, oih};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        C2WO c2wo = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(c2wo);
        String strAND = null;
        int iAN0 = 0;
        int iAN02 = 0;
        int iAN03 = 0;
        int iAN04 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(c2wo);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(c2wo);
                Parcelable.Creator creator = CustomDeviceInfo.WiredDevice.CREATOR;
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(c2wo, i, 3);
                    throw C0RU.createAndThrow();
                }
                CustomDeviceInfo.WiredDevice wiredDevice = new CustomDeviceInfo.WiredDevice();
                wiredDevice.A04 = strAND;
                wiredDevice.A02 = iAN04;
                if ((i & 4) == 0) {
                    wiredDevice.A00 = 0;
                } else {
                    wiredDevice.A00 = iAN03;
                }
                if ((i & 8) == 0) {
                    wiredDevice.A01 = 0;
                } else {
                    wiredDevice.A01 = iAN0;
                }
                if ((i & 16) == 0) {
                    wiredDevice.A03 = 0;
                } else {
                    wiredDevice.A03 = iAN02;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return wiredDevice;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(c2wo, 0);
                i |= 1;
            } else if (iAMp == 1) {
                iAN04 = interfaceC56098RvoABN.AN0(c2wo, 1);
                i |= 2;
            } else if (iAMp == 2) {
                iAN03 = interfaceC56098RvoABN.AN0(c2wo, 2);
                i |= 4;
            } else if (iAMp == 3) {
                iAN0 = interfaceC56098RvoABN.AN0(c2wo, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                iAN02 = interfaceC56098RvoABN.AN0(c2wo, 4);
                i |= 16;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        CustomDeviceInfo.WiredDevice wiredDevice = (CustomDeviceInfo.WiredDevice) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, wiredDevice);
        C2WO c2wo = A01;
        OZ0 oz0ABO = encoder.ABO(c2wo);
        Parcelable.Creator creator = CustomDeviceInfo.WiredDevice.CREATOR;
        oz0ABO.ARA(wiredDevice.A04, c2wo, 0);
        oz0ABO.AR1(c2wo, zA0Q ? 1 : 0, wiredDevice.A02);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || wiredDevice.A00 != 0) {
            oz0ABO.AR1(c2wo, 2, wiredDevice.A00);
        }
        if (zD7h || wiredDevice.A01 != 0) {
            oz0ABO.AR1(c2wo, 3, wiredDevice.A01);
        }
        if (zD7h || wiredDevice.A03 != 0) {
            oz0ABO.AR1(c2wo, 4, wiredDevice.A03);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
