package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39889IwY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39889IwY[] A01;
    public static final EnumC39889IwY A02;
    public static final EnumC39889IwY A03;
    public static final EnumC39889IwY A04;
    public static final EnumC39889IwY A05;
    public final int level;

    static {
        EnumC39889IwY enumC39889IwY = new EnumC39889IwY("H1", 0, 1);
        A02 = enumC39889IwY;
        EnumC39889IwY enumC39889IwY2 = new EnumC39889IwY("H2", 1, 2);
        A03 = enumC39889IwY2;
        EnumC39889IwY enumC39889IwY3 = new EnumC39889IwY("H3", 2, 3);
        A04 = enumC39889IwY3;
        EnumC39889IwY enumC39889IwY4 = new EnumC39889IwY("H4", 3, 4);
        A05 = enumC39889IwY4;
        EnumC39889IwY[] enumC39889IwYArr = {enumC39889IwY, enumC39889IwY2, enumC39889IwY3, enumC39889IwY4};
        A01 = enumC39889IwYArr;
        A00 = AbstractC269016z.A00(enumC39889IwYArr);
    }

    public EnumC39889IwY(String str, int i, int i2) {
        this.level = i2;
    }

    public static EnumC39889IwY valueOf(String str) {
        return (EnumC39889IwY) Enum.valueOf(EnumC39889IwY.class, str);
    }

    public static EnumC39889IwY[] values() {
        return (EnumC39889IwY[]) A01.clone();
    }
}
