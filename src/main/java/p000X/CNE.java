package p000X;

/* loaded from: classes6.dex */
public enum CNE implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    CREATOR(0),
    UGC(1),
    FIRST_PARTY(2),
    /* JADX INFO: Fake field, exist only in values array */
    THIRD_PARTY(3);

    public final long mValue;

    CNE(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
