package com.meta.wearable.warp.core.utils.proto.peerbuildinfo;

import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class PeerBuildInfoProtos {
    public static final PeerBuildInfoProtos INSTANCE = new PeerBuildInfoProtos();

    public final class DeviceInfo extends C0JW {
        public final String deviceSerial;
        public final String deviceTypeName;
        public final String externalCodeName;
        public final String hardwareType;
        public final String socBuildNumber;

        public DeviceInfo(String str, String str2, String str3, String str4, String str5) {
            AbstractC22363AkO.A1U(str, str2, str3, str4);
            C24750yX.A0G(str5, 5);
            this.socBuildNumber = str;
            this.deviceTypeName = str2;
            this.deviceSerial = str3;
            this.hardwareType = str4;
            this.externalCodeName = str5;
        }

        public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = deviceInfo.socBuildNumber;
            }
            if ((i & 2) != 0) {
                str2 = deviceInfo.deviceTypeName;
            }
            if ((i & 4) != 0) {
                str3 = deviceInfo.deviceSerial;
            }
            if ((i & 8) != 0) {
                str4 = deviceInfo.hardwareType;
            }
            if ((i & 16) != 0) {
                str5 = deviceInfo.externalCodeName;
            }
            return deviceInfo.copy(str, str2, str3, str4, str5);
        }

        public final String component1() {
            return this.socBuildNumber;
        }

        public final String component2() {
            return this.deviceTypeName;
        }

        public final String component3() {
            return this.deviceSerial;
        }

        public final String component4() {
            return this.hardwareType;
        }

        public final String component5() {
            return this.externalCodeName;
        }

        public final DeviceInfo copy(String str, String str2, String str3, String str4, String str5) {
            C24750yX.A0G(str, 0);
            AbstractC22363AkO.A1U(str2, str3, str4, str5);
            return new DeviceInfo(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof DeviceInfo) {
                    DeviceInfo deviceInfo = (DeviceInfo) obj;
                    if (!C24750yX.areEqual(this.socBuildNumber, deviceInfo.socBuildNumber) || !C24750yX.areEqual(this.deviceTypeName, deviceInfo.deviceTypeName) || !C24750yX.areEqual(this.deviceSerial, deviceInfo.deviceSerial) || !C24750yX.areEqual(this.hardwareType, deviceInfo.hardwareType) || !C24750yX.areEqual(this.externalCodeName, deviceInfo.externalCodeName)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final String getDeviceSerial() {
            return this.deviceSerial;
        }

        public final String getDeviceTypeName() {
            return this.deviceTypeName;
        }

        public final String getExternalCodeName() {
            return this.externalCodeName;
        }

        public final String getHardwareType() {
            return this.hardwareType;
        }

        public final String getSocBuildNumber() {
            return this.socBuildNumber;
        }

        public int hashCode() {
            return AbstractC93734aB.A05(this.externalCodeName, AnonymousClass001.A04(this.hardwareType, AnonymousClass001.A04(this.deviceSerial, AnonymousClass001.A04(this.deviceTypeName, AbstractC93734aB.A03(this.socBuildNumber)))));
        }

        public String toString() {
            return AbstractC10760Rg.A17("DeviceInfo(socBuildNumber=", this.socBuildNumber, ", deviceTypeName=", this.deviceTypeName, ", hardwareType=", this.hardwareType, ", externalCodeName=", this.externalCodeName);
        }
    }

    private final native DeviceInfo nativeParseDeviceInfo(ByteBuffer byteBuffer, int i, int i2);

    @NeverInline
    public static final DeviceInfo parseDeviceInfo(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        if (byteBuffer.isDirect()) {
            return INSTANCE.nativeParseDeviceInfo(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
        }
        throw AnonymousClass001.A0L("Buffer must be direct!");
    }
}
