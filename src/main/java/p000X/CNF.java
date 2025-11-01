package p000X;

/* loaded from: classes6.dex */
public enum CNF implements AnonymousClass088 {
    SUGGESTED(0),
    /* JADX INFO: Fake field, exist only in values array */
    YOUR_AI(1),
    JTBD(2),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(999);

    public final long mValue;

    CNF(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
