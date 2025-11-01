package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32452FKu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32452FKu[] A01;
    public static final EnumC32452FKu A02;
    public static final EnumC32452FKu A03;
    public static final EnumC32452FKu A04;
    public static final EnumC32452FKu A05;

    static {
        EnumC32452FKu enumC32452FKu = new EnumC32452FKu("MESSAGES", 0);
        A03 = enumC32452FKu;
        EnumC32452FKu enumC32452FKu2 = new EnumC32452FKu("CALLS", 1);
        A02 = enumC32452FKu2;
        EnumC32452FKu enumC32452FKu3 = new EnumC32452FKu("MESSAGES_AND_CALLS", 2);
        A04 = enumC32452FKu3;
        EnumC32452FKu enumC32452FKu4 = new EnumC32452FKu(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
        A05 = enumC32452FKu4;
        EnumC32452FKu[] enumC32452FKuArr = {enumC32452FKu, enumC32452FKu2, enumC32452FKu3, enumC32452FKu4};
        A01 = enumC32452FKuArr;
        A00 = AbstractC269016z.A00(enumC32452FKuArr);
    }

    public EnumC32452FKu(String str, int i) {
    }

    public static EnumC32452FKu valueOf(String str) {
        return (EnumC32452FKu) Enum.valueOf(EnumC32452FKu.class, str);
    }

    public static EnumC32452FKu[] values() {
        return (EnumC32452FKu[]) A01.clone();
    }
}
