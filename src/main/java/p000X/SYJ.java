package p000X;

/* loaded from: classes11.dex */
public enum SYJ implements InterfaceC24470xs {
    INBOX(0),
    PENDING(1),
    OTHER(2),
    SPAM(3),
    HIDDEN(4),
    LEGACY(5),
    DISABLED(6),
    BLOCKED(7),
    BACKGROUND(8),
    DONE(9),
    ARCHIVED(10),
    BUSINESS(11),
    MPLACE(12),
    JOBS(13),
    COMMUNITY(14);

    public final int value;

    SYJ(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
