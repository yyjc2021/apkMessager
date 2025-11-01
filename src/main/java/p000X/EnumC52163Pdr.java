package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52163Pdr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52163Pdr[] A01;
    public static final EnumC52163Pdr A02;
    public static final EnumC52163Pdr A03;

    static {
        EnumC52163Pdr enumC52163Pdr = new EnumC52163Pdr("ID_FRONT_SIDE", 0);
        A03 = enumC52163Pdr;
        EnumC52163Pdr enumC52163Pdr2 = new EnumC52163Pdr("ID_BACK_SIDE", 1);
        A02 = enumC52163Pdr2;
        EnumC52163Pdr[] enumC52163PdrArr = {enumC52163Pdr, enumC52163Pdr2};
        A01 = enumC52163PdrArr;
        A00 = AbstractC269016z.A00(enumC52163PdrArr);
    }

    public EnumC52163Pdr(String str, int i) {
    }

    public static EnumC52163Pdr valueOf(String str) {
        return (EnumC52163Pdr) Enum.valueOf(EnumC52163Pdr.class, str);
    }

    public static EnumC52163Pdr[] values() {
        return (EnumC52163Pdr[]) A01.clone();
    }
}
