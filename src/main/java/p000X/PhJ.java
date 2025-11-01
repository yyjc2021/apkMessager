package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PhJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PhJ[] A01;
    public static final PhJ A02;
    public static final PhJ A03;
    public static final PhJ A04;
    public static final PhJ A05;
    public static final PhJ A06;
    public static final PhJ A07;
    public static final PhJ A08;
    public static final PhJ A09;
    public static final PhJ A0A;
    public static final PhJ A0B;
    public static final PhJ A0C;
    public static final PhJ A0D;
    public static final PhJ A0E;
    public static final PhJ A0F;
    public static final PhJ A0G;
    public static final PhJ A0H;
    public static final PhJ A0I;
    public static final PhJ A0J;
    public static final PhJ A0K;
    public final String analyticsName;

    static {
        PhJ phJ = new PhJ("UNDIRECTED", 0, "feed");
        A0K = phJ;
        PhJ phJ2 = new PhJ("DIFFERENT_USER", 1, "wall");
        A03 = phJ2;
        PhJ phJ3 = new PhJ("GROUP", 2, "group");
        A0B = phJ3;
        PhJ phJ4 = new PhJ("EVENT", 3, "event");
        A04 = phJ4;
        PhJ phJ5 = new PhJ("PAGE", 4, "page");
        A0H = phJ5;
        PhJ phJ6 = new PhJ("LOCAL_COMMUNITY", 5, "local_community");
        A0E = phJ6;
        PhJ phJ7 = new PhJ("LOCAL_PLACE", 6, "local_place");
        A0F = phJ7;
        PhJ phJ8 = new PhJ("PAGE_RECOMMENDATION", 7, "recommendation");
        A0I = phJ8;
        PhJ phJ9 = new PhJ("MARKETPLACE", 8, "marketplace");
        A0G = phJ9;
        PhJ phJ10 = new PhJ("FUNDRAISER_PERSON_TO_CHARITY", 9, "fundraiserpersontocharity");
        A0A = phJ10;
        PhJ phJ11 = new PhJ("FUNDRAISER_PERSON_FOR_PERSON", 10, "fundraiserpersonforperson");
        A09 = phJ11;
        PhJ phJ12 = new PhJ("FUNDRAISER_PERSON_FOR_CAUSE", 11, "fundraiserpersonforcause");
        A07 = phJ12;
        PhJ phJ13 = new PhJ("FUNDRAISER_PERSON_FOR_CHARITIES_IN_CAUSE", 12, "fundraiserpersonforcharitiesincause");
        A08 = phJ13;
        PhJ phJ14 = new PhJ("CRISIS", 13, "crisis");
        A02 = phJ14;
        PhJ phJ15 = new PhJ("LEARNING", 14, "learning");
        A0D = phJ15;
        PhJ phJ16 = new PhJ("GROUP_CHALLENGE", 15, "group_challenge");
        A0C = phJ16;
        PhJ phJ17 = new PhJ("STORY", 16, "story");
        A0J = phJ17;
        PhJ phJ18 = new PhJ("FAN_HUB", 17, "fan_hub");
        A05 = phJ18;
        PhJ phJ19 = new PhJ("FAN_WALL", 18, "fan_wall");
        A06 = phJ19;
        PhJ[] phJArr = {phJ, phJ2, phJ3, phJ4, phJ5, phJ6, phJ7, phJ8, phJ9, phJ10, phJ11, phJ12, phJ13, phJ14, phJ15, phJ16, phJ17, phJ18, phJ19};
        A01 = phJArr;
        A00 = AbstractC269016z.A00(phJArr);
    }

    public PhJ(String str, int i, String str2) {
        this.analyticsName = str2;
    }

    public static PhJ valueOf(String str) {
        return (PhJ) Enum.valueOf(PhJ.class, str);
    }

    public static PhJ[] values() {
        return (PhJ[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.analyticsName;
    }
}
