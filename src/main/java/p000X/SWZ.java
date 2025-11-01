package p000X;

/* loaded from: classes11.dex */
public enum SWZ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIODESCRIPTION("AUDIODESCRIPTION"),
    /* JADX INFO: Fake field, exist only in values array */
    AUTODUB("AUTODUB"),
    /* JADX INFO: Fake field, exist only in values array */
    BYOA("BYOA"),
    /* JADX INFO: Fake field, exist only in values array */
    MANUALDUB("MANUALDUB"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE");

    public final String serverValue;

    SWZ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
