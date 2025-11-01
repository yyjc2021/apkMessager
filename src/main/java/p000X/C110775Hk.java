package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.5Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110775Hk {
    public final C110725Hf A00;
    public final C110715He A01;

    public C110775Hk(C110725Hf c110725Hf, C110715He c110715He) {
        this.A01 = c110715He;
        this.A00 = c110725Hf;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0180: INVOKE (r2v0 ?? I:X.5Hf), (r1v0 ?? I:java.lang.Integer), (r3 I:java.lang.String), (r0 I:java.lang.String) VIRTUAL call: X.5Hf.A01(java.lang.Integer, java.lang.String, java.lang.String):void A[MD:(java.lang.Integer, java.lang.String, java.lang.String):void (m)], block:B:55:0x0178 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Context context, ConnectivityManager connectivityManager, Integer num, String str) throws Exception {
        String strA01;
        String str2;
        String str3;
        TelephonyManager telephonyManager;
        try {
            C110725Hf c110725Hf = this.A00;
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
                throw new Exception("No permission to access network state");
            }
            List<Network> listAsList = Arrays.asList(connectivityManager.getAllNetworks());
            if (listAsList.isEmpty()) {
                throw new Exception("No networks found");
            }
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("numberOfNetworks", listAsList.size());
            JSONArray jSONArray = new JSONArray();
            for (Network network : listAsList) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null) {
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    jSONObjectA152.put("type", networkCapabilities.hasTransport(1) ? "wifi" : networkCapabilities.hasTransport(0) ? "cellular" : XplatRemoteAsset.UNKNOWN);
                    String string = network.toString();
                    string.getClass();
                    jSONObjectA152.put("networkID", string);
                    String strGroup = "";
                    if (Build.VERSION.SDK_INT >= 30 && networkCapabilities.getNetworkSpecifier() != null) {
                        Matcher matcher = Pattern.compile("mSubId = (\\d+)").matcher(networkCapabilities.getNetworkSpecifier().toString());
                        if (matcher.find() && matcher.group(1) != null) {
                            strGroup = matcher.group(1);
                            strGroup.getClass();
                        }
                    }
                    jSONObjectA152.put("simID", strGroup);
                    jSONObjectA152.put("hasInternet", networkCapabilities.hasCapability(12));
                    jSONObjectA152.put("trusted", networkCapabilities.hasCapability(14));
                    jSONObjectA152.put("restricted", !networkCapabilities.hasCapability(13));
                    jSONObjectA152.put("validated", networkCapabilities.hasCapability(16));
                    jSONObjectA152.put("suspended", !networkCapabilities.hasCapability(21));
                    try {
                        telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        str2 = "true";
                    } catch (Exception unused) {
                        str2 = "error, exception thrown";
                    }
                    if (telephonyManager != null) {
                        if (!telephonyManager.isDataEnabled()) {
                            str2 = "false";
                        }
                        jSONObjectA152.put("mobileDataSettingEnabled", str2);
                        try {
                            str3 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0 ? "true" : "false";
                        } catch (Exception unused2) {
                            str3 = "error";
                        }
                        jSONObjectA152.put("airplaneModeOn", str3);
                        jSONArray.put(jSONObjectA152);
                    } else {
                        Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
                        declaredMethod.setAccessible(true);
                        Object objInvoke = declaredMethod.invoke(connectivityManager, null);
                        if (objInvoke == null) {
                            str2 = "error, mobile data enabled is null";
                        } else if (AnonymousClass001.A1U(objInvoke)) {
                        }
                        jSONObjectA152.put("mobileDataSettingEnabled", str2);
                        if (Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0) {
                        }
                        jSONObjectA152.put("airplaneModeOn", str3);
                        jSONArray.put(jSONObjectA152);
                    }
                }
            }
            jSONObjectA15.put("deviceNetworks", jSONArray);
            c110725Hf.A01(num, str, jSONObjectA15.toString());
        } catch (Exception e) {
            this.A00.A01(C0RG.A0G, strA01, e.getMessage());
        }
    }

    public void A01(String str, String str2) {
        C110725Hf c110725Hf = this.A00;
        Integer num = C0RG.A09;
        Integer num2 = C0RG.A00;
        c110725Hf.A01(num, str2, str);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("event_location", str);
        C110715He c110715He = this.A01;
        c110715He.A05("headers_operation_overriden", mapA0w);
        c110715He.A00(num2);
    }

    public void A02(String str, String str2, String str3, Throwable th, int i) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("raw_response", str);
        C110715He c110715He = this.A01;
        c110715He.A05(str2, mapA0w);
        if (th == null) {
            this.A00.A01(C0RG.A0N, str3, null);
            return;
        }
        C110725Hf c110725Hf = this.A00;
        Integer num = C0RG.A0Y;
        Integer num2 = C0RG.A00;
        c110725Hf.A02(str3, th.getMessage(), num, String.valueOf(i));
        c110715He.A00(num2);
    }

    public void A03(String str, String str2, Throwable th, int i) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("ping_type", "hping");
        String strA00 = AbstractC76793hO.A00(4);
        String strValueOf = String.valueOf(i);
        mapA0w.put(strA00, strValueOf);
        mapA0w.put("error_message", th != null ? th.getMessage() : null);
        C110715He c110715He = this.A01;
        c110715He.A05(str, mapA0w);
        if (th == null) {
            this.A00.A01(C0RG.A15, str2, str);
            return;
        }
        C110725Hf c110725Hf = this.A00;
        Integer num = C0RG.A1G;
        Integer num2 = C0RG.A00;
        c110725Hf.A02(str2, th.getMessage(), num, strValueOf);
        c110715He.A00(num2);
    }

    public void A04(String str, String str2, Throwable th, boolean z, boolean z2) {
        String message = th != null ? th.getMessage() : null;
        C110725Hf c110725Hf = this.A00;
        Integer num = z ? C0RG.A08 : C0RG.A04;
        Integer num2 = C0RG.A00;
        c110725Hf.A02(str, message, num, str2);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("ping_type", "headwind");
        mapA0w.put("error_message", message);
        mapA0w.put("error_trace", AbstractC059703u.A00(th));
        C110715He c110715He = this.A01;
        c110715He.A05("headwind_program_threw", mapA0w);
        if (z2) {
            c110715He.A00(num2);
        }
    }
}
