package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25967CLn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25967CLn[] A01;
    public static final EnumC25967CLn A02;
    public static final EnumC25967CLn A03;
    public static final EnumC25967CLn A04;
    public final String contentCategory;
    public final EnumC34131dQ icon;
    public final String loggingName;
    public final int tabTitle;

    static {
        EnumC25967CLn enumC25967CLn = new EnumC25967CLn(EnumC34131dQ.A4M, "LIKED_POSTS", "LIKED", "ig_liked", 0, 2132032162);
        A02 = enumC25967CLn;
        EnumC25967CLn enumC25967CLn2 = new EnumC25967CLn(EnumC34131dQ.A1B, "SAVED_POSTS", "SAVED", "ig_saved", 1, 2132032163);
        A03 = enumC25967CLn2;
        EnumC25967CLn enumC25967CLn3 = new EnumC25967CLn(EnumC34131dQ.A2A, "SUGGESTED_POSTS", "SUGGESTED", "ig_suggested", 2, 2132032164);
        A04 = enumC25967CLn3;
        EnumC25967CLn[] enumC25967CLnArr = {enumC25967CLn, enumC25967CLn2, enumC25967CLn3};
        A01 = enumC25967CLnArr;
        A00 = AbstractC269016z.A00(enumC25967CLnArr);
    }

    public EnumC25967CLn(EnumC34131dQ enumC34131dQ, String str, String str2, String str3, int i, int i2) {
        this.tabTitle = i2;
        this.icon = enumC34131dQ;
        this.contentCategory = str2;
        this.loggingName = str3;
    }

    public static EnumC25967CLn valueOf(String str) {
        return (EnumC25967CLn) Enum.valueOf(EnumC25967CLn.class, str);
    }

    public static EnumC25967CLn[] values() {
        return (EnumC25967CLn[]) A01.clone();
    }
}
