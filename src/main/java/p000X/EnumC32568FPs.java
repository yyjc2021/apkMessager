package p000X;

/* renamed from: X.FPs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32568FPs implements InterfaceC24470xs {
    UNKNOWN_TEXT_ACTION_TYPE(0),
    AT_HOME(1),
    AT_WORK(2),
    HAPPY_BIRTHDAY(3),
    HAPPY_FATHERS_DAY(4),
    SMART_REPLIES(5);

    public final int value;

    EnumC32568FPs(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
