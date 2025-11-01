package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.ELh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC30398ELh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC30398ELh[] A01;
    public static final EnumC30398ELh A02;
    public static final EnumC30398ELh A03;
    public static final EnumC30398ELh A04;
    public static final EnumC30398ELh A05;
    public final String dbValue;

    static {
        EnumC30398ELh enumC30398ELh = new EnumC30398ELh("OPEN", 0, "OPEN");
        A03 = enumC30398ELh;
        EnumC30398ELh enumC30398ELh2 = new EnumC30398ELh("CLOSED", 1, "CLOSED");
        A02 = enumC30398ELh2;
        EnumC30398ELh enumC30398ELh3 = new EnumC30398ELh("SECRET", 2, "SECRET");
        A04 = enumC30398ELh3;
        EnumC30398ELh enumC30398ELh4 = new EnumC30398ELh(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        A05 = enumC30398ELh4;
        EnumC30398ELh[] enumC30398ELhArr = {enumC30398ELh, enumC30398ELh2, enumC30398ELh3, enumC30398ELh4};
        A01 = enumC30398ELhArr;
        A00 = AbstractC269016z.A00(enumC30398ELhArr);
    }

    public EnumC30398ELh(String str, int i, String str2) {
        this.dbValue = str2;
    }

    public static EnumC30398ELh valueOf(String str) {
        return (EnumC30398ELh) Enum.valueOf(EnumC30398ELh.class, str);
    }

    public static EnumC30398ELh[] values() {
        return (EnumC30398ELh[]) A01.clone();
    }
}
