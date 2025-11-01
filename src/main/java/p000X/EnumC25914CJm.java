package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25914CJm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25914CJm[] A01;
    public static final EnumC25914CJm A02;
    public static final EnumC25914CJm A03;
    public static final EnumC25914CJm A04;
    public static final EnumC25914CJm A05;

    static {
        EnumC25914CJm enumC25914CJm = new EnumC25914CJm("NONE", 0);
        A04 = enumC25914CJm;
        EnumC25914CJm enumC25914CJm2 = new EnumC25914CJm("GROW_YOUR_COMMUNITY", 1);
        A03 = enumC25914CJm2;
        EnumC25914CJm enumC25914CJm3 = new EnumC25914CJm("COMMUNITY_INTRO", 2);
        A02 = enumC25914CJm3;
        EnumC25914CJm enumC25914CJm4 = new EnumC25914CJm("UPDATE_COMMUNITY_INFO", 3);
        A05 = enumC25914CJm4;
        EnumC25914CJm[] enumC25914CJmArr = {enumC25914CJm, enumC25914CJm2, enumC25914CJm3, enumC25914CJm4};
        A01 = enumC25914CJmArr;
        A00 = AbstractC269016z.A00(enumC25914CJmArr);
    }

    public EnumC25914CJm(String str, int i) {
    }

    public static EnumC25914CJm valueOf(String str) {
        return (EnumC25914CJm) Enum.valueOf(EnumC25914CJm.class, str);
    }

    public static EnumC25914CJm[] values() {
        return (EnumC25914CJm[]) A01.clone();
    }
}
