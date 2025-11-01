package p000X;

/* renamed from: X.CNn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC26013CNn implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    COMPOSER_PHOTO(1),
    /* JADX INFO: Fake field, exist only in values array */
    COMPOSER_VIDEO(2),
    /* JADX INFO: Fake field, exist only in values array */
    COMPOSER_AUDIO(3),
    COMPOSER_GIF(4),
    COMPOSER_TEXT(5),
    COMPOSER_QUICK_REACT(6),
    COMPOSER_AVATAR(7),
    /* JADX INFO: Fake field, exist only in values array */
    COMPOSER_MEDIA(8),
    COMPOSER_STICKER(9);

    public final long mValue;

    EnumC26013CNn(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
