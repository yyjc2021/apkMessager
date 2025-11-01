package p000X;

/* loaded from: classes9.dex */
public enum MKB implements AnonymousClass088 {
    SINGLETON_QUICK_PROMOTION(0),
    /* JADX INFO: Fake field, exist only in values array */
    AD_STATUS_UPDATE_APPROVED(1),
    /* JADX INFO: Fake field, exist only in values array */
    AD_STATUS_UPDATE_REJECTED(2),
    /* JADX INFO: Fake field, exist only in values array */
    AD_STATUS_UPDATE_NEAR_EXPIRY(3),
    /* JADX INFO: Fake field, exist only in values array */
    AD_STATUS_UPDATE_COMPLETED(4),
    /* JADX INFO: Fake field, exist only in values array */
    AD_STATUS_REMINDER_DAILY_BUDGET(5);

    public final long mValue;

    MKB(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
