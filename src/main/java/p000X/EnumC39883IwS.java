package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39883IwS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39883IwS[] A01;
    public static final EnumC39883IwS A02;
    public static final EnumC39883IwS A03;
    public static final EnumC39883IwS A04;
    public static final EnumC39883IwS A05;
    public final int value;

    static {
        EnumC39883IwS enumC39883IwS = new EnumC39883IwS("VERBOSE", 0, 0);
        A04 = enumC39883IwS;
        EnumC39883IwS enumC39883IwS2 = new EnumC39883IwS("INFO", 1, 1);
        A03 = enumC39883IwS2;
        EnumC39883IwS enumC39883IwS3 = new EnumC39883IwS("WARNING", 2, 2);
        A05 = enumC39883IwS3;
        EnumC39883IwS enumC39883IwS4 = new EnumC39883IwS("ERROR", 3, 3);
        A02 = enumC39883IwS4;
        EnumC39883IwS[] enumC39883IwSArr = {enumC39883IwS, enumC39883IwS2, enumC39883IwS3, enumC39883IwS4, new EnumC39883IwS("FATAL", 4, 4)};
        A01 = enumC39883IwSArr;
        A00 = AbstractC269016z.A00(enumC39883IwSArr);
    }

    public EnumC39883IwS(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC39883IwS valueOf(String str) {
        return (EnumC39883IwS) Enum.valueOf(EnumC39883IwS.class, str);
    }

    public static EnumC39883IwS[] values() {
        return (EnumC39883IwS[]) A01.clone();
    }
}
