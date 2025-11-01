package p000X;

/* loaded from: classes10.dex */
public enum Ph0 {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    COLLAGE("COLLAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    MAGIC_MONTAGE("MAGIC_MONTAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    MEMORIES_DEFAULT("MEMORIES_DEFAULT"),
    NONE("NONE");

    public final String serverValue;

    Ph0(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
