package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25925CJx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25925CJx[] A01;
    public static final EnumC25925CJx A02;
    public static final EnumC25925CJx A03;
    public static final EnumC25925CJx A04;
    public static final EnumC25925CJx A05;

    static {
        EnumC25925CJx enumC25925CJx = new EnumC25925CJx("NONE", 0);
        A04 = enumC25925CJx;
        EnumC25925CJx enumC25925CJx2 = new EnumC25925CJx("CLEAR_TEXT", 1);
        A02 = enumC25925CJx2;
        EnumC25925CJx enumC25925CJx3 = new EnumC25925CJx("PASSWORD_TOGGLE", 2);
        A05 = enumC25925CJx3;
        EnumC25925CJx enumC25925CJx4 = new EnumC25925CJx("CUSTOM", 3);
        A03 = enumC25925CJx4;
        EnumC25925CJx[] enumC25925CJxArr = {enumC25925CJx, enumC25925CJx2, enumC25925CJx3, enumC25925CJx4};
        A01 = enumC25925CJxArr;
        A00 = AbstractC269016z.A00(enumC25925CJxArr);
    }

    public EnumC25925CJx(String str, int i) {
    }

    public static EnumC25925CJx valueOf(String str) {
        return (EnumC25925CJx) Enum.valueOf(EnumC25925CJx.class, str);
    }

    public static EnumC25925CJx[] values() {
        return (EnumC25925CJx[]) A01.clone();
    }
}
