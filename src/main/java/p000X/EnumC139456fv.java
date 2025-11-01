package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC139456fv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC139456fv[] A01;
    public static final EnumC139456fv A02;
    public static final EnumC139456fv A03;
    public static final EnumC139456fv A04;
    public static final EnumC139456fv A05;
    public static final EnumC139456fv A06;
    public static final EnumC139456fv A07;
    public static final EnumC139456fv A08;

    static {
        EnumC139456fv enumC139456fv = new EnumC139456fv("WARMUP_ISSUED", 0);
        A06 = enumC139456fv;
        EnumC139456fv enumC139456fv2 = new EnumC139456fv("WARMUP_STARTED", 1);
        A07 = enumC139456fv2;
        EnumC139456fv enumC139456fv3 = new EnumC139456fv("WARMUP_COMPLETED", 2);
        A05 = enumC139456fv3;
        EnumC139456fv enumC139456fv4 = new EnumC139456fv("WARMUP_SWITCHED", 3);
        A08 = enumC139456fv4;
        EnumC139456fv enumC139456fv5 = new EnumC139456fv("PREFETCH_ISSUED", 4);
        A03 = enumC139456fv5;
        EnumC139456fv enumC139456fv6 = new EnumC139456fv("PREFETCH_STARTED", 5);
        A04 = enumC139456fv6;
        EnumC139456fv enumC139456fv7 = new EnumC139456fv("PREFETCH_COMPLETED", 6);
        A02 = enumC139456fv7;
        EnumC139456fv[] enumC139456fvArr = {enumC139456fv, enumC139456fv2, enumC139456fv3, enumC139456fv4, enumC139456fv5, enumC139456fv6, enumC139456fv7};
        A01 = enumC139456fvArr;
        A00 = AbstractC269016z.A00(enumC139456fvArr);
    }

    public EnumC139456fv(String str, int i) {
    }

    public static EnumC139456fv valueOf(String str) {
        return (EnumC139456fv) Enum.valueOf(EnumC139456fv.class, str);
    }

    public static EnumC139456fv[] values() {
        return (EnumC139456fv[]) A01.clone();
    }
}
