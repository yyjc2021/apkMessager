package p000X;

/* loaded from: classes6.dex */
public enum CM2 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AVATAR("AVATAR"),
    /* JADX INFO: Fake field, exist only in values array */
    AVATAR_CROPPING("AVATAR_CROPPING"),
    /* JADX INFO: Fake field, exist only in values array */
    AVATAR_GENERATION("AVATAR_GENERATION"),
    /* JADX INFO: Fake field, exist only in values array */
    COMPLETE("COMPLETE"),
    /* JADX INFO: Fake field, exist only in values array */
    INTRO("INTRO"),
    /* JADX INFO: Fake field, exist only in values array */
    NAME("NAME"),
    /* JADX INFO: Fake field, exist only in values array */
    PERSONALITY_PAGE("PERSONALITY_PAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    PERSONALITY_PAGE_NO_AVATAR("PERSONALITY_PAGE_NO_AVATAR"),
    /* JADX INFO: Fake field, exist only in values array */
    SEED_DESCRIPTION("SEED_DESCRIPTION"),
    /* JADX INFO: Fake field, exist only in values array */
    SEED_DESCRIPTION_FOR_PROFILE_FLOW("SEED_DESCRIPTION_FOR_PROFILE_FLOW"),
    /* JADX INFO: Fake field, exist only in values array */
    V3_DEFINITION("V3_DEFINITION"),
    /* JADX INFO: Fake field, exist only in values array */
    V3_INITIAL_CREATION("V3_INITIAL_CREATION"),
    /* JADX INFO: Fake field, exist only in values array */
    V3_PROMPTS("V3_PROMPTS"),
    /* JADX INFO: Fake field, exist only in values array */
    VOICE("VOICE");

    public final String serverValue;

    CM2(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
