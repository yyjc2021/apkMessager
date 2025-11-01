package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25959CLf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25959CLf[] A01;
    public static final EnumC25959CLf A02;
    public static final EnumC25959CLf A03;
    public static final EnumC25959CLf A04;
    public static final EnumC25959CLf A05;
    public static final EnumC25959CLf A06;
    public static final EnumC25959CLf A07;
    public static final EnumC25959CLf A08;
    public final String displayName;

    /* renamed from: id */
    public final int f1145id;

    static {
        EnumC25959CLf enumC25959CLf = new EnumC25959CLf("LIST", 0, 10, "List");
        A02 = enumC25959CLf;
        EnumC25959CLf enumC25959CLf2 = new EnumC25959CLf("LIST_SUBTITLES_ONLY_ONE_LINE", 1, 20, "List (1 line subtitles only)");
        A03 = enumC25959CLf2;
        EnumC25959CLf enumC25959CLf3 = new EnumC25959CLf("LIST_SUBTITLES_ONLY_TWO_LINE", 2, 30, "List (2 line subtitles only)");
        A05 = enumC25959CLf3;
        EnumC25959CLf enumC25959CLf4 = new EnumC25959CLf("LIST_SUBTITLES_ONLY_THREE_LINE", 3, 40, "List (3 line subtitles only)");
        A04 = enumC25959CLf4;
        EnumC25959CLf enumC25959CLf5 = new EnumC25959CLf("LIST_TITLES_ONLY", 4, 50, "List (titles only)");
        A06 = enumC25959CLf5;
        EnumC25959CLf enumC25959CLf6 = new EnumC25959CLf("SUBTITLE", 5, 60, "Subtitle");
        A07 = enumC25959CLf6;
        EnumC25959CLf enumC25959CLf7 = new EnumC25959CLf("SUBTITLE_WITH_LIST", 6, 70, "Subtitle + List");
        A08 = enumC25959CLf7;
        EnumC25959CLf[] enumC25959CLfArr = {enumC25959CLf, enumC25959CLf2, enumC25959CLf3, enumC25959CLf4, enumC25959CLf5, enumC25959CLf6, enumC25959CLf7, new EnumC25959CLf("EDGE_TO_EDGE_ILLUSTRATION", 7, 80, "Edge-to-edge illustration")};
        A01 = enumC25959CLfArr;
        A00 = AbstractC269016z.A00(enumC25959CLfArr);
    }

    public EnumC25959CLf(String str, int i, int i2, String str2) {
        this.f1145id = i2;
        this.displayName = str2;
    }

    public static EnumC25959CLf valueOf(String str) {
        return (EnumC25959CLf) Enum.valueOf(EnumC25959CLf.class, str);
    }

    public static EnumC25959CLf[] values() {
        return (EnumC25959CLf[]) A01.clone();
    }
}
