package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC681538r {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC681538r[] A01;
    public static final EnumC681538r A02;
    public static final EnumC681538r A03;
    public static final EnumC681538r A04;
    public static final EnumC681538r A05;
    public final String annotation;

    static {
        EnumC681538r enumC681538r = new EnumC681538r("COLD_START", 0, "cold_start");
        A03 = enumC681538r;
        EnumC681538r enumC681538r2 = new EnumC681538r("WARM_START", 1, "warm_start");
        A05 = enumC681538r2;
        EnumC681538r enumC681538r3 = new EnumC681538r("HOT_START", 2, "hot_start");
        A04 = enumC681538r3;
        EnumC681538r enumC681538r4 = new EnumC681538r("ACCOUNT_SWITCH", 3, "account_switch");
        A02 = enumC681538r4;
        EnumC681538r[] enumC681538rArr = {enumC681538r, enumC681538r2, enumC681538r3, enumC681538r4};
        A01 = enumC681538rArr;
        A00 = AbstractC269016z.A00(enumC681538rArr);
    }

    public EnumC681538r(String str, int i, String str2) {
        this.annotation = str2;
    }

    public static EnumC681538r valueOf(String str) {
        return (EnumC681538r) Enum.valueOf(EnumC681538r.class, str);
    }

    public static EnumC681538r[] values() {
        return (EnumC681538r[]) A01.clone();
    }
}
