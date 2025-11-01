package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.ELg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC30397ELg {
    public static EnumC30397ELg[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC30397ELg[] A02;
    public static final EnumC30397ELg A03;
    public static final EnumC30397ELg A04;
    public final String typeName;

    static {
        EnumC30397ELg enumC30397ELg = new EnumC30397ELg("FBGROUP", 0, "Group");
        A03 = enumC30397ELg;
        EnumC30397ELg enumC30397ELg2 = new EnumC30397ELg(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 1, "Unknown");
        A04 = enumC30397ELg2;
        EnumC30397ELg[] enumC30397ELgArr = {enumC30397ELg, enumC30397ELg2};
        A02 = enumC30397ELgArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC30397ELgArr);
        A01 = c268916yA00;
        A00 = (EnumC30397ELg[]) c268916yA00.toArray(new EnumC30397ELg[0]);
    }

    public EnumC30397ELg(String str, int i, String str2) {
        this.typeName = str2;
    }

    public static EnumC30397ELg valueOf(String str) {
        return (EnumC30397ELg) Enum.valueOf(EnumC30397ELg.class, str);
    }

    public static EnumC30397ELg[] values() {
        return (EnumC30397ELg[]) A02.clone();
    }
}
