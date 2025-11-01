package p000X;

/* renamed from: X.9ZK, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C9ZK implements AnonymousClass088 {
    STACK(0),
    SINGLE_IMAGE(1),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(999);

    public final long mValue;

    C9ZK(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
