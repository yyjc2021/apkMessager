package com.facebook.wearable.common.comms.hera.host.applinks;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C46119Lqo;
import p000X.C52859Puf;
import p000X.C53922Qix;
import p000X.EnumC39954Ixb;

/* loaded from: classes8.dex */
public final class AppLinksDeviceConfig extends C0JW {
    public static final Companion Companion = new Companion();
    public static final List DEVICES_REQUIRE_STATUS_CHECK_FOR_BTC_SWITCH;
    public static final List DEVICES_REQUIRE_STATUS_CHECK_FOR_WIFI_DIRECT_SWITCH;
    public static final List DEVICES_SUPPORT_WIFI_DIRECT;
    public final String BtcAddress;
    public final String buildFlavor;
    public final String deviceImageAssetURI;
    public final String deviceModelName;
    public final String deviceName;
    public final String deviceSerial;
    public final EnumC39954Ixb deviceType;
    public final String firmwareVersion;
    public final String hardwareType;
    public final String ipAddress;
    public final C52859Puf linkSecurity;
    public final C53922Qix linkedAppManager;
    public final String macAddress;
    public final Integer nodeId;
    public final UUID serviceUUID;

    static {
        EnumC39954Ixb enumC39954Ixb = EnumC39954Ixb.A03;
        EnumC39954Ixb enumC39954Ixb2 = EnumC39954Ixb.A05;
        EnumC39954Ixb enumC39954Ixb3 = EnumC39954Ixb.A07;
        DEVICES_REQUIRE_STATUS_CHECK_FOR_BTC_SWITCH = AbstractC16250gj.A1H(enumC39954Ixb, enumC39954Ixb2, enumC39954Ixb3);
        DEVICES_SUPPORT_WIFI_DIRECT = AbstractC16250gj.A1H(enumC39954Ixb, enumC39954Ixb2, enumC39954Ixb3);
        DEVICES_REQUIRE_STATUS_CHECK_FOR_WIFI_DIRECT_SWITCH = AbstractC16250gj.A1H(enumC39954Ixb2, enumC39954Ixb3);
    }

    public AppLinksDeviceConfig(UUID uuid, C52859Puf c52859Puf, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, EnumC39954Ixb enumC39954Ixb, C53922Qix c53922Qix, Integer num) {
        C18Q.A0W(uuid, c52859Puf, str);
        AbstractC22357AkI.A1Q(str8, 10, enumC39954Ixb);
        this.serviceUUID = uuid;
        this.linkSecurity = c52859Puf;
        this.BtcAddress = str;
        this.firmwareVersion = str2;
        this.deviceSerial = str3;
        this.ipAddress = str4;
        this.deviceImageAssetURI = str5;
        this.deviceModelName = str6;
        this.buildFlavor = str7;
        this.deviceName = str8;
        this.hardwareType = str9;
        this.macAddress = str10;
        this.deviceType = enumC39954Ixb;
        this.linkedAppManager = c53922Qix;
        this.nodeId = num;
    }

