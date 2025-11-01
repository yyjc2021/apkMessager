package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39854Ivz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39854Ivz[] A01;
    public static final EnumC39854Ivz A02;
    public final EnumC39862Iw7 addOnIconSize;

    static {
        EnumC39854Ivz enumC39854Ivz = new EnumC39854Ivz(EnumC39862Iw7.A03, "SIZE_24", 0);
        A02 = enumC39854Ivz;
        EnumC39854Ivz[] enumC39854IvzArr = {enumC39854Ivz, new EnumC39854Ivz(EnumC39862Iw7.A02, "SIZE_20", 1)};
        A01 = enumC39854IvzArr;
        A00 = AbstractC269016z.A00(enumC39854IvzArr);
    }

    public EnumC39854Ivz(EnumC39862Iw7 enumC39862Iw7, String str, int i) {
        this.addOnIconSize = enumC39862Iw7;
    }

    public static EnumC39854Ivz valueOf(String str) {
        return (EnumC39854Ivz) Enum.valueOf(EnumC39854Ivz.class, str);
    }

    public static EnumC39854Ivz[] values() {
        return (EnumC39854Ivz[]) A01.clone();
    }
}
