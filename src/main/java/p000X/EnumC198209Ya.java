package p000X;

import com.facebook.orca.R$color.C01872;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC198209Ya {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC198209Ya[] A01;
    public static final EnumC198209Ya A02;
    public static final EnumC198209Ya A03;
    public final int bgColor;
    public final String value;

    static {
        EnumC198209Ya enumC198209Ya = new EnumC198209Ya(0, C01872._name_removed__res_0x7f1802da, "NO_IMPRESSION", "No Impression");
        A03 = enumC198209Ya;
        EnumC198209Ya enumC198209Ya2 = new EnumC198209Ya(1, C01872._name_removed__res_0x7f1802c5, "FULL_IMPRESSION", "Full Impression");
        A02 = enumC198209Ya2;
        EnumC198209Ya[] enumC198209YaArr = {enumC198209Ya, enumC198209Ya2};
        A01 = enumC198209YaArr;
        A00 = AbstractC269016z.A00(enumC198209YaArr);
    }

    public EnumC198209Ya(int i, int i2, String str, String str2) {
        this.value = str2;
        this.bgColor = i2;
    }

    public static EnumC198209Ya valueOf(String str) {
        return (EnumC198209Ya) Enum.valueOf(EnumC198209Ya.class, str);
    }

    public static EnumC198209Ya[] values() {
        return (EnumC198209Ya[]) A01.clone();
    }
}
