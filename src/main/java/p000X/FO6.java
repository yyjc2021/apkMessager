package p000X;

/* loaded from: classes7.dex */
public enum FO6 implements AnonymousClass088 {
    LANDING_STATE(0),
    SEARCH_NULL_STATE(1),
    SEARCH_QUERY_STATE(2),
    CREATE_GROUP_NULL_STATE(3),
    CREATE_GROUP_QUERY_STATE(4);

    public final long mValue;

    FO6(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
