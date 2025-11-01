package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39821IvS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39821IvS[] A01;
    public static final EnumC39821IvS A02;
    public static final EnumC39821IvS A03;
    public static final EnumC39821IvS A04;
    public static final EnumC39821IvS A05;
    public static final EnumC39821IvS A06;
    public static final EnumC39821IvS A07;

    static {
        EnumC39821IvS enumC39821IvS = new EnumC39821IvS("COMMENT_COMPOSER", 0);
        A03 = enumC39821IvS;
        EnumC39821IvS enumC39821IvS2 = new EnumC39821IvS("MESSAGE_REPLY", 1);
        A04 = enumC39821IvS2;
        EnumC39821IvS enumC39821IvS3 = new EnumC39821IvS("STORY_COMPOSER", 2);
        A06 = enumC39821IvS3;
        EnumC39821IvS enumC39821IvS4 = new EnumC39821IvS("STORY_VIEW", 3);
        A07 = enumC39821IvS4;
        EnumC39821IvS enumC39821IvS5 = new EnumC39821IvS("STAR_TAB_TRAY", 4);
        A05 = enumC39821IvS5;
        EnumC39821IvS enumC39821IvS6 = new EnumC39821IvS("AVATAR_STICKER_TRAY", 5);
        A02 = enumC39821IvS6;
        EnumC39821IvS[] enumC39821IvSArr = {enumC39821IvS, enumC39821IvS2, enumC39821IvS3, enumC39821IvS4, enumC39821IvS5, enumC39821IvS6};
        A01 = enumC39821IvSArr;
        A00 = AbstractC269016z.A00(enumC39821IvSArr);
    }

    public EnumC39821IvS(String str, int i) {
    }

    public static EnumC39821IvS valueOf(String str) {
        return (EnumC39821IvS) Enum.valueOf(EnumC39821IvS.class, str);
    }

    public static EnumC39821IvS[] values() {
        return (EnumC39821IvS[]) A01.clone();
    }
}
