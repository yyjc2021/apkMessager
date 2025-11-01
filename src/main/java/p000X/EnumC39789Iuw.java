package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39789Iuw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39789Iuw[] A01;
    public static final EnumC39789Iuw A02;
    public static final EnumC39789Iuw A03;
    public static final EnumC39789Iuw A04;

    static {
        EnumC39789Iuw enumC39789Iuw = new EnumC39789Iuw(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A03 = enumC39789Iuw;
        EnumC39789Iuw enumC39789Iuw2 = new EnumC39789Iuw("BTC", 1);
        A02 = enumC39789Iuw2;
        EnumC39789Iuw enumC39789Iuw3 = new EnumC39789Iuw("WIFI_DIRECT", 2);
        A04 = enumC39789Iuw3;
        EnumC39789Iuw[] enumC39789IuwArr = {enumC39789Iuw, enumC39789Iuw2, enumC39789Iuw3, new EnumC39789Iuw("ENGINE", 3)};
        A01 = enumC39789IuwArr;
        A00 = AbstractC269016z.A00(enumC39789IuwArr);
    }

    public EnumC39789Iuw(String str, int i) {
    }

    public static EnumC39789Iuw valueOf(String str) {
        return (EnumC39789Iuw) Enum.valueOf(EnumC39789Iuw.class, str);
    }

    public static EnumC39789Iuw[] values() {
        return (EnumC39789Iuw[]) A01.clone();
    }
}
