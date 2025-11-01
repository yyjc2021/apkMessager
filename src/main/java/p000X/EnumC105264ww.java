package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC105264ww {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC105264ww[] A01;
    public static final EnumC105264ww A02;
    public final String value = "QUICKSNAP";

    static {
        EnumC105264ww enumC105264ww = new EnumC105264ww();
        A02 = enumC105264ww;
        EnumC105264ww[] enumC105264wwArr = {enumC105264ww};
        A01 = enumC105264wwArr;
        A00 = AbstractC269016z.A00(enumC105264wwArr);
    }

    public static EnumC105264ww valueOf(String str) {
        return (EnumC105264ww) Enum.valueOf(EnumC105264ww.class, str);
    }

    public static EnumC105264ww[] values() {
        return (EnumC105264ww[]) A01.clone();
    }
}
