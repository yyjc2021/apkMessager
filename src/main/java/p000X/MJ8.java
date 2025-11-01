package p000X;

/* loaded from: classes9.dex */
public enum MJ8 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DOGFOODING("DOGFOODING"),
    GRADUATION("GRADUATION"),
    MOTHERS_DAY("MOTHERS_DAY"),
    NEW_RELEASE("NEW_RELEASE"),
    PET_DAY("PET_DAY"),
    SPRING("SPRING"),
    /* JADX INFO: Fake field, exist only in values array */
    VALENTINES_DAY("VALENTINES_DAY");

    public final String serverValue;

    MJ8(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
