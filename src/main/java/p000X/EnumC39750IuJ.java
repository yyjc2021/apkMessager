package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39750IuJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39750IuJ[] A01;
    public static final EnumC39750IuJ A02;
    public static final EnumC39750IuJ A03;

    static {
        EnumC39750IuJ enumC39750IuJ = new EnumC39750IuJ("CIRCLE", 0);
        A02 = enumC39750IuJ;
        EnumC39750IuJ enumC39750IuJ2 = new EnumC39750IuJ("STAR", 1);
        A03 = enumC39750IuJ2;
        EnumC39750IuJ[] enumC39750IuJArr = {enumC39750IuJ, enumC39750IuJ2};
        A01 = enumC39750IuJArr;
        A00 = AbstractC269016z.A00(enumC39750IuJArr);
    }

    public EnumC39750IuJ(String str, int i) {
    }

    public static EnumC39750IuJ valueOf(String str) {
        return (EnumC39750IuJ) Enum.valueOf(EnumC39750IuJ.class, str);
    }

    public static EnumC39750IuJ[] values() {
        return (EnumC39750IuJ[]) A01.clone();
    }
}