    public static /* synthetic */ AppLinksDeviceConfig copy$default(AppLinksDeviceConfig appLinksDeviceConfig, UUID uuid, C52859Puf c52859Puf, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, EnumC39954Ixb enumC39954Ixb, C53922Qix c53922Qix, Integer num, int i, Object obj) {
        String str11 = str2;
        String str12 = str;
        String str13 = str4;
        String str14 = str3;
        String str15 = str6;
        String str16 = str5;
        String str17 = str8;
        String str18 = str7;
        String str19 = str10;
        String str20 = str9;
        C53922Qix c53922Qix2 = c53922Qix;
        EnumC39954Ixb enumC39954Ixb2 = enumC39954Ixb;
        Integer num2 = num;
        if ((i & 1) != 0) {
            uuid = appLinksDeviceConfig.serviceUUID;
        }
        if ((i & 2) != 0) {
            c52859Puf = appLinksDeviceConfig.linkSecurity;
        }
        if ((i & 4) != 0) {
            str12 = appLinksDeviceConfig.BtcAddress;
        }
        if ((i & 8) != 0) {
            str11 = appLinksDeviceConfig.firmwareVersion;
        }
        if ((i & 16) != 0) {
            str14 = appLinksDeviceConfig.deviceSerial;
        }
        if ((i & 32) != 0) {
            str13 = appLinksDeviceConfig.ipAddress;
        }
        if ((i & 64) != 0) {
            str16 = appLinksDeviceConfig.deviceImageAssetURI;
        }
        if ((i & 128) != 0) {
            str15 = appLinksDeviceConfig.deviceModelName;
        }
        if ((i & 256) != 0) {
            str18 = appLinksDeviceConfig.buildFlavor;
        }
        if ((i & 512) != 0) {
            str17 = appLinksDeviceConfig.deviceName;
        }
        if ((i & 1024) != 0) {
            str20 = appLinksDeviceConfig.hardwareType;
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            str19 = appLinksDeviceConfig.macAddress;
        }
        if ((i & 4096) != 0) {
            enumC39954Ixb2 = appLinksDeviceConfig.deviceType;
        }
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            c53922Qix2 = appLinksDeviceConfig.linkedAppManager;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            num2 = appLinksDeviceConfig.nodeId;
        }
        return appLinksDeviceConfig.copy(uuid, c52859Puf, str12, str11, str14, str13, str16, str15, str18, str17, str20, str19, enumC39954Ixb2, c53922Qix2, num2);
    }

    public final UUID component1() {
        return this.serviceUUID;
    }

    public final String component10() {
        return this.deviceName;
    }

    public final String component11() {
        return this.hardwareType;
    }

    public final String component12() {
        return this.macAddress;
    }

    public final EnumC39954Ixb component13() {
        return this.deviceType;
    }

    public final C53922Qix component14() {
        return this.linkedAppManager;
    }

    public final Integer component15() {
        return this.nodeId;
    }

    public final C52859Puf component2() {
        return this.linkSecurity;
    }

    public final String component3() {
        return this.BtcAddress;
    }

    public final String component4() {
        return this.firmwareVersion;
    }

    public final String component5() {
        return this.deviceSerial;
    }

    public final String component6() {
        return this.ipAddress;
    }

    public final String component7() {
        return this.deviceImageAssetURI;
    }

    public final String component8() {
        return this.deviceModelName;
    }

    public final String component9() {
        return this.buildFlavor;
    }

    public final AppLinksDeviceConfig copy(UUID uuid, C52859Puf c52859Puf, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, EnumC39954Ixb enumC39954Ixb, C53922Qix c53922Qix, Integer num) {
        AbstractC93764aE.A13(uuid, c52859Puf, str);
        AbstractC165617oR.A1W(str8, 9, enumC39954Ixb);
        return new AppLinksDeviceConfig(uuid, c52859Puf, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, enumC39954Ixb, c53922Qix, num);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AppLinksDeviceConfig) {
                AppLinksDeviceConfig appLinksDeviceConfig = (AppLinksDeviceConfig) obj;
                if (!C24750yX.areEqual(this.serviceUUID, appLinksDeviceConfig.serviceUUID) || !C24750yX.areEqual(this.linkSecurity, appLinksDeviceConfig.linkSecurity) || !C24750yX.areEqual(this.BtcAddress, appLinksDeviceConfig.BtcAddress) || !C24750yX.areEqual(this.firmwareVersion, appLinksDeviceConfig.firmwareVersion) || !C24750yX.areEqual(this.deviceSerial, appLinksDeviceConfig.deviceSerial) || !C24750yX.areEqual(this.ipAddress, appLinksDeviceConfig.ipAddress) || !C24750yX.areEqual(this.deviceImageAssetURI, appLinksDeviceConfig.deviceImageAssetURI) || !C24750yX.areEqual(this.deviceModelName, appLinksDeviceConfig.deviceModelName) || !C24750yX.areEqual(this.buildFlavor, appLinksDeviceConfig.buildFlavor) || !C24750yX.areEqual(this.deviceName, appLinksDeviceConfig.deviceName) || !C24750yX.areEqual(this.hardwareType, appLinksDeviceConfig.hardwareType) || !C24750yX.areEqual(this.macAddress, appLinksDeviceConfig.macAddress) || this.deviceType != appLinksDeviceConfig.deviceType || !C24750yX.areEqual(this.linkedAppManager, appLinksDeviceConfig.linkedAppManager) || !C24750yX.areEqual(this.nodeId, appLinksDeviceConfig.nodeId)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getBtcAddress() {
        return this.BtcAddress;
    }

    public final String getBuildFlavor() {
        return this.buildFlavor;
    }

    public final String getDeviceImageAssetURI() {
        return this.deviceImageAssetURI;
    }

    public final String getDeviceModelName() {
        return this.deviceModelName;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getDeviceSerial() {
        return this.deviceSerial;
    }

    public final EnumC39954Ixb getDeviceType() {
        return this.deviceType;
    }

    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final String getHardwareType() {
        return this.hardwareType;
    }

    public final String getIpAddress() {
        return this.ipAddress;
    }

    public final C52859Puf getLinkSecurity() {
        return this.linkSecurity;
    }

    public final C53922Qix getLinkedAppManager() {
        return this.linkedAppManager;
    }

    public final String getMacAddress() {
        return this.macAddress;
    }

    public final Integer getNodeId() {
        return this.nodeId;
    }

    public final UUID getServiceUUID() {
        return this.serviceUUID;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.deviceType, (((AnonymousClass001.A04(this.deviceName, (((((((((((AnonymousClass001.A04(this.BtcAddress, AnonymousClass002.A03(this.linkSecurity, C18N.A06(this.serviceUUID))) + C18P.A05(this.firmwareVersion)) * 31) + C18P.A05(this.deviceSerial)) * 31) + C18P.A05(this.ipAddress)) * 31) + C18P.A05(this.deviceImageAssetURI)) * 31) + C18P.A05(this.deviceModelName)) * 31) + C18P.A05(this.buildFlavor)) * 31) + C18P.A05(this.hardwareType)) * 31) + C18P.A05(this.macAddress)) * 31) + AnonymousClass001.A00(this.linkedAppManager)) * 31) + AbstractC93734aB.A02(this.nodeId);
    }

    public final boolean requiresStatusCheckForSwitchingToBTC() {
        return DEVICES_REQUIRE_STATUS_CHECK_FOR_BTC_SWITCH.contains(this.deviceType);
    }

    public final boolean requiresStatusCheckForSwitchingToWifiDirect() {
        return DEVICES_REQUIRE_STATUS_CHECK_FOR_WIFI_DIRECT_SWITCH.contains(this.deviceType);
    }

    public final boolean shouldSwitchToWifiDirectForPeerVideo() {
        return supportsSwitchingToWifiDirect() && this.deviceType.peerVideoSupported;
    }

    public final boolean supportsSwitchingToWifiDirect() {
        return DEVICES_SUPPORT_WIFI_DIRECT.contains(this.deviceType);
    }

    public final C46119Lqo toDeviceConfig() {
        UUID uuid = this.serviceUUID;
        EnumC39954Ixb enumC39954Ixb = this.deviceType;
        String str = this.deviceSerial;
        return new C46119Lqo(enumC39954Ixb, this.nodeId, this.firmwareVersion, this.buildFlavor, str, this.hardwareType, uuid);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AppLinksDeviceConfig(serviceUUID=");
        sbA0k.append(this.serviceUUID);
        sbA0k.append(", linkSecurity=");
        sbA0k.append(this.linkSecurity);
        sbA0k.append(", BtcAddress=");
        sbA0k.append(this.BtcAddress);
        sbA0k.append(", firmwareVersion=");
        sbA0k.append(this.firmwareVersion);
        sbA0k.append(", deviceSerial=");
        sbA0k.append(this.deviceSerial);
        sbA0k.append(", ipAddress=");
        sbA0k.append(this.ipAddress);
        sbA0k.append(", deviceImageAssetURI=");
        sbA0k.append(this.deviceImageAssetURI);
        sbA0k.append(", deviceModelName=");
        sbA0k.append(this.deviceModelName);
        sbA0k.append(", buildFlavor=");
        sbA0k.append(this.buildFlavor);
        sbA0k.append(", deviceName=");
        sbA0k.append(this.deviceName);
        sbA0k.append(", hardwareType=");
        sbA0k.append(this.hardwareType);
        sbA0k.append(", macAddress=");
        sbA0k.append(this.macAddress);
        sbA0k.append(", deviceType=");
        sbA0k.append(this.deviceType);
        sbA0k.append(", linkedAppManager=");
        sbA0k.append(this.linkedAppManager);
        sbA0k.append(", nodeId=");
        return AnonymousClass001.A0a(this.nodeId, sbA0k);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final List getDEVICES_REQUIRE_STATUS_CHECK_FOR_BTC_SWITCH() {
            return AppLinksDeviceConfig.DEVICES_REQUIRE_STATUS_CHECK_FOR_BTC_SWITCH;
        }

        public final List getDEVICES_REQUIRE_STATUS_CHECK_FOR_WIFI_DIRECT_SWITCH() {
            return AppLinksDeviceConfig.DEVICES_REQUIRE_STATUS_CHECK_FOR_WIFI_DIRECT_SWITCH;
        }

        public final List getDEVICES_SUPPORT_WIFI_DIRECT() {
            return AppLinksDeviceConfig.DEVICES_SUPPORT_WIFI_DIRECT;
        }

        public Companion() {
        }
    }

    public /* synthetic */ AppLinksDeviceConfig(UUID uuid, C52859Puf c52859Puf, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, EnumC39954Ixb enumC39954Ixb, C53922Qix c53922Qix, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, c52859Puf, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, str8, (i & 1024) != 0 ? null : str9, (i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? null : str10, enumC39954Ixb, (i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? null : c53922Qix, (i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? null : num);
    }
}
