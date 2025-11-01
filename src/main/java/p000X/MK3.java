package p000X;

/* loaded from: classes9.dex */
public enum MK3 implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    DEVICE_ID(1),
    /* JADX INFO: Fake field, exist only in values array */
    MACHINE_ID(2);

    public final long mValue;

    MK3(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
