package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC681338p {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC681338p[] A01;
    public static final EnumC681338p A02;
    public static final EnumC681338p A03;
    public static final EnumC681338p A04;
    public static final EnumC681338p A05;
    public final EnumC34121dP type;

    static {
        EnumC681338p enumC681338p = new EnumC681338p(EnumC34121dP.A02, "BACK", 0);
        A02 = enumC681338p;
        EnumC681338p enumC681338p2 = new EnumC681338p(EnumC34121dP.A04, "DOWN", 1);
        A04 = enumC681338p2;
        EnumC681338p enumC681338p3 = new EnumC681338p(EnumC34121dP.A03, "CLOSE", 2);
        A03 = enumC681338p3;
        EnumC681338p enumC681338p4 = new EnumC681338p(EnumC34121dP.A05, "MORE", 3);
        A05 = enumC681338p4;
        EnumC681338p[] enumC681338pArr = {enumC681338p, enumC681338p2, enumC681338p3, enumC681338p4};
        A01 = enumC681338pArr;
        A00 = AbstractC269016z.A00(enumC681338pArr);
    }

    public EnumC681338p(EnumC34121dP enumC34121dP, String str, int i) {
        this.type = enumC34121dP;
    }

    public static EnumC681338p valueOf(String str) {
        return (EnumC681338p) Enum.valueOf(EnumC681338p.class, str);
    }

    public static EnumC681338p[] values() {
        return (EnumC681338p[]) A01.clone();
    }
}
