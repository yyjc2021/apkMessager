package p000X;

/* loaded from: classes10.dex */
public enum Pio implements AnonymousClass088 {
    RESTAURANT(0),
    MOVIES(1),
    TV_SHOWS(2),
    CELEBRITY(3),
    SPORTS_TEAM(4);

    public final long mValue;

    Pio(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
