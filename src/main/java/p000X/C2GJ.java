package p000X;

/* renamed from: X.2GJ, reason: invalid class name */
/* loaded from: classes2.dex */
public enum C2GJ implements AnonymousClass088 {
    UNKNOWN(0),
    /* JADX INFO: Fake field, exist only in values array */
    INBOX_CALLS(1),
    INBOX_CHATS(2),
    INBOX_PEOPLE(3),
    /* JADX INFO: Fake field, exist only in values array */
    INBOX_SETTINGS(4),
    INBOX_STORIES(5),
    SETTINGS(6),
    DRAWER(7),
    HIGHLIGHTS_TAB(8),
    PEOPLE_TAB(9);

    public final long mValue;

    C2GJ(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
