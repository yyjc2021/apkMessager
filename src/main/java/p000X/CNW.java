package p000X;

/* loaded from: classes6.dex */
public enum CNW implements AnonymousClass088 {
    TEXT(0),
    IMAGE(1),
    XMA(2);

    public final long mValue;

    CNW(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
