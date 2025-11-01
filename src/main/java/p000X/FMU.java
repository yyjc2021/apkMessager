package p000X;

/* loaded from: classes7.dex */
public enum FMU {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FEELINGS_NOTE("FEELINGS_NOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    GAME_NOTE("GAME_NOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    GIF_NOTE("GIF_NOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    MARKETPLACE("MARKETPLACE"),
    MOODS_NOTE("MOODS_NOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    MUSIC_NOTE_MUSIC_ONLY("MUSIC_NOTE_MUSIC_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    MUSIC_NOTE_WITH_TEXT("MUSIC_NOTE_WITH_TEXT"),
    /* JADX INFO: Fake field, exist only in values array */
    POLL_NOTE("POLL_NOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_NOTE("TEXT_NOTE");

    public final String serverValue;

    FMU(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
