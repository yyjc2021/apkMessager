package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.5hE */
/* loaded from: classes4.dex */
public final class EnumC118205hE extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC118205hE[] A01;
    public static final EnumC118205hE A02;
    public static final EnumC118205hE A03;
    public static final EnumC118205hE A04;
    public static final EnumC118205hE A05;
    public static final EnumC118205hE A06;
    public static final EnumC118205hE A07;
    public static final EnumC118205hE A08;
    public static final EnumC118205hE A09;
    public static final EnumC118205hE A0A;
    public final String identifier;

    static {
        EnumC118205hE enumC118205hE = new EnumC118205hE("DEVICE_IDLE_REQUIRED", 0, "DeviceIdleRequired");
        A02 = enumC118205hE;
        EnumC118205hE enumC118205hE2 = new EnumC118205hE("EXTERNAL_POWER_REQUIRED", 1, "ExternalPowerRequired");
        A03 = enumC118205hE2;
        EnumC118205hE enumC118205hE3 = new EnumC118205hE("WIFI_REQUIRED", 2, "WiFiConnectivityRequired");
        A0A = enumC118205hE3;
        EnumC118205hE enumC118205hE4 = new EnumC118205hE("MAX_EXECUTION_TIME_SEC", 3, "MaximumExecutionTime");
        A05 = enumC118205hE4;
        EnumC118205hE enumC118205hE5 = new EnumC118205hE("MAX_EXECUTION_TIME_PER_DAY_SEC", 4, "MaximumExecutionTimePerDay");
        A04 = enumC118205hE5;
        EnumC118205hE enumC118205hE6 = new EnumC118205hE("MAX_NETWORK_CONSUMPTION_PER_DAY_BYTES", 5, "MaximumNetworkConsumptionPerDay");
        A06 = enumC118205hE6;
        EnumC118205hE enumC118205hE7 = new EnumC118205hE("MIN_BATTERY_LEVEL", 6, "MinimumBatteryLevel");
        A08 = enumC118205hE7;
        EnumC118205hE enumC118205hE8 = new EnumC118205hE("MIN_AVAILABLE_MEMORY_BYTES", 7, "MinimumAvailableMemory");
        A07 = enumC118205hE8;
        EnumC118205hE enumC118205hE9 = new EnumC118205hE("MIN_EVICTABLE_MEMORY_BYTES", 8, "MinimumEvictableMemory");
        A09 = enumC118205hE9;
        EnumC118205hE[] enumC118205hEArr = {enumC118205hE, enumC118205hE2, enumC118205hE3, enumC118205hE4, enumC118205hE5, enumC118205hE6, enumC118205hE7, enumC118205hE8, enumC118205hE9, new EnumC118205hE("MIN_FREE_DISK_SPACE_BYTES", 9, "MinimumFreeDiskSpace")};
        A01 = enumC118205hEArr;
        A00 = AbstractC269016z.A00(enumC118205hEArr);
    }

    public EnumC118205hE(String str, int i, String str2) {
        super(str, i);
        this.identifier = str2;
    }

    public static EnumC118205hE valueOf(String str) {
        return (EnumC118205hE) Enum.valueOf(EnumC118205hE.class, str);
    }

    public static EnumC118205hE[] values() {
        return (EnumC118205hE[]) A01.clone();
    }
}
