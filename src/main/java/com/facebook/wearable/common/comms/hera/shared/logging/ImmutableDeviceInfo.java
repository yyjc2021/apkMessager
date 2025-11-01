package com.facebook.wearable.common.comms.hera.shared.logging;

import android.os.Build;
import android.util.Log;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.build.BuildConstants;
import com.facebook.wearable.common.comms.rtc.hera.proto.ImmutableDeviceInfoMessage;
import com.mapbox.mapboxsdk.BuildConfig;
import com.meta.common.appcontext.AppContext;
import p000X.AbstractC12590aM;
import p000X.AbstractC51198OmT;
import p000X.AbstractC51238Oo2;
import p000X.AnonymousClass001;
import p000X.C52043PTr;

/* loaded from: classes10.dex */
public final class ImmutableDeviceInfo {
    public static final ImmutableDeviceInfo INSTANCE = new ImmutableDeviceInfo();
    public static final String appBuildNumber;
    public static final String appPackage;
    public static final String appVersion;
    public static final int callEngineVersion = 1;
    public static final String defaultUnknown;
    public static final String deviceId;
    public static final String deviceSerial;
    public static final String deviceType;
    public static final boolean isE2ETest = false;
    public static final String osBuildFlavor;
    public static final String osBuildNum;
    public static final String socVersion = "unknown";

    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    static {
        String serial;
        String strA02;
        String str = XplatRemoteAsset.UNKNOWN;
        String str2 = XplatRemoteAsset.UNKNOWN;
        defaultUnknown = XplatRemoteAsset.UNKNOWN;
        appBuildNumber = String.valueOf(BuildConstants.A01());
        appVersion = BuildConfig.VERSION_NAME;
        appPackage = AppContext.A01().getPackageName();
        String str3 = XplatRemoteAsset.UNKNOWN;
        String strA022 = AbstractC12590aM.A02("ro.boot.board_id");
        if (!strA022.isEmpty()) {
            str3 = strA022;
        }
        deviceId = str3;
        if (AppContext.A01().checkSelfPermission(ImmutableDeviceInfoKt.REQUIRED_PHONE_STATE_PERMISSION) == 0) {
            try {
                serial = Build.getSerial();
                if (serial == null) {
                }
            } catch (SecurityException e) {
                Log.e(ImmutableDeviceInfoKt.TAG, "Failed to get device serial", e);
            }
            deviceSerial = str;
            strA02 = AbstractC12590aM.A02("ro.build.product");
            if (!strA02.isEmpty()) {
                str2 = strA02;
            }
            deviceType = str2;
            osBuildNum = Build.VERSION.INCREMENTAL;
            osBuildFlavor = Build.TYPE;
        }
        serial = XplatRemoteAsset.UNKNOWN;
        String strA023 = AbstractC12590aM.A02("ro.boot.serialno");
        if (!strA023.isEmpty()) {
            serial = strA023;
        }
        str = serial;
        deviceSerial = str;
        strA02 = AbstractC12590aM.A02("ro.build.product");
        if (!strA02.isEmpty()) {
        }
        deviceType = str2;
        osBuildNum = Build.VERSION.INCREMENTAL;
        osBuildFlavor = Build.TYPE;
    }

    public final ImmutableDeviceInfoMessage getMessage() {
        C52043PTr c52043PTrNewBuilder = ImmutableDeviceInfoMessage.newBuilder();
        String str = appBuildNumber;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str).appBuildNumber_ = str;
        String str2 = appVersion;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str2).appVersion_ = str2;
        String str3 = appPackage;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str3).appPackage_ = str3;
        ((ImmutableDeviceInfoMessage) AbstractC51198OmT.A00(c52043PTrNewBuilder)).callEngineVersion_ = callEngineVersion;
        String str4 = deviceId;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str4).deviceId_ = str4;
        String str5 = deviceSerial;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str5).deviceSerial_ = str5;
        String str6 = deviceType;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str6).deviceType_ = str6;
        ((ImmutableDeviceInfoMessage) AbstractC51198OmT.A00(c52043PTrNewBuilder)).isE2ETest_ = isE2ETest;
        String str7 = osBuildNum;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str7).osBuildNum_ = str7;
        String str8 = osBuildFlavor;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str8).osBuildFlavor_ = str8;
        String str9 = socVersion;
        AbstractC51238Oo2.A01(c52043PTrNewBuilder, str9).socVersion_ = str9;
        return (ImmutableDeviceInfoMessage) c52043PTrNewBuilder.A01();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("appBuildNumber: ");
        sbA0k.append(appBuildNumber);
        sbA0k.append(", AppVersion: ");
        sbA0k.append(appVersion);
        sbA0k.append(", appPackaage: ");
        sbA0k.append(appPackage);
        sbA0k.append(", callEngineVersion:");
        sbA0k.append(callEngineVersion);
        sbA0k.append(", deviceId:");
        sbA0k.append(deviceId);
        sbA0k.append(", deviceType:");
        sbA0k.append(deviceType);
        sbA0k.append(", isE2ETest:");
        sbA0k.append(isE2ETest);
        sbA0k.append(", osBuildNum:");
        sbA0k.append(osBuildNum);
        sbA0k.append(", osBuildFlavor: ");
        sbA0k.append(osBuildFlavor);
        sbA0k.append(", socVersion: ");
        sbA0k.append(socVersion);
        sbA0k.append(", wearableDeviceSerial: ");
        return AnonymousClass001.A0e(deviceSerial, sbA0k);
    }
}
