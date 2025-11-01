package p000X;

import com.facebook.common.dextricks.DexStore;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.8hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public enum EnumC182298hz implements InterfaceC24470xs {
    TTL_OFF(0),
    TTL_ON_UNKNOWN(1),
    TTL_30SECONDS(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS),
    TTL_1MINUTE(60000),
    TTL_3MINUTES(180000),
    TTL_5MINUTES(300000),
    TTL_10MINUTES(600000),
    TTL_15MINUTES(900000),
    TTL_30MINUTES(1800000),
    TTL_1HOUR(3600000),
    TTL_2HOURS(7200000),
    TTL_4HOURS(14400000),
    TTL_8HOURS(28800000),
    TTL_12HOURS(43200000),
    TTL_24HOURS(DexStore.DAYS_TO_MS_FACTOR),
    TTL_36HOURS(129600000),
    /* JADX INFO: Fake field, exist only in values array */
    TTL_72HOURS(259200000);

    public static final Map A00 = new HashMap();
    public final int value;

    static {
        for (EnumC182298hz enumC182298hz : values()) {
            A00.put(Integer.valueOf(enumC182298hz.value), enumC182298hz);
        }
    }

    EnumC182298hz(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
