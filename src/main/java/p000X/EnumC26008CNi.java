package p000X;

/* renamed from: X.CNi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC26008CNi implements AnonymousClass088 {
    PHOTO(0),
    VIDEO(1),
    BLUE_POST(2),
    /* JADX INFO: Fake field, exist only in values array */
    BLUE_POST_MULTI_PHOTO(3),
    /* JADX INFO: Fake field, exist only in values array */
    CC_XMA(4),
    /* JADX INFO: Fake field, exist only in values array */
    STORY(5),
    TEXT_ONLY(6);

    public final long mValue;

    EnumC26008CNi(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
