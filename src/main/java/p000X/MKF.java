package p000X;

/* loaded from: classes9.dex */
public enum MKF implements AnonymousClass088 {
    INTERNAL_DEVICE_FLAG(1),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTED_TO_LIGHTHOUSE(2),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTED_TO_SANDBOX(3),
    /* JADX INFO: Fake field, exist only in values array */
    EMPLOYEE_AUTH_TOKEN(4);

    public final long mValue;

    MKF(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
