package p000X;

import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Ke6 */
/* loaded from: classes8.dex */
public final class C43358Ke6 extends C0L1 implements C08Q {

    /* renamed from: $t */
    public final int f2538$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C43358Ke6(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2538$t = i;
        switch (i) {
            case 0:
                cls = Device.class;
                str = "onServiceLauncherError(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 4;
                str2 = "onServiceLauncherError";
                break;
            case 1:
                cls = Device.class;
                str = "onConnectionError(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 4;
                str2 = "onConnectionError";
                break;
            case 2:
                cls = Transport.class;
                str = "onDeviceRemoteAvailability(IZLcom/meta/wearable/warp/core/api/transport/acdc/Device;Lcom/meta/wearable/acdc/sdk/api/LinkState;)V";
                i2 = 0;
                i3 = 4;
                str2 = "onDeviceRemoteAvailability";
                break;
            case 3:
                cls = C42036JuI.class;
                str = "sendAndHandlePaidPing(Llibraries/zero/zbd/DetectionMethod;ILlibraries/zero/zbd/ZeroBalanceDetectionLogger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 4;
                str2 = "sendAndHandlePaidPing";
                break;
            default:
                cls = C42036JuI.class;
                str = "sendAndHandlePings(Llibraries/zero/zbd/DetectionMethod;ILlibraries/zero/zbd/ZeroBalanceDetectionLogger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 4;
                str2 = "sendAndHandlePings";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0109  */
    @Override // p000X.C08Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        String str2;
        boolean zA1U;
        String str3;
        Device device;
        Integer numValueOf;
        switch (this.f2538$t) {
            case 0:
                str = (String) obj;
                str2 = (String) obj2;
                zA1U = AnonymousClass001.A1U(obj3);
                str3 = (String) obj4;
                device = (Device) AbstractC22356AkH.A0o(str, this);
                if (device.A05 != null) {
                    if (zA1U) {
                        Device.A0D(device, str, str2);
                    } else {
                        if (str3 == null) {
                            str3 = "No retry reason";
                        }
                        WarpLog.Companion.m481e("WARP.ACDCDevice", AbstractC10760Rg.A12(str, ": ", str2, ". Retrying: ", str3), new String[0]);
                        Device.A0D(device, str, str2);
                        Device.A0B(device, str3);
                    }
                }
                return C0Es.A00;
            case 1:
                str = (String) obj;
                str2 = (String) obj2;
                zA1U = AnonymousClass001.A1U(obj3);
                str3 = (String) obj4;
                device = (Device) AbstractC22356AkH.A0o(str, this);
                if (zA1U) {
                }
                return C0Es.A00;
            case 2:
                int iA01 = AnonymousClass001.A01(obj);
                Boolean bool = (Boolean) obj2;
                boolean zBooleanValue = bool.booleanValue();
                EnumC39827IvY enumC39827IvY = (EnumC39827IvY) obj4;
                C24750yX.A0J(obj3, enumC39827IvY);
                Transport transport = (Transport) this.receiver;
                Map map = transport.A08;
                synchronized (map) {
                    if (zBooleanValue) {
                        WarpLog.Companion companion = WarpLog.Companion;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Device with remote node id ");
                        sbA0k.append(iA01);
                        companion.m478d("WARP.ACDCTransport", AnonymousClass001.A0Z(enumC39827IvY, " available in ", sbA0k));
                        numValueOf = Integer.valueOf(iA01);
                        map.put(numValueOf, obj3);
                    } else {
                        WarpLog.Companion.m478d("WARP.ACDCTransport", AbstractC10760Rg.A0i("Device with remote node id ", " disconnected", iA01));
                        numValueOf = Integer.valueOf(iA01);
                        map.remove(numValueOf);
                    }
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Remote availability changed: remoteNodeId=");
                sbA0k2.append(iA01);
                sbA0k2.append(AbstractC50862Ofx.A00(136));
                sbA0k2.append(zBooleanValue);
                Transport.A06(transport, AnonymousClass001.A0Z(enumC39827IvY, ", linkState=", sbA0k2));
                Function3 function3 = transport.A01;
                if (function3 == null) {
                    C24750yX.A0O("onRemoteAvailability");
                    throw C0RU.createAndThrow();
                }
                int iOrdinal = enumC39827IvY.ordinal();
                function3.invoke(numValueOf, bool, iOrdinal != 4 ? iOrdinal != 5 ? EnumC39789Iuw.A03 : EnumC39789Iuw.A04 : EnumC39789Iuw.A02);
                return C0Es.A00;
            case 3:
                return C42036JuI.A06((C40944JYz) obj3, (InterfaceC09350Kg) obj4, (EnumC680438g) obj, (C42036JuI) this.receiver, AnonymousClass001.A01(obj2));
            default:
                return C42036JuI.A07((C40944JYz) obj3, (InterfaceC09350Kg) obj4, (EnumC680438g) obj, (C42036JuI) this.receiver, AnonymousClass001.A01(obj2));
        }
    }
}
