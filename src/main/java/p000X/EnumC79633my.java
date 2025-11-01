package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC79633my {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC79633my[] A01;
    public static final EnumC79633my A02;
    public static final EnumC79633my A03;
    public static final EnumC79633my A04;
    public static final EnumC79633my A05;
    public final int value;

    static {
        EnumC79633my enumC79633my = new EnumC79633my(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0);
        A04 = enumC79633my;
        EnumC79633my enumC79633my2 = new EnumC79633my("WIFI", 1, 1);
        A05 = enumC79633my2;
        EnumC79633my enumC79633my3 = new EnumC79633my("CELLULAR", 2, 2);
        A02 = enumC79633my3;
        EnumC79633my enumC79633my4 = new EnumC79633my("OTHER", 3, 3);
        A03 = enumC79633my4;
        EnumC79633my[] enumC79633myArr = {enumC79633my, enumC79633my2, enumC79633my3, enumC79633my4};
        A01 = enumC79633myArr;
        A00 = AbstractC269016z.A00(enumC79633myArr);
    }

    public EnumC79633my(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC79633my valueOf(String str) {
        return (EnumC79633my) Enum.valueOf(EnumC79633my.class, str);
    }

    public static EnumC79633my[] values() {
        return (EnumC79633my[]) A01.clone();
    }
}
