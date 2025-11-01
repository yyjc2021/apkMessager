package p000X;

/* loaded from: classes7.dex */
public enum FNi implements AnonymousClass088 {
    FAILURE(0),
    SUCCESS(1);

    public final long mValue;

    FNi(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
