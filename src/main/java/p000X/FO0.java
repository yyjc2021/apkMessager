package p000X;

/* loaded from: classes7.dex */
public enum FO0 implements AnonymousClass088 {
    TEXT(1),
    IMAGE(2),
    /* JADX INFO: Fake field, exist only in values array */
    SUMMARY_PILL_ACTIVITIES(3),
    /* JADX INFO: Fake field, exist only in values array */
    SUMMARY_PILL_PROFILE(4),
    SUMMARY_ACTIVITIES(5),
    SUMMARY_PROFILE(6);

    public final long mValue;

    FO0(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
