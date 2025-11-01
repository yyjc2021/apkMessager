package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32456FKy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32456FKy[] A01;
    public static final EnumC32456FKy A02;
    public static final EnumC32456FKy A03;
    public static final EnumC32456FKy A04;
    public static final EnumC32456FKy A05;
    public static final EnumC32456FKy A06;

    static {
        EnumC32456FKy enumC32456FKy = new EnumC32456FKy("SETTINGS", 0);
        A06 = enumC32456FKy;
        EnumC32456FKy enumC32456FKy2 = new EnumC32456FKy("QP", 1);
        A05 = enumC32456FKy2;
        EnumC32456FKy enumC32456FKy3 = new EnumC32456FKy("NUX", 2);
        A04 = enumC32456FKy3;
        EnumC32456FKy enumC32456FKy4 = new EnumC32456FKy("CHATBOT", 3);
        A03 = enumC32456FKy4;
        EnumC32456FKy enumC32456FKy5 = new EnumC32456FKy("CALL_SUMMARY_NUX", 4);
        A02 = enumC32456FKy5;
        EnumC32456FKy[] enumC32456FKyArr = {enumC32456FKy, enumC32456FKy2, enumC32456FKy3, enumC32456FKy4, enumC32456FKy5};
        A01 = enumC32456FKyArr;
        A00 = AbstractC269016z.A00(enumC32456FKyArr);
    }

    public EnumC32456FKy(String str, int i) {
    }

    public static EnumC32456FKy valueOf(String str) {
        return (EnumC32456FKy) Enum.valueOf(EnumC32456FKy.class, str);
    }

    public static EnumC32456FKy[] values() {
        return (EnumC32456FKy[]) A01.clone();
    }
}
