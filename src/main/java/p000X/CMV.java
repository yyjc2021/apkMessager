package p000X;

/* loaded from: classes6.dex */
public enum CMV {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DAILY_GAME("DAILY_GAME"),
    /* JADX INFO: Fake field, exist only in values array */
    DATING("DATING"),
    /* JADX INFO: Fake field, exist only in values array */
    DEBATE("DEBATE"),
    /* JADX INFO: Fake field, exist only in values array */
    DEMO_RPG_WINNIE("DEMO_RPG_WINNIE"),
    /* JADX INFO: Fake field, exist only in values array */
    DISCUSSION("DISCUSSION"),
    /* JADX INFO: Fake field, exist only in values array */
    FLUID_CONV_OMNI("FLUID_CONV_OMNI"),
    /* JADX INFO: Fake field, exist only in values array */
    FLUID_CONV_ORCH("FLUID_CONV_ORCH"),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_ON_ONE_AUTOPLAY("ONE_ON_ONE_AUTOPLAY"),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_ON_ONE_NEWS_READER("ONE_ON_ONE_NEWS_READER"),
    ONE_ON_ONE_STORYTELLING("ONE_ON_ONE_STORYTELLING"),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_ON_ONE_TRENDS_WITH_MEDIA_AUTOPLAY("ONE_ON_ONE_TRENDS_WITH_MEDIA_AUTOPLAY"),
    /* JADX INFO: Fake field, exist only in values array */
    PROBLEM_SOLVING("PROBLEM_SOLVING"),
    /* JADX INFO: Fake field, exist only in values array */
    RPG("RPG"),
    /* JADX INFO: Fake field, exist only in values array */
    SOCIAL_DEDUCTION_GAME("SOCIAL_DEDUCTION_GAME"),
    /* JADX INFO: Fake field, exist only in values array */
    STORYTELLING("STORYTELLING"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSTRUCTURED("UNSTRUCTURED");

    public final String serverValue;

    CMV(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
