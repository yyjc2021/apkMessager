package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC94054aj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC94054aj[] A01;
    public static final EnumC94054aj A02;
    public static final EnumC94054aj A03;

    static {
        EnumC94054aj enumC94054aj = new EnumC94054aj("DEFAULT", 0);
        A02 = enumC94054aj;
        EnumC94054aj enumC94054aj2 = new EnumC94054aj("LOADING", 1);
        A03 = enumC94054aj2;
        EnumC94054aj[] enumC94054ajArr = {enumC94054aj, enumC94054aj2};
        A01 = enumC94054ajArr;
        A00 = AbstractC269016z.A00(enumC94054ajArr);
    }

    public EnumC94054aj(String str, int i) {
    }

    public static EnumC94054aj valueOf(String str) {
        return (EnumC94054aj) Enum.valueOf(EnumC94054aj.class, str);
    }

    public static EnumC94054aj[] values() {
        return (EnumC94054aj[]) A01.clone();
    }
}
