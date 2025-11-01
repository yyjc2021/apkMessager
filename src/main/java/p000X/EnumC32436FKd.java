package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32436FKd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32436FKd[] A01;
    public static final EnumC32436FKd A02;
    public static final EnumC32436FKd A03;
    public static final EnumC32436FKd A04;

    static {
        EnumC32436FKd enumC32436FKd = new EnumC32436FKd("FULL_SCREEN", 0);
        A02 = enumC32436FKd;
        EnumC32436FKd enumC32436FKd2 = new EnumC32436FKd("FULL_SCREEN_WITH_TOP_MARGIN", 1);
        A03 = enumC32436FKd2;
        EnumC32436FKd enumC32436FKd3 = new EnumC32436FKd("WRAP_CONTENT", 2);
        A04 = enumC32436FKd3;
        EnumC32436FKd[] enumC32436FKdArr = {enumC32436FKd, enumC32436FKd2, enumC32436FKd3};
        A01 = enumC32436FKdArr;
        A00 = AbstractC269016z.A00(enumC32436FKdArr);
    }

    public EnumC32436FKd(String str, int i) {
    }

    public static EnumC32436FKd valueOf(String str) {
        return (EnumC32436FKd) Enum.valueOf(EnumC32436FKd.class, str);
    }

    public static EnumC32436FKd[] values() {
        return (EnumC32436FKd[]) A01.clone();
    }
}
