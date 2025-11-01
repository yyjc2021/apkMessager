package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;

/* renamed from: X.2hk */
/* loaded from: classes2.dex */
public final class C57422hk {
    public InterfaceC76673fl A00;
    public final C0M4 A01;
    public final Context A02;
    public final C0M4 A03;

    public C57422hk(C45U c45u) {
        Context context = (Context) AbstractC272018e.A08(null, null, 66026);
        this.A02 = context;
        this.A01 = new C27801Bb(context, 131203);
        this.A03 = new C271818c(65824);
        this.A00 = c45u.BBz();
    }

    public CarrierAndSimMccMnc A00() {
        C0M4 c0m4 = this.A01;
        String networkOperator = ((TelephonyManager) c0m4.get()).getNetworkOperator();
        CarrierAndSimMccMnc.MccMncPair mccMncPair = (networkOperator == null || networkOperator.length() <= 3) ? new CarrierAndSimMccMnc.MccMncPair(ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT) : new CarrierAndSimMccMnc.MccMncPair(networkOperator.substring(0, 3), networkOperator.substring(3));
        String simOperator = ((TelephonyManager) c0m4.get()).getSimOperator();
        return new CarrierAndSimMccMnc(mccMncPair, (simOperator == null || simOperator.length() <= 3) ? new CarrierAndSimMccMnc.MccMncPair(ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT) : new CarrierAndSimMccMnc.MccMncPair(simOperator.substring(0, 3), simOperator.substring(3)));
    }

    public String A01() {
        NetworkInfo networkInfoA0A = ((FbNetworkManager) this.A03.get()).A0A();
        return (networkInfoA0A == null || networkInfoA0A.getSubtypeName() == null) ? "" : networkInfoA0A.getSubtypeName();
    }

    public String A02() {
        NetworkInfo networkInfoA0A = ((FbNetworkManager) this.A03.get()).A0A();
        switch (networkInfoA0A != null ? networkInfoA0A.getType() : 8) {
            case 0:
                return "mobile";
            case 1:
                return "wifi";
            case 2:
                return "mobile_mms";
            case 3:
                return "mobile_supl";
            case 4:
                return "mobile_dun";
            case 5:
                return "mobile_hipri";
            case 6:
                return "wimax";
            case 7:
                return AbstractC165597oP.A00(76);
            case 8:
            default:
                return "none";
            case 9:
                return "ethernet";
        }
    }
}
