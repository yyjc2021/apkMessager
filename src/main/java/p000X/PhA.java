package p000X;

/* loaded from: classes10.dex */
public enum PhA {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    IN("IN"),
    IN_BETWEEN("IN_BETWEEN"),
    OUT("OUT");

    public final String serverValue;

    PhA(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
