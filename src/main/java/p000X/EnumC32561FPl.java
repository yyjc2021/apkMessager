package p000X;

/* renamed from: X.FPl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32561FPl implements InterfaceC24470xs {
    NO_ROOM(0),
    NO_ONGOING_CALL(1),
    ONGOING_CALL(2),
    ONGOING_AUDIO_ROOM_CALL(3);

    public final int value;

    EnumC32561FPl(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
