package p000X;

/* loaded from: classes6.dex */
public enum CM1 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOM_AI_NO_VOICE_LATENCY_IMPROVEMENT_V0("CUSTOM_AI_NO_VOICE_LATENCY_IMPROVEMENT_V0"),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOM_AI_NO_VOICE_V0("CUSTOM_AI_NO_VOICE_V0"),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOM_AI_PROFILE_FLOW("CUSTOM_AI_PROFILE_FLOW"),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOM_AI_V0("CUSTOM_AI_V0"),
    /* JADX INFO: Fake field, exist only in values array */
    PERSONAL_AI_V0("PERSONAL_AI_V0"),
    /* JADX INFO: Fake field, exist only in values array */
    REMIXED_AI_V0("REMIXED_AI_V0"),
    /* JADX INFO: Fake field, exist only in values array */
    WEB_AI_V3("WEB_AI_V3");

    public final String serverValue;

    CM1(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
