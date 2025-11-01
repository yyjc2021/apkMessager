package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ix4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39921Ix4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39921Ix4[] A01;
    public static final EnumC39921Ix4 A02;
    public static final EnumC39921Ix4 A03;
    public static final EnumC39921Ix4 A04;
    public static final EnumC39921Ix4 A05;
    public final EnumC39843Ivo size;
    public final EnumC39922Ix5 weight = EnumC39922Ix5.A02;

    static {
        EnumC39921Ix4 enumC39921Ix4 = new EnumC39921Ix4(EnumC39843Ivo.A05, "PAGE", 0);
        A04 = enumC39921Ix4;
        EnumC39921Ix4 enumC39921Ix42 = new EnumC39921Ix4(EnumC39843Ivo.A06, "SECTION", 1);
        A05 = enumC39921Ix42;
        EnumC39921Ix4 enumC39921Ix43 = new EnumC39921Ix4(EnumC39843Ivo.A07, "CARD", 2);
        A02 = enumC39921Ix43;
        EnumC39921Ix4 enumC39921Ix44 = new EnumC39921Ix4(EnumC39843Ivo.A08, "CONTENT", 3);
        A03 = enumC39921Ix44;
        EnumC39921Ix4[] enumC39921Ix4Arr = {enumC39921Ix4, enumC39921Ix42, enumC39921Ix43, enumC39921Ix44, new EnumC39921Ix4(EnumC39843Ivo.A0A, "LABEL", 4)};
        A01 = enumC39921Ix4Arr;
        A00 = AbstractC269016z.A00(enumC39921Ix4Arr);
    }

    public EnumC39921Ix4(EnumC39843Ivo enumC39843Ivo, String str, int i) {
        this.size = enumC39843Ivo;
    }

    public static EnumC39921Ix4 valueOf(String str) {
        return (EnumC39921Ix4) Enum.valueOf(EnumC39921Ix4.class, str);
    }

    public static EnumC39921Ix4[] values() {
        return (EnumC39921Ix4[]) A01.clone();
    }
}
