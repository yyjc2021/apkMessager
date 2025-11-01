package p000X;

/* loaded from: classes6.dex */
public enum CNQ implements AnonymousClass088 {
    ALL(1),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN(2),
    ADMIN_MOD(3);

    public final long mValue;

    CNQ(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
