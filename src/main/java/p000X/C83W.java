package p000X;

/* renamed from: X.83W, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C83W implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(0),
    IMPRESSION(1),
    CLICK(2),
    LONG_CLICK(3),
    SWIPE(4),
    /* JADX INFO: Fake field, exist only in values array */
    SCROLL(5),
    /* JADX INFO: Fake field, exist only in values array */
    REACTION_PLUS(6),
    /* JADX INFO: Fake field, exist only in values array */
    DOUBLE_CLICK(7),
    LOCK(8),
    /* JADX INFO: Fake field, exist only in values array */
    RAISE_DEVICE(9);

    public final long mValue;

    C83W(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
