package p000X;

/* renamed from: X.Pix, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52252Pix implements AnonymousClass088 {
    GET_INFO(0),
    GET_RESTAURANT_INFO(1),
    REVIEWS(2),
    MENU_HIGHLIGHTS(3),
    ADDRESS(4),
    WHERE_TO_WATCH(5),
    LATEST_NEWS(6),
    FIND_NEXT_GAME(7),
    RESPONSE_CARD(8);

    public final long mValue;

    EnumC52252Pix(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
