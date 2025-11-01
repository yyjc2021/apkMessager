package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52165Pdv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52165Pdv[] A01;
    public static final EnumC52165Pdv A02;
    public static final EnumC52165Pdv A03;

    static {
        EnumC52165Pdv enumC52165Pdv = new EnumC52165Pdv("High", 0);
        A02 = enumC52165Pdv;
        EnumC52165Pdv enumC52165Pdv2 = new EnumC52165Pdv("Main", 1);
        A03 = enumC52165Pdv2;
        EnumC52165Pdv[] enumC52165PdvArr = {enumC52165Pdv, enumC52165Pdv2, new EnumC52165Pdv("Baseline", 2)};
        A01 = enumC52165PdvArr;
        A00 = AbstractC269016z.A00(enumC52165PdvArr);
    }

    public EnumC52165Pdv(String str, int i) {
    }

    public static EnumC52165Pdv valueOf(String str) {
        return (EnumC52165Pdv) Enum.valueOf(EnumC52165Pdv.class, str);
    }

    public static EnumC52165Pdv[] values() {
        return (EnumC52165Pdv[]) A01.clone();
    }
}
