package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iug, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39773Iug {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39773Iug[] A01;
    public static final EnumC39773Iug A02;
    public static final EnumC39773Iug A03;
    public static final EnumC39773Iug A04;

    static {
        EnumC39773Iug enumC39773Iug = new EnumC39773Iug("INLINE_TEXT", 0);
        A03 = enumC39773Iug;
        EnumC39773Iug enumC39773Iug2 = new EnumC39773Iug("IN_BANNER", 1);
        A04 = enumC39773Iug2;
        EnumC39773Iug enumC39773Iug3 = new EnumC39773Iug("HIDDEN", 2);
        A02 = enumC39773Iug3;
        EnumC39773Iug[] enumC39773IugArr = {enumC39773Iug, enumC39773Iug2, enumC39773Iug3};
        A01 = enumC39773IugArr;
        A00 = AbstractC269016z.A00(enumC39773IugArr);
    }

    public EnumC39773Iug(String str, int i) {
    }

    public static EnumC39773Iug valueOf(String str) {
        return (EnumC39773Iug) Enum.valueOf(EnumC39773Iug.class, str);
    }

    public static EnumC39773Iug[] values() {
        return (EnumC39773Iug[]) A01.clone();
    }
}
