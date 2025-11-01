package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39745IuE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39745IuE[] A01;
    public static final EnumC39745IuE A02;
    public static final EnumC39745IuE A03;

    static {
        EnumC39745IuE enumC39745IuE = new EnumC39745IuE("BASIC", 0);
        A03 = enumC39745IuE;
        EnumC39745IuE enumC39745IuE2 = new EnumC39745IuE("ADVANCED", 1);
        A02 = enumC39745IuE2;
        EnumC39745IuE[] enumC39745IuEArr = {enumC39745IuE, enumC39745IuE2};
        A01 = enumC39745IuEArr;
        A00 = AbstractC269016z.A00(enumC39745IuEArr);
    }

    public EnumC39745IuE(String str, int i) {
    }

    public static EnumC39745IuE valueOf(String str) {
        return (EnumC39745IuE) Enum.valueOf(EnumC39745IuE.class, str);
    }

    public static EnumC39745IuE[] values() {
        return (EnumC39745IuE[]) A01.clone();
    }
}
