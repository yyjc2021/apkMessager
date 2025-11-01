package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39895Iwe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39895Iwe[] A01;
    public static final EnumC39895Iwe A02;
    public static final EnumC39895Iwe A03;
    public static final EnumC39895Iwe A04;
    public static final EnumC39895Iwe A05;
    public static final EnumC39895Iwe A06;
    public static final EnumC39895Iwe A07;
    public final String value;

    static {
        EnumC39895Iwe enumC39895Iwe = new EnumC39895Iwe("EDGE_LEFT", 0, "edge_left");
        A03 = enumC39895Iwe;
        EnumC39895Iwe enumC39895Iwe2 = new EnumC39895Iwe("EDGE_RIGHT", 1, "edge_right");
        A04 = enumC39895Iwe2;
        EnumC39895Iwe enumC39895Iwe3 = new EnumC39895Iwe("INSET_LEFT", 2, "inset_left");
        A06 = enumC39895Iwe3;
        EnumC39895Iwe enumC39895Iwe4 = new EnumC39895Iwe("INSET_RIGHT", 3, "inset_right");
        A07 = enumC39895Iwe4;
        EnumC39895Iwe enumC39895Iwe5 = new EnumC39895Iwe("EDGE_TOP", 4, "edge_top");
        A05 = enumC39895Iwe5;
        EnumC39895Iwe enumC39895Iwe6 = new EnumC39895Iwe("EDGE_BOTTOM", 5, "edge_bottom");
        A02 = enumC39895Iwe6;
        EnumC39895Iwe[] enumC39895IweArr = {enumC39895Iwe, enumC39895Iwe2, enumC39895Iwe3, enumC39895Iwe4, enumC39895Iwe5, enumC39895Iwe6};
        A01 = enumC39895IweArr;
        A00 = AbstractC269016z.A00(enumC39895IweArr);
    }

    public EnumC39895Iwe(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC39895Iwe valueOf(String str) {
        return (EnumC39895Iwe) Enum.valueOf(EnumC39895Iwe.class, str);
    }

    public static EnumC39895Iwe[] values() {
        return (EnumC39895Iwe[]) A01.clone();
    }
}
