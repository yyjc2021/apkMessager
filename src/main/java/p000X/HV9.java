package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msgroauthaccountlinking.MsgrOAuthAccountLinkingActivity;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import com.meta.wearable.warp.core.utils.proto.peerbuildinfo.PeerBuildInfoProtos;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HV9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2128$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HV9(Object obj, int i) {
        super(1);
        this.f2128$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        Object objInvoke;
        BTQ btq;
        C0WC c0wc;
        C48M c48m;
        PeerBuildInfoProtos.DeviceInfo deviceInfo;
        WarpLog.Companion companion;
        String str;
        String str2;
        String strName;
        StringBuilder sbA0n;
        String strA0r;
        switch (this.f2128$t) {
            case 2:
                C03R c03r = (C03R) obj;
                C24750yX.A0G(c03r, 0);
                btq = (BTQ) c03r.first;
                C42892KPr c42892KPr = (C42892KPr) this.A00;
                c0wc = c42892KPr.A0J;
                c48m = c42892KPr.A0N;
                C42892KPr.A01(btq, c0wc, c48m);
                return C0Es.A00;
            case 3:
                AbstractC42362K4q.A03(AbstractC42362K4q.A00(obj), obj, "Switch event: ", ((C42892KPr) this.A00).A06, AnonymousClass001.A0k());
                return C0Es.A00;
            case 4:
                C79433mZ c79433mZ = (C79433mZ) obj;
                C24750yX.A0G(c79433mZ, 0);
                C53919Qis c53919Qis = c79433mZ.error;
                if (c53919Qis.A00 == AbstractC40465JFk.A00(C0RG.A0j)) {
                    WarpLog.Companion.m486w("WARP.ACDCConnection", "Got DataX message overflow error. This is most likely due to an old device build trying to send messages exceeding MTU. Ignoring.", (Throwable) null);
                } else {
                    JUa jUa = (JUa) this.A00;
                    String strA0Z = AnonymousClass001.A0Z(c53919Qis, "DataX error: ", AnonymousClass001.A0k());
                    String message = c79433mZ.getMessage();
                    C08Q c08q = jUa.A09;
                    if (c08q != null) {
                        c08q.invoke(AppLinksDevice.ERROR_MESSAGE_DATAX_ERROR, message, AnonymousClass001.A0K(), strA0Z);
                    }
                }
                return C0Es.A00;
            case 5:
                C24750yX.A0G(obj, 0);
                WarpLog.Companion.m478d("WARP.ACDCDevice", AnonymousClass001.A0Z(obj, "High bandwidth lease updated: ", AnonymousClass001.A0k()));
                if (obj == EnumC39757IuQ.A03) {
                    ((Device) this.A00).A01 = null;
                }
                return C0Es.A00;
            case 6:
                C24750yX.A0G(obj, 0);
                WarpLog.Companion.m478d("WARP.ACDCDevice", AnonymousClass001.A0Z(obj, "Medium bandwidth lease updated: ", AnonymousClass001.A0k()));
                if (obj == EnumC39757IuQ.A03) {
                    ((Device) this.A00).A02 = null;
                }
                return C0Es.A00;
            case 7:
                TypedBuffer typedBuffer = (TypedBuffer) obj;
                C24750yX.A0G(typedBuffer, 0);
                int i = typedBuffer.type;
                if (i == 3) {
                    C40801JTc c40801JTc = (C40801JTc) this.A00;
                    WarpLog.Companion companion2 = WarpLog.Companion;
                    companion2.m478d("WARP.ACDCPeerBuildInfo", "handleDeviceInfoResponse");
                    ByteBuffer byteBuffer = typedBuffer.bytes;
                    if (byteBuffer == null || (deviceInfo = PeerBuildInfoProtos.parseDeviceInfo(byteBuffer)) == null) {
                        C40801JTc.A00(c40801JTc, "[DeviceInfo] Invalid Response", null);
                    } else {
                        companion2.m478d("WARP.ACDCPeerBuildInfo", AnonymousClass001.A0Z(deviceInfo, "Device info parsed: ", AnonymousClass001.A0k()));
                        C46119Lqo c46119Lqo = c40801JTc.A00;
                        String str3 = deviceInfo.socBuildNumber;
                        if (str3 == null || str3.length() <= 0) {
                            str3 = c46119Lqo.A06;
                        }
                        String str4 = deviceInfo.hardwareType;
                        if (str4 == null || str4.length() <= 0) {
                            str4 = c46119Lqo.A04;
                        }
                        UUID uuid = (UUID) c46119Lqo.A01;
                        EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) c46119Lqo.A00;
                        String str5 = c46119Lqo.A03;
                        String str6 = c46119Lqo.A05;
                        Integer num = (Integer) c46119Lqo.A02;
                        C18O.A1K(uuid, 0, enumC39954Ixb);
                        C46119Lqo c46119Lqo2 = new C46119Lqo(enumC39954Ixb, num, str3, str5, str6, str4, uuid);
                        c40801JTc.A00 = c46119Lqo2;
                        Function1 function1 = c40801JTc.A03;
                        if (function1 != null) {
                            function1.invoke(c46119Lqo2);
                        }
                    }
                } else {
                    WarpLog.Companion.m483i("WARP.ACDCPeerBuildInfo", AbstractC10760Rg.A0i("received unknown message ", " and ignored", i));
                }
                return C0Es.A00;
            case 8:
                Throwable th = (Throwable) obj;
                C24750yX.A0G(th, 0);
                C40801JTc.A00((C40801JTc) this.A00, "[DeviceInfo] DataX error", th.getMessage());
                return C0Es.A00;
            case 9:
                TypedBuffer typedBuffer2 = (TypedBuffer) obj;
                C24750yX.A0G(typedBuffer2, 0);
                JUI jui = (JUI) this.A00;
                InterfaceC880948m interfaceC880948m = jui.A05;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                jui.A05 = null;
                if (!jui.A06) {
                    companion = WarpLog.Companion;
                    str = "WARP.SnamServiceLauncher";
                    str2 = "[SNAM] SNAM channel onReceived ignored.";
                    companion.m483i(str, str2);
                    return C0Es.A00;
                }
                WarpLog.Companion companion3 = WarpLog.Companion;
                companion3.m478d("WARP.SnamServiceLauncher", "[SNAM] handleSnamResponse");
                ByteBuffer byteBuffer2 = typedBuffer2.bytes;
                if (byteBuffer2 != null) {
                    int i2 = typedBuffer2.type;
                    if (i2 == 2001) {
                        EnumC39847Ivs appStartResponse = SnAppManagerProtos.parseAppStartResponse(byteBuffer2);
                        strName = appStartResponse.name();
                        companion3.m478d("WARP.SnamServiceLauncher", AbstractC10760Rg.A0Z("[SNAM] Start App Response: ", strName));
                        switch (appStartResponse.ordinal()) {
                            case 0:
                            case 1:
                            case 5:
                            case 10:
                            case 12:
                                String strA0Z2 = AbstractC10760Rg.A0Z("SNAM Start App Error: ", strName);
                                C08Q c08q2 = jui.A03;
                                if (c08q2 != null) {
                                    c08q2.invoke("[SNAM] Responded with error", null, AnonymousClass001.A0K(), strA0Z2);
                                    break;
                                }
                                break;
                            case 2:
                            case 13:
                                Function0 function02 = jui.A02;
                                if (function02 != null) {
                                    function02.invoke();
                                    break;
                                }
                                break;
                            case 3:
                            case 4:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 11:
                            default:
                                C08Q c08q3 = jui.A03;
                                if (c08q3 != null) {
                                    c08q3.invoke("[SNAM] Responded with error", null, false, null);
                                }
                                sbA0n = AnonymousClass001.A0n("SNAM Start App Error: ");
                                JUI.A00(jui, AnonymousClass001.A0e(strName, sbA0n));
                                break;
                        }
                    } else if (i2 == 2003) {
                        EnumC39847Ivs appStopResponse = SnAppManagerProtos.INSTANCE.parseAppStopResponse(byteBuffer2);
                        sbA0n = AnonymousClass001.A0k();
                        sbA0n.append("SNAM Stop App Response: ");
                        strName = appStopResponse.name();
                        JUI.A00(jui, AnonymousClass001.A0e(strName, sbA0n));
                    }
                } else {
                    companion3.m478d("WARP.SnamServiceLauncher", "[SNAM] handleSnamResponse: No bytes found");
                    C08Q c08q4 = jui.A03;
                    if (c08q4 != null) {
                        c08q4.invoke("[SNAM] Responded with error", null, AnonymousClass001.A0K(), "SNAM No bytes");
                    }
                }
                return C0Es.A00;
            case 10:
                Throwable th2 = (Throwable) obj;
                C24750yX.A0G(th2, 0);
                JUI jui2 = (JUI) this.A00;
                InterfaceC880948m interfaceC880948m2 = jui2.A05;
                if (interfaceC880948m2 != null) {
                    interfaceC880948m2.ADv(null);
                }
                jui2.A05 = null;
                if (jui2.A06) {
                    String message2 = th2.getMessage();
                    C08Q c08q5 = jui2.A03;
                    if (c08q5 != null) {
                        c08q5.invoke("[SNAM] DataX error", message2, AnonymousClass001.A0K(), "[SNAM] DataX error");
                    }
                    return C0Es.A00;
                }
                companion = WarpLog.Companion;
                str = "WARP.SnamServiceLauncher";
                str2 = "[SNAM] SNAM channel onError ignored.";
                companion.m483i(str, str2);
                return C0Es.A00;
            case 11:
                String str7 = (String) obj;
                C24750yX.A0G(str7, 0);
                int i3 = 0;
                String str8 = (String) AbstractC12100Xa.A0V(C18O.A0w(str7, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
                String str9 = null;
                if (str8 != null && (strA0r = AbstractC93744aC.A0r(str8)) != null) {
                    while (true) {
                        if (i3 >= strA0r.length()) {
                            str9 = strA0r;
                        } else if (Character.isDigit(strA0r.charAt(i3))) {
                            i3++;
                        }
                    }
                }
                Fragment fragment = (Fragment) this.A00;
                String strValueOf = String.valueOf(str9);
                C24750yX.A0G(strValueOf, 0);
                FbUserSession fbUserSessionA0L = C18P.A0L(fragment);
                FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
                C42282K1n c42282K1n = new C42282K1n(fragment, 1);
                C24750yX.A0G(fbUserSessionA0L, 1);
                Bundle bundle = new Bundle(0);
                C070108y c070108yA02 = fragmentActivityRequireActivity.AXZ().A02(c42282K1n, new C071009j(new C069708t(), C18O.A0M()), "MsgrOAuthAccountLinkingManagerNative");
                Intent intentA0E = C18N.A0E(fragmentActivityRequireActivity, MsgrOAuthAccountLinkingActivity.class);
                intentA0E.putExtra(AbstractC44809L6o.A00(485), strValueOf);
                intentA0E.putExtra("is_app2app_enabled", true);
                intentA0E.putExtra(AbstractC44809L6o.A00(449), true);
                intentA0E.putExtra("send_extra_params_in_login_gql", false);
                intentA0E.putExtra("iab_intent", (Parcelable) null);
                intentA0E.putExtra(AbstractC44809L6o.A00(545), bundle);
                c070108yA02.A02(intentA0E);
                AbstractC165607oQ.A1G(fragment.requireContext(), "Launching linking flow", 0);
                return C0Es.A00;
            case 12:
                return Boolean.valueOf(((Collection) this.A00).contains(obj));
            case 13:
                for (C52508Poa c52508Poa : ((RZK) this.A00).A01) {
                    c52508Poa.A01.DGB(obj, c52508Poa.A00);
                }
                return C0Es.A00;
            case 14:
                return Integer.valueOf(C06B.A00((String) ((C03R) obj).first, (Comparable) this.A00));
            case 15:
                C24750yX.A0G(obj, 0);
                return new C44048Kpk(15, this.A00, obj);
            case 16:
                Object objInvoke2 = obj;
                List list = (List) this.A00;
                if (list.isEmpty()) {
                    return objInvoke2;
                }
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    objInvoke2 = ((Function1) listIterator.previous()).invoke(objInvoke2);
                }
                return objInvoke2;
            case 17:
                C24750yX.A0G(obj, 0);
                return new HVe(7, this.A00, obj);
            case 18:
                C24750yX.A0G(obj, 0);
                HTN htn = (HTN) this.A00;
                synchronized (htn.A01) {
                    objInvoke = htn.A03.AkA().invoke(obj);
                }
                return objInvoke;
            case 19:
                C24750yX.A0G(obj, 0);
                HTN htn2 = (HTN) this.A00;
                synchronized (htn2.A01) {
                    htn2.A03.B9u().invoke(obj);
                }
                return C0Es.A00;
            case 20:
                C24750yX.A0G(obj, 0);
                HTN htn3 = (HTN) this.A00;
                synchronized (htn3.A01) {
                    function0 = (Function0) htn3.A03.BGd().invoke(obj);
                }
                return function0;
            default:
                C03R c03r2 = (C03R) obj;
                C24750yX.A0G(c03r2, 0);
                btq = (BTQ) c03r2.first;
                C42892KPr c42892KPr2 = (C42892KPr) this.A00;
                c0wc = c42892KPr2.A0H;
                c48m = c42892KPr2.A0L;
                C42892KPr.A01(btq, c0wc, c48m);
                return C0Es.A00;
        }
    }
}
