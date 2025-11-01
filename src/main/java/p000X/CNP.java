package p000X;

/* loaded from: classes6.dex */
public enum CNP implements AnonymousClass088 {
    CM_GROUP(1),
    CM_CHANNEL(2),
    /* JADX INFO: Fake field, exist only in values array */
    GROUP_THREAD(3);

    public final long mValue;

    CNP(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
