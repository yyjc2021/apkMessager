package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC44251wz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC44251wz[] A01;
    public static final EnumC44251wz A02;
    public static final EnumC44251wz A03;
    public static final EnumC44251wz A04;

    static {
        EnumC44251wz enumC44251wz = new EnumC44251wz("NoWrap", 0);
        A04 = enumC44251wz;
        EnumC44251wz enumC44251wz2 = new EnumC44251wz("MatchFirstChild", 1);
        A03 = enumC44251wz2;
        EnumC44251wz enumC44251wz3 = new EnumC44251wz("Dynamic", 2);
        A02 = enumC44251wz3;
        EnumC44251wz[] enumC44251wzArr = {enumC44251wz, enumC44251wz2, enumC44251wz3};
        A01 = enumC44251wzArr;
        A00 = AbstractC269016z.A00(enumC44251wzArr);
    }

    public EnumC44251wz(String str, int i) {
    }

    public static EnumC44251wz valueOf(String str) {
        return (EnumC44251wz) Enum.valueOf(EnumC44251wz.class, str);
    }

    public static EnumC44251wz[] values() {
        return (EnumC44251wz[]) A01.clone();
    }
}
