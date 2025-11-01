package p000X;

/* renamed from: X.Iyb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40012Iyb {
    START("state:start"),
    INTRO("state:intro"),
    FIRSTPAGE("state:firstpage"),
    SURVEYBODY("state:surveybody"),
    OUTRO("state:outro"),
    CANCELLED("state:cancel"),
    END("state:end");

    public String stateName;

    EnumC40012Iyb(String str) {
        this.stateName = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.stateName;
    }
}
