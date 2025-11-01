package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25966CLm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25966CLm[] A01;
    public static final EnumC25966CLm A02;
    public static final EnumC25966CLm A03;
    public final int contentDescriptionResId;
    public final EnumC34131dQ iconName;
    public final EnumC45771zl iconSize;
    public final int iconSizeDp = 32;

    static {
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0h;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        EnumC25966CLm enumC25966CLm = new EnumC25966CLm(enumC34131dQ, enumC45771zl, "BACK", 0, 2132019039);
        A02 = enumC25966CLm;
        EnumC25966CLm enumC25966CLm2 = new EnumC25966CLm(EnumC34131dQ.A2J, enumC45771zl, "CLOSE", 1, 2132020105);
        A03 = enumC25966CLm2;
        EnumC25966CLm[] enumC25966CLmArr = {enumC25966CLm, enumC25966CLm2};
        A01 = enumC25966CLmArr;
        A00 = AbstractC269016z.A00(enumC25966CLmArr);
    }

    public EnumC25966CLm(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, String str, int i, int i2) {
        this.contentDescriptionResId = i2;
        this.iconName = enumC34131dQ;
        this.iconSize = enumC45771zl;
    }

    public static EnumC25966CLm valueOf(String str) {
        return (EnumC25966CLm) Enum.valueOf(EnumC25966CLm.class, str);
    }

    public static EnumC25966CLm[] values() {
        return (EnumC25966CLm[]) A01.clone();
    }
}
