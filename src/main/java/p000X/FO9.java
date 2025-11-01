package p000X;

/* loaded from: classes7.dex */
public enum FO9 implements AnonymousClass088 {
    NO_RESULTS(1),
    NO_INTERNET(2),
    GENERAL_ERROR(3),
    REFUSAL_WITH_SNIPPET(4),
    ERROR_WITH_SNIPPET(5),
    NEEDS_MORE_INFO_WITH_SNIPPET(6);

    public final long mValue;

    FO9(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
