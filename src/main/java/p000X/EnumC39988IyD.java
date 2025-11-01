package p000X;

/* renamed from: X.IyD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39988IyD {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FACEBOOK_APPOINTMENT("FACEBOOK_APPOINTMENT"),
    INSTANT_BOOKING("INSTANT_BOOKING"),
    /* JADX INFO: Fake field, exist only in values array */
    JOB_INTERVIEW("JOB_INTERVIEW"),
    MESSAGING_APPOINTMENTS_WEBHOOK("MESSAGING_APPOINTMENTS_WEBHOOK"),
    /* JADX INFO: Fake field, exist only in values array */
    REQUEST_TIME("REQUEST_TIME");

    public final String serverValue;

    EnumC39988IyD(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
