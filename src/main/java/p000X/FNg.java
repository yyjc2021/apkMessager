package p000X;

/* loaded from: classes7.dex */
public enum FNg implements AnonymousClass088 {
    FACEBOOK(0),
    INSTAGRAM(1),
    /* JADX INFO: Fake field, exist only in values array */
    WHATSAPP(3),
    /* JADX INFO: Fake field, exist only in values array */
    FRL(4),
    /* JADX INFO: Fake field, exist only in values array */
    THREADS(5);

    public final long mValue;

    FNg(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
