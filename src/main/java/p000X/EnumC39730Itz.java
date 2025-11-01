package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Itz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39730Itz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39730Itz[] A01;
    public static final EnumC39730Itz A02;
    public static final EnumC39730Itz A03;

    static {
        EnumC39730Itz enumC39730Itz = new EnumC39730Itz("RED", 0);
        A03 = enumC39730Itz;
        EnumC39730Itz enumC39730Itz2 = new EnumC39730Itz("BLUE", 1);
        A02 = enumC39730Itz2;
        EnumC39730Itz[] enumC39730ItzArr = {enumC39730Itz, enumC39730Itz2};
        A01 = enumC39730ItzArr;
        A00 = AbstractC269016z.A00(enumC39730ItzArr);
    }

    public EnumC39730Itz(String str, int i) {
    }

    public static EnumC39730Itz valueOf(String str) {
        return (EnumC39730Itz) Enum.valueOf(EnumC39730Itz.class, str);
    }

    public static EnumC39730Itz[] values() {
        return (EnumC39730Itz[]) A01.clone();
    }
}
