package p000X;

/* renamed from: X.IyI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39993IyI {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    IMAGE_WITH_TEXT("IMAGE_WITH_TEXT"),
    TEXT_ONLY("TEXT_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_WITH_SUPERSCRIPT("TEXT_WITH_SUPERSCRIPT");

    public final String serverValue;

    EnumC39993IyI(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
