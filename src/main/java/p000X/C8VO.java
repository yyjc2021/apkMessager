package p000X;

/* renamed from: X.8VO, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C8VO implements AnonymousClass088 {
    IN_THREAD_HEADER("IN_THREAD_HEADERS"),
    IN_NULL_STATE("IN_NULL_STATE"),
    IN_PERSISTENT_NAV("IN_PERSISTENT_NAV"),
    /* JADX INFO: Fake field, exist only in values array */
    IN_EXTENDED_SUBHEADER("IN_EXTENDED_SUBHEADER"),
    /* JADX INFO: Fake field, exist only in values array */
    IN_THREAD_DETAILS("IN_THREAD_DETAILS");

    public final String mValue;

    C8VO(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
