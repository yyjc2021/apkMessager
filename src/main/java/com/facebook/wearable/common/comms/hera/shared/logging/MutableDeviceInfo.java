package com.facebook.wearable.common.comms.hera.shared.logging;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;
import com.facebook.wearable.common.comms.rtc.hera.proto.MutableDeviceInfoMessage;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.meta.common.appcontext.AppContext;
import p000X.AbstractC51198OmT;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C52050PTy;
import p000X.EnumC52262PjU;

/* loaded from: classes10.dex */
public final class MutableDeviceInfo {
    public static String arciSessionId = "unknown";
    public static String callDeviceState = "unknown";
    public static String connectionType = "unknown";
    public static final MutableDeviceInfo INSTANCE = new MutableDeviceInfo();
    public static EnumC52262PjU callRole = EnumC52262PjU.UNKNOWN_ROLE;

    private final int getBatteryPercentage() {
        Intent intentRegisterReceiver = AppContext.A01().registerReceiver(null, new IntentFilter(AnonymousClass000.A00(196)));
        if (intentRegisterReceiver != null) {
            return intentRegisterReceiver.getIntExtra("level", -1);
        }
        return -1;
    }

    private final String getThermalState() {
        return toReadable(((PowerManager) AppContext.A01().getSystemService(PowerManager.class)).getCurrentThermalStatus());
    }

    private final String getTimeSync() {
        return String.valueOf(System.currentTimeMillis());
    }

    private final String getUpTimeSync() {
        return String.valueOf(SystemClock.uptimeMillis());
    }

    private final String toReadable(int i) {
        switch (i) {
            case 0:
                return "NONE";
            case 1:
                return "LIGHT";
            case 2:
                return "MODERATE";
            case 3:
                return "SEVERE";
            case 4:
                return "CRITICAL";
            case 5:
                return "EMERGENCY";
            case 6:
                return "SHUTDOWN";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }

    public final MutableDeviceInfoMessage getMessage() {
        C52050PTy c52050PTyNewBuilder = MutableDeviceInfoMessage.newBuilder();
        ((MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder)).batteryPercentage_ = getBatteryPercentage();
        String str = callDeviceState;
        MutableDeviceInfoMessage mutableDeviceInfoMessage = (MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder);
        str.getClass();
        mutableDeviceInfoMessage.callDeviceState_ = str;
        String str2 = connectionType;
        MutableDeviceInfoMessage mutableDeviceInfoMessage2 = (MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder);
        str2.getClass();
        mutableDeviceInfoMessage2.connectionType_ = str2;
        ((MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder)).thermalState_ = getThermalState();
        ((MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder)).timeSync_ = String.valueOf(System.currentTimeMillis());
        ((MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder)).upTimeSync_ = String.valueOf(SystemClock.uptimeMillis());
        String str3 = arciSessionId;
        MutableDeviceInfoMessage mutableDeviceInfoMessage3 = (MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder);
        str3.getClass();
        mutableDeviceInfoMessage3.arciSessionId_ = str3;
        EnumC52262PjU enumC52262PjU = callRole;
        ((MutableDeviceInfoMessage) AbstractC51198OmT.A00(c52050PTyNewBuilder)).role_ = enumC52262PjU.getNumber();
        return (MutableDeviceInfoMessage) c52050PTyNewBuilder.A01();
    }

    public final void setArciSessionId(String str) {
        C24750yX.A0G(str, 0);
        arciSessionId = str;
    }

    public final void setCallDeviceState(String str) {
        C24750yX.A0G(str, 0);
        callDeviceState = str;
    }

    public final void setCallRole(EnumC52262PjU enumC52262PjU) {
        C24750yX.A0G(enumC52262PjU, 0);
        callRole = enumC52262PjU;
    }

    public final void setConnectionType(String str) {
        C24750yX.A0G(str, 0);
        connectionType = str;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("batteryPercentage:");
        sbA0k.append(getBatteryPercentage());
        sbA0k.append(", callDeviceState:");
        sbA0k.append(callDeviceState);
        sbA0k.append(", connectionType:");
        sbA0k.append(connectionType);
        sbA0k.append(", thermalState:");
        sbA0k.append(getThermalState());
        sbA0k.append(", timeSync:");
        sbA0k.append(String.valueOf(System.currentTimeMillis()));
        sbA0k.append(", upTimeSync:");
        sbA0k.append(String.valueOf(SystemClock.uptimeMillis()));
        sbA0k.append(", arciSessionId: ");
        return AnonymousClass001.A0e(arciSessionId, sbA0k);
    }
}
