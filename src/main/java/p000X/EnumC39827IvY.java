package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39827IvY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39827IvY[] A01;
    public static final EnumC39827IvY A02;
    public static final EnumC39827IvY A03;
    public static final EnumC39827IvY A04;
    public static final EnumC39827IvY A05;
    public static final EnumC39827IvY A06;
    public static final EnumC39827IvY A07;

    static {
        EnumC39827IvY enumC39827IvY = new EnumC39827IvY("REMOVED", 0);
        A07 = enumC39827IvY;
        EnumC39827IvY enumC39827IvY2 = new EnumC39827IvY("DISCONNECTED", 1);
        A03 = enumC39827IvY2;
        EnumC39827IvY enumC39827IvY3 = new EnumC39827IvY("CONNECTING", 2);
        A02 = enumC39827IvY3;
        EnumC39827IvY enumC39827IvY4 = new EnumC39827IvY("LOW", 3);
        A05 = enumC39827IvY4;
        EnumC39827IvY enumC39827IvY5 = new EnumC39827IvY("MEDIUM", 4);
        A06 = enumC39827IvY5;
        EnumC39827IvY enumC39827IvY6 = new EnumC39827IvY("HIGH", 5);
        A04 = enumC39827IvY6;
        EnumC39827IvY[] enumC39827IvYArr = {enumC39827IvY, enumC39827IvY2, enumC39827IvY3, enumC39827IvY4, enumC39827IvY5, enumC39827IvY6};
        A01 = enumC39827IvYArr;
        A00 = AbstractC269016z.A00(enumC39827IvYArr);
    }

    public EnumC39827IvY(String str, int i) {
    }

    public static EnumC39827IvY valueOf(String str) {
        return (EnumC39827IvY) Enum.valueOf(EnumC39827IvY.class, str);
    }

    public static EnumC39827IvY[] values() {
        return (EnumC39827IvY[]) A01.clone();
    }
}
