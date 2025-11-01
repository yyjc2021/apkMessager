package p000X;

/* loaded from: classes6.dex */
public enum CNX implements AnonymousClass088 {
    MESSENGER(0),
    NOTIFICATION_LEFT_SWIPE(1),
    NOTIFICATION_LONG_PRESS(2);

    public final long mValue;

    CNX(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
