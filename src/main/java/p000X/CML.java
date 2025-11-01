package p000X;

/* loaded from: classes6.dex */
public enum CML {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_IMAGINE_INTENT("OPEN_IMAGINE_INTENT"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_WRITE_WITH_AI_INTENT("OPEN_WRITE_WITH_AI_INTENT"),
    /* JADX INFO: Fake field, exist only in values array */
    SEND_TO_META_AI_THREAD("SEND_TO_META_AI_THREAD");

    public final String serverValue;

    CML(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
