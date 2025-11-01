package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC58082it {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC58082it[] A01;
    public static final EnumC58082it A02;
    public static final EnumC58082it A03;
    public static final EnumC58082it A04;
    public static final EnumC58082it A05;
    public final int value;

    static {
        EnumC58082it enumC58082it = new EnumC58082it("DISCONNECTED", 0, 0);
        A05 = enumC58082it;
        EnumC58082it enumC58082it2 = new EnumC58082it("CONNECTING", 1, 1);
        A04 = enumC58082it2;
        EnumC58082it enumC58082it3 = new EnumC58082it("CONNECTED", 2, 2);
        A02 = enumC58082it3;
        EnumC58082it enumC58082it4 = new EnumC58082it("CONNECTED_AND_ACK", 3, 3);
        A03 = enumC58082it4;
        EnumC58082it[] enumC58082itArr = {enumC58082it, enumC58082it2, enumC58082it3, enumC58082it4};
        A01 = enumC58082itArr;
        A00 = AbstractC269016z.A00(enumC58082itArr);
    }

    public EnumC58082it(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC58082it valueOf(String str) {
        return (EnumC58082it) Enum.valueOf(EnumC58082it.class, str);
    }

    public static EnumC58082it[] values() {
        return (EnumC58082it[]) A01.clone();
    }
}
