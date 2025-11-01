package p000X;

/* renamed from: X.FPu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32570FPu implements InterfaceC24470xs {
    NONE(0),
    STICKER(1),
    IMAGE(2),
    ANIMATED_IMAGE(3),
    VIDEO(4),
    AUDIO(5),
    FILE(6),
    XMA(7),
    EPHEMERAL_IMAGE(8),
    EPHEMERAL_VIDEO(9),
    SELFIE_STICKER(10);

    public final int value;

    EnumC32570FPu(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
