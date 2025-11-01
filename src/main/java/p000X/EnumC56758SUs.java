package p000X;

/* renamed from: X.SUs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56758SUs {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CLAIMED_ACTIVE("CLAIMED_ACTIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    CLAIMED_ONBOARDING("CLAIMED_ONBOARDING"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_LAUNCHED("NOT_LAUNCHED"),
    /* JADX INFO: Fake field, exist only in values array */
    UNCLAIMED("UNCLAIMED");

    public final String serverValue;

    EnumC56758SUs(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
