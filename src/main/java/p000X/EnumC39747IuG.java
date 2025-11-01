package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39747IuG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39747IuG[] A01;
    public static final EnumC39747IuG A02;
    public static final EnumC39747IuG A03;

    static {
        EnumC39747IuG enumC39747IuG = new EnumC39747IuG("NotStarted", 0);
        A02 = enumC39747IuG;
        EnumC39747IuG enumC39747IuG2 = new EnumC39747IuG("Started", 1);
        A03 = enumC39747IuG2;
        EnumC39747IuG[] enumC39747IuGArr = {enumC39747IuG, enumC39747IuG2, new EnumC39747IuG("Paused", 2)};
        A01 = enumC39747IuGArr;
        A00 = AbstractC269016z.A00(enumC39747IuGArr);
    }

    public EnumC39747IuG(String str, int i) {
    }

    public static EnumC39747IuG valueOf(String str) {
        return (EnumC39747IuG) Enum.valueOf(EnumC39747IuG.class, str);
    }

    public static EnumC39747IuG[] values() {
        return (EnumC39747IuG[]) A01.clone();
    }
}
