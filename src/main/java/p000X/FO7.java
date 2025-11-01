package p000X;

/* loaded from: classes7.dex */
public enum FO7 implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    DIRECT_THREAD(1),
    DISPLAYED_ON_INBOX_ENTRY(2),
    SEARCH(3),
    CHAT_HEAD(4),
    NOTIFICATION(5),
    NEW_MESSAGE(6),
    /* JADX INFO: Fake field, exist only in values array */
    OTHER(7),
    UNKNOWN(8);

    public final long mValue;

    FO7(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
