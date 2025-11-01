package p000X;

/* loaded from: classes10.dex */
public enum PiV implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    IMAGINE(1),
    /* JADX INFO: Fake field, exist only in values array */
    WRITE(2),
    /* JADX INFO: Fake field, exist only in values array */
    GAMES(3),
    /* JADX INFO: Fake field, exist only in values array */
    PLANNING(4),
    /* JADX INFO: Fake field, exist only in values array */
    PERSONAL_DEVELOPMENT(5),
    /* JADX INFO: Fake field, exist only in values array */
    RECOMMENDATIONS(6);

    public final long mValue;

    PiV(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
