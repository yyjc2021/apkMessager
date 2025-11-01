package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39872IwH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39872IwH[] A01;
    public static final EnumC39872IwH A02;
    public static final EnumC39872IwH A03;
    public final float multiplier;

    static {
        EnumC39872IwH enumC39872IwH = new EnumC39872IwH("UP", 0, 1.0f);
        A03 = enumC39872IwH;
        EnumC39872IwH enumC39872IwH2 = new EnumC39872IwH("DOWN", 1, -1.0f);
        A02 = enumC39872IwH2;
        EnumC39872IwH[] enumC39872IwHArr = {enumC39872IwH, enumC39872IwH2};
        A01 = enumC39872IwHArr;
        A00 = AbstractC269016z.A00(enumC39872IwHArr);
    }

    public EnumC39872IwH(String str, int i, float f) {
        this.multiplier = f;
    }

    public static EnumC39872IwH valueOf(String str) {
        return (EnumC39872IwH) Enum.valueOf(EnumC39872IwH.class, str);
    }

    public static EnumC39872IwH[] values() {
        return (EnumC39872IwH[]) A01.clone();
    }
}
