package p000X;

/* renamed from: X.FNq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32514FNq implements AnonymousClass088 {
    FETCH_FROM_SERVER(0),
    READ_FROM_CACHE(1),
    FALLBACK_TO_CACHE(2);

    public final long mValue;

    EnumC32514FNq(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
