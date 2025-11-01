package p000X;

/* renamed from: X.IyP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40000IyP {
    STARTSURVEY("event:start"),
    NEXT("event:next"),
    COMPLETE("event:complete"),
    CANCEL("event:cancel");

    public String eventName;

    EnumC40000IyP(String str) {
        this.eventName = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.eventName;
    }
}
