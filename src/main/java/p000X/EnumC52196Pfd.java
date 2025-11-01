package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52196Pfd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52196Pfd[] A01;
    public static final EnumC52196Pfd A02;
    public static final EnumC52196Pfd A03;
    public static final EnumC52196Pfd A04;
    public static final EnumC52196Pfd A05;
    public static final EnumC52196Pfd A06;
    public static final EnumC52196Pfd A07;
    public static final EnumC52196Pfd A08;
    public final int code;

    static {
        EnumC52196Pfd enumC52196Pfd = new EnumC52196Pfd("CLOSED", 0, 0);
        A03 = enumC52196Pfd;
        EnumC52196Pfd enumC52196Pfd2 = new EnumC52196Pfd("LOST", 1, 1);
        A05 = enumC52196Pfd2;
        EnumC52196Pfd enumC52196Pfd3 = new EnumC52196Pfd("ENCRYPTION_FAILED", 2, 2);
        A04 = enumC52196Pfd3;
        EnumC52196Pfd enumC52196Pfd4 = new EnumC52196Pfd("SETUP_FAILED", 3, 3);
        A07 = enumC52196Pfd4;
        EnumC52196Pfd enumC52196Pfd5 = new EnumC52196Pfd("AUTHENTICATION_FAILED", 4, 4);
        A02 = enumC52196Pfd5;
        EnumC52196Pfd enumC52196Pfd6 = new EnumC52196Pfd("PEER_AUTHENTICATION_FAILED", 5, 5);
        A06 = enumC52196Pfd6;
        EnumC52196Pfd enumC52196Pfd7 = new EnumC52196Pfd("UNSUPPORTED_TYPE", 6, 6);
        A08 = enumC52196Pfd7;
        EnumC52196Pfd[] enumC52196PfdArr = {enumC52196Pfd, enumC52196Pfd2, enumC52196Pfd3, enumC52196Pfd4, enumC52196Pfd5, enumC52196Pfd6, enumC52196Pfd7};
        A01 = enumC52196PfdArr;
        A00 = AbstractC269016z.A00(enumC52196PfdArr);
    }

    public EnumC52196Pfd(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumC52196Pfd valueOf(String str) {
        return (EnumC52196Pfd) Enum.valueOf(EnumC52196Pfd.class, str);
    }

    public static EnumC52196Pfd[] values() {
        return (EnumC52196Pfd[]) A01.clone();
    }
}
