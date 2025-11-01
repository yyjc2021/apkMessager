package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25960CLg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25960CLg[] A01;
    public static final EnumC25960CLg A02;
    public static final EnumC25960CLg A03;
    public static final EnumC25960CLg A04;
    public static final EnumC25960CLg A05;
    public static final EnumC25960CLg A06;
    public static final EnumC25960CLg A07;
    public static final EnumC25960CLg A08;
    public static final EnumC25960CLg A09;
    public static final EnumC25960CLg A0A;
    public final String stepName;
    public final String stepType;

    static {
        EnumC25960CLg enumC25960CLg = new EnumC25960CLg("SEED_DESCRIPTION", 0, "SEED_DESCRIPTION", "TEXT");
        A09 = enumC25960CLg;
        EnumC25960CLg enumC25960CLg2 = new EnumC25960CLg("PERSONALITY_PAGE", 1, "PERSONALITY_PAGE", "PERSONALITY_PAGE");
        A06 = enumC25960CLg2;
        EnumC25960CLg enumC25960CLg3 = new EnumC25960CLg("AVATAR", 2, "AVATAR", "IMAGE");
        A02 = enumC25960CLg3;
        EnumC25960CLg enumC25960CLg4 = new EnumC25960CLg("VOICE", 3, "VOICE", "VOICE");
        A0A = enumC25960CLg4;
        EnumC25960CLg enumC25960CLg5 = new EnumC25960CLg("NAME", 4, "NAME", "TEXT");
        A05 = enumC25960CLg5;
        EnumC25960CLg enumC25960CLg6 = new EnumC25960CLg("INTRO", 5, "INTRO", "TEXT");
        A04 = enumC25960CLg6;
        EnumC25960CLg enumC25960CLg7 = new EnumC25960CLg("AVATAR_GENERATION", 6, "AVATAR_GENERATION", "IMAGE");
        A03 = enumC25960CLg7;
        EnumC25960CLg enumC25960CLg8 = new EnumC25960CLg("PERSONALITY_PAGE_NO_AVATAR", 7, "PERSONALITY_PAGE_NO_AVATAR", "PERSONALITY_PAGE");
        A07 = enumC25960CLg8;
        EnumC25960CLg enumC25960CLg9 = new EnumC25960CLg("REVIEW", 8, "REVIEW", "REVIEW");
        A08 = enumC25960CLg9;
        EnumC25960CLg[] enumC25960CLgArr = {enumC25960CLg, enumC25960CLg2, enumC25960CLg3, enumC25960CLg4, enumC25960CLg5, enumC25960CLg6, enumC25960CLg7, enumC25960CLg8, enumC25960CLg9};
        A01 = enumC25960CLgArr;
        A00 = AbstractC269016z.A00(enumC25960CLgArr);
    }

    public EnumC25960CLg(String str, int i, String str2, String str3) {
        this.stepName = str2;
        this.stepType = str3;
    }

    public static EnumC25960CLg valueOf(String str) {
        return (EnumC25960CLg) Enum.valueOf(EnumC25960CLg.class, str);
    }

    public static EnumC25960CLg[] values() {
        return (EnumC25960CLg[]) A01.clone();
    }
}
