package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "Use FDSCard instead")
/* renamed from: X.Iu7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39738Iu7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39738Iu7[] A01;
    public static final EnumC39738Iu7 A02;
    public static final EnumC39738Iu7 A03;

    static {
        EnumC39738Iu7 enumC39738Iu7 = new EnumC39738Iu7("DEFAULT", 0);
        A02 = enumC39738Iu7;
        EnumC39738Iu7 enumC39738Iu72 = new EnumC39738Iu7("NEWS_FEED", 1);
        A03 = enumC39738Iu72;
        EnumC39738Iu7[] enumC39738Iu7Arr = {enumC39738Iu7, enumC39738Iu72};
        A01 = enumC39738Iu7Arr;
        A00 = AbstractC269016z.A00(enumC39738Iu7Arr);
    }

    public EnumC39738Iu7(String str, int i) {
    }

    public static EnumC39738Iu7 valueOf(String str) {
        return (EnumC39738Iu7) Enum.valueOf(EnumC39738Iu7.class, str);
    }

    public static EnumC39738Iu7[] values() {
        return (EnumC39738Iu7[]) A01.clone();
    }
}
