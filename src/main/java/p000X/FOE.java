package p000X;

/* loaded from: classes7.dex */
public enum FOE implements AnonymousClass088 {
    UNKNOWN(0),
    BIRTHDAY(1),
    WORK(2),
    EDUCATION(3),
    CURRENT_CITY(4),
    MUTUAL_COMMUNITIES(5),
    MUTUAL_CONTACTS(6),
    MUTUAL_FRIENDS(7),
    MUTUAL_GROUP_THREADS(8),
    MUTUAL_GROUPS(9),
    FB_USERNAME(10);

    public final long mValue;

    FOE(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
