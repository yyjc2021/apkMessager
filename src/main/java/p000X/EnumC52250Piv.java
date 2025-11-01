package p000X;

/* renamed from: X.Piv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52250Piv implements AnonymousClass088 {
    IN_THREAD_CALL("in_thread_call"),
    IN_THREAD_VIDEO_CALL("in_thread_video_call"),
    IN_THREAD_VOICE_CALL("in_thread_voice_call"),
    MESSAGE_THREAD("message_thread"),
    MESSENGER_NOTE_CREATION("messenger_note_creation"),
    MESSENGER_NOTE_REPLY("messenger_note_reply"),
    STORY_REPLY("messenger_story_reply");

    public final String mValue;

    EnumC52250Piv(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
