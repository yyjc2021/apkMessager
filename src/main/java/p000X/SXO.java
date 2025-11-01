package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXO {
    public static final /* synthetic */ SXO[] A00;
    public static final SXO A01;
    public final String serverValue;

    static {
        SXO sxoA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxoA00;
        SXO sxoA002 = A00("ALTERED_MEDIA", 1);
        SXO sxoA003 = A00("ANIMAL_VIOLENCE", 2);
        SXO sxoA004 = A00("BLOCKS", 3);
        SXO sxoA005 = A00("CENSUS_BORDERLINE", 4);
        SXO sxoA006 = A00("CENSUS_MISINFO", 5);
        SXO sxoA007 = A00("CHILD_ABUSE_NON_SEXUAL", 6);
        SXO sxoA008 = A00("CIVIC_FACTS_ABOUT_VOTING_INFORM_TREATMENT", 7);
        SXO sxoA009 = A00("CIVIC_VOTER_INFORM_TREATMENT", 8);
        SXO sxoA0010 = A00("CIVIC_VOTER_INFORM_TREATMENT_FOR_BR", 9);
        SXO sxoA0011 = A00("CIVIC_VOTER_INFORM_TREATMENT_FOR_ID", 10);
        SXO sxoA0012 = A00("CIVIC_VOTER_INFORM_TREATMENT_FOR_MM", 11);
        SXO sxoA0013 = A00("CLIMATE_GENERIC_INFORM_TREATMENT", 12);
        SXO sxoA0014 = A00("COMPASS", 13);
        SXO sxoA0015 = A00("COVID_ELECTION_BORDERLINE", 14);
        SXO sxoA0016 = A00("CRUEL", 15);
        SXO sxoA0017 = A00("DUMMY_GIT", 16);
        SXO sxoA0018 = A00("FALSE_HEADLINE_NEWS", 17);
        SXO sxoA0019 = A00("FALSE_NEWS", 18);
        SXO sxoA0020 = A00("GENERIC_CIVIC", 19);
        SXO sxoA0021 = A00("GENERIC_INFORM", 20);
        SXO sxoA0022 = A00("GENERIC_INFORM_TREATMENT", 21);
        SXO sxoA0023 = A00("GOVERNMENT_CORRECTION", 22);
        SXO sxoA0024 = A00("GRAPHIC", 23);
        SXO sxoA0025 = A00("GRAPHIC_MISINFO", 24);
        SXO sxoA0026 = A00("HACK_AND_LEAK", 25);
        SXO sxoA0027 = A00("HATE", 26);
        SXO[] sxoArr = new SXO[44];
        System.arraycopy(new SXO[]{A00("HEALTH_GENERIC", 27), A00("MATURE_ONLY_14_AND_OVER", 28), A00("MISINFORMATION", 29), A00("MISLEADING_NEWS", 30), A00("MISSING_CONTEXT", 31), A00("NEWSWORTHY", 32), A00("OBJECTIONABLE", 33), A00("POLITICAL", 34), A00("PROFANITY", 35), A00("SELF_APPLIED_GRAPHIC_VIOLENCE", 36), A00("SENSITIVE", 37), A00("SENSITIVE_TEXT", 38), A00("TPFC_INTERIM", 39), A00("USER_APPLIED", 40), A00("WIDELY_DEBUNKED_HOAX_COVID", 41), A00("WIDELY_DEBUNKED_HOAX_VACCINE", 42), A00("WORK_RECRUITING_GROUP_POST", 43)}, C18O.A1X(new SXO[]{sxoA00, sxoA002, sxoA003, sxoA004, sxoA005, sxoA006, sxoA007, sxoA008, sxoA009, sxoA0010, sxoA0011, sxoA0012, sxoA0013, sxoA0014, sxoA0015, sxoA0016, sxoA0017, sxoA0018, sxoA0019, sxoA0020, sxoA0021, sxoA0022, sxoA0023, sxoA0024, sxoA0025, sxoA0026, sxoA0027}, sxoArr) ? 1 : 0, sxoArr, 27, 17);
        A00 = sxoArr;
    }

    public SXO(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXO A00(String str, int i) {
        return new SXO(str, i, str);
    }

    public static SXO valueOf(String str) {
        return (SXO) Enum.valueOf(SXO.class, str);
    }

    public static SXO[] values() {
        return (SXO[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
