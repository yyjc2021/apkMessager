package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39901Iwk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39901Iwk[] A01;
    public static final EnumC39901Iwk A02;
    public static final EnumC39901Iwk A03;
    public static final EnumC39901Iwk A04;
    public static final EnumC39901Iwk A05;
    public static final EnumC39901Iwk A06;
    public static final EnumC39901Iwk A07;
    public static final EnumC39901Iwk A08;
    public final String value;

    static {
        EnumC39901Iwk enumC39901Iwk = new EnumC39901Iwk(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN);
        A08 = enumC39901Iwk;
        EnumC39901Iwk enumC39901Iwk2 = new EnumC39901Iwk("RESUME_SYNC", 1, "resume_sync");
        A07 = enumC39901Iwk2;
        EnumC39901Iwk enumC39901Iwk3 = new EnumC39901Iwk("INITIAL_SNAPSHOT", 2, "initial_snapshot");
        A04 = enumC39901Iwk3;
        EnumC39901Iwk enumC39901Iwk4 = new EnumC39901Iwk("REALTIME_SNAPSHOT", 3, "realtime_snapshot");
        A06 = enumC39901Iwk4;
        EnumC39901Iwk enumC39901Iwk5 = new EnumC39901Iwk("MANUAL_REFRESH_SNAPSHOT", 4, "manual_refresh_snapshot");
        A05 = enumC39901Iwk5;
        EnumC39901Iwk enumC39901Iwk6 = new EnumC39901Iwk("DELTA_ERROR_SNAPSHOT", 5, "delta_error_snapshot");
        A03 = enumC39901Iwk6;
        EnumC39901Iwk enumC39901Iwk7 = new EnumC39901Iwk("DELTA_ENFORCED_SNAPSHOT", 6, "delta_enforced_snapshot");
        A02 = enumC39901Iwk7;
        EnumC39901Iwk[] enumC39901IwkArr = {enumC39901Iwk, enumC39901Iwk2, enumC39901Iwk3, enumC39901Iwk4, enumC39901Iwk5, enumC39901Iwk6, enumC39901Iwk7};
        A01 = enumC39901IwkArr;
        A00 = AbstractC269016z.A00(enumC39901IwkArr);
    }

    public EnumC39901Iwk(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC39901Iwk valueOf(String str) {
        return (EnumC39901Iwk) Enum.valueOf(EnumC39901Iwk.class, str);
    }

    public static EnumC39901Iwk[] values() {
        return (EnumC39901Iwk[]) A01.clone();
    }
}
