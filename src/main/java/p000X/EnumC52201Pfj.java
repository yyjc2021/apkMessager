package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52201Pfj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52201Pfj[] A01;
    public static final EnumC52201Pfj A02;
    public static final EnumC52201Pfj A03;
    public static final EnumC52201Pfj A04;
    public static final EnumC52201Pfj A05;
    public static final EnumC52201Pfj A06;
    public static final EnumC52201Pfj A07;
    public static final EnumC52201Pfj A08;
    public static final EnumC52201Pfj A09;
    public static final EnumC52201Pfj A0A;
    public final EnumC52253Piy foaSurface;

    static {
        EnumC52201Pfj enumC52201Pfj = new EnumC52201Pfj(EnumC52253Piy.FEED, "FEED", 0);
        A02 = enumC52201Pfj;
        EnumC52201Pfj enumC52201Pfj2 = new EnumC52201Pfj(EnumC52253Piy.GROUP, "GROUP", 1);
        A03 = enumC52201Pfj2;
        EnumC52201Pfj enumC52201Pfj3 = new EnumC52201Pfj(EnumC52253Piy.LIGHTBOX, "LIGHTBOX", 2);
        A04 = enumC52201Pfj3;
        EnumC52201Pfj enumC52201Pfj4 = new EnumC52201Pfj(EnumC52253Piy.MESSAGE, "MESSAGE", 3);
        A05 = enumC52201Pfj4;
        EnumC52201Pfj enumC52201Pfj5 = new EnumC52201Pfj(EnumC52253Piy.REEL, "REEL", 4);
        A06 = enumC52201Pfj5;
        EnumC52201Pfj enumC52201Pfj6 = new EnumC52201Pfj(EnumC52253Piy.REEL_IN_FEED, "REEL_IN_FEED", 5);
        A07 = enumC52201Pfj6;
        EnumC52201Pfj enumC52201Pfj7 = new EnumC52201Pfj(EnumC52253Piy.STORY, "STORY", 6);
        A08 = enumC52201Pfj7;
        EnumC52201Pfj enumC52201Pfj8 = new EnumC52201Pfj(EnumC52253Piy.STORY_IN_FEED, "STORY_IN_FEED", 7);
        A09 = enumC52201Pfj8;
        EnumC52201Pfj enumC52201Pfj9 = new EnumC52201Pfj(EnumC52253Piy.STORY_RING, "STORY_RING", 8);
        A0A = enumC52201Pfj9;
        EnumC52201Pfj[] enumC52201PfjArr = {enumC52201Pfj, enumC52201Pfj2, enumC52201Pfj3, enumC52201Pfj4, enumC52201Pfj5, enumC52201Pfj6, enumC52201Pfj7, enumC52201Pfj8, enumC52201Pfj9, new EnumC52201Pfj(EnumC52253Piy.UNCLASSIFIED, "UNCLASSIFIED", 9)};
        A01 = enumC52201PfjArr;
        A00 = AbstractC269016z.A00(enumC52201PfjArr);
    }

    public EnumC52201Pfj(EnumC52253Piy enumC52253Piy, String str, int i) {
        this.foaSurface = enumC52253Piy;
    }

    public static EnumC52201Pfj valueOf(String str) {
        return (EnumC52201Pfj) Enum.valueOf(EnumC52201Pfj.class, str);
    }

    public static EnumC52201Pfj[] values() {
        return (EnumC52201Pfj[]) A01.clone();
    }
}
