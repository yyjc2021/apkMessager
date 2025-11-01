package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39886IwV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39886IwV[] A01;
    public static final EnumC39886IwV A02;
    public static final EnumC39886IwV A03;
    public static final EnumC39886IwV A04;
    public static final EnumC39886IwV A05;
    public final String text;

    static {
        EnumC39886IwV enumC39886IwV = new EnumC39886IwV("LEFT", 0, "LEFT");
        A03 = enumC39886IwV;
        EnumC39886IwV enumC39886IwV2 = new EnumC39886IwV("UP", 1, "UP");
        A05 = enumC39886IwV2;
        EnumC39886IwV enumC39886IwV3 = new EnumC39886IwV("RIGHT", 2, "RIGHT");
        A04 = enumC39886IwV3;
        EnumC39886IwV enumC39886IwV4 = new EnumC39886IwV("DOWN", 3, "DOWN");
        A02 = enumC39886IwV4;
        EnumC39886IwV[] enumC39886IwVArr = {enumC39886IwV, enumC39886IwV2, enumC39886IwV3, enumC39886IwV4};
        A01 = enumC39886IwVArr;
        A00 = AbstractC269016z.A00(enumC39886IwVArr);
    }

    public EnumC39886IwV(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC39886IwV valueOf(String str) {
        return (EnumC39886IwV) Enum.valueOf(EnumC39886IwV.class, str);
    }

    public static EnumC39886IwV[] values() {
        return (EnumC39886IwV[]) A01.clone();
    }
}
