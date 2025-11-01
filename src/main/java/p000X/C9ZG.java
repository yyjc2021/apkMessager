package p000X;

/* renamed from: X.9ZG, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C9ZG implements AnonymousClass088 {
    APP_BADGE(0),
    /* JADX INFO: Fake field, exist only in values array */
    PROFILE_BADGE(1),
    /* JADX INFO: Fake field, exist only in values array */
    INBOX_BADGE(2);

    public final long mValue;

    C9ZG(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
