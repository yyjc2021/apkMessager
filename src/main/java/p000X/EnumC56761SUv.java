package p000X;

/* renamed from: X.SUv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56761SUv {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    GZIP("GZIP"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    ZSTD("ZSTD");

    public final String serverValue;

    EnumC56761SUv(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
