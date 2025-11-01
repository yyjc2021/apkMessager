package p000X;

/* renamed from: X.9Yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public enum EnumC198419Yw {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    UNTRANSCRIBED("UNTRANSCRIBED"),
    TRANSCRIBING("TRANSCRIBING"),
    SUCCESS("SUCCESS"),
    ERROR("ERROR"),
    UNSUPPORTED_LANGUAGE("UNSUPPORTED_LANGUAGE");

    public final String serverValue;

    EnumC198419Yw(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
