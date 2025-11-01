package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39764IuX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39764IuX[] A01;
    public static final EnumC39764IuX A02;
    public static final EnumC39764IuX A03;
    public static final EnumC39764IuX A04;

    static {
        EnumC39764IuX enumC39764IuX = new EnumC39764IuX("GPS", 0);
        A02 = enumC39764IuX;
        EnumC39764IuX enumC39764IuX2 = new EnumC39764IuX("RADIO", 1);
        A03 = enumC39764IuX2;
        EnumC39764IuX enumC39764IuX3 = new EnumC39764IuX("WAKELOCK", 2);
        A04 = enumC39764IuX3;
        EnumC39764IuX[] enumC39764IuXArr = {enumC39764IuX, enumC39764IuX2, enumC39764IuX3};
        A01 = enumC39764IuXArr;
        A00 = AbstractC269016z.A00(enumC39764IuXArr);
    }

    public EnumC39764IuX(String str, int i) {
    }

    public static EnumC39764IuX valueOf(String str) {
        return (EnumC39764IuX) Enum.valueOf(EnumC39764IuX.class, str);
    }

    public static EnumC39764IuX[] values() {
        return (EnumC39764IuX[]) A01.clone();
    }
}
