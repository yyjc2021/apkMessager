package p000X;

/* renamed from: X.FPv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32571FPv implements InterfaceC24470xs {
    NON_QUICKCAM(1),
    QUICKCAM(2),
    SPEAKING_STICKER(3),
    RECORDED_STICKER(4),
    VIDEO_MAIL(5);

    public final int value;

    EnumC32571FPv(int i) {
        this.value = i;
    }

    public static EnumC32571FPv A00(int i) {
        if (i == 1) {
            return NON_QUICKCAM;
        }
        if (i == 2) {
            return QUICKCAM;
        }
        if (i == 3) {
            return SPEAKING_STICKER;
        }
        if (i == 4) {
            return RECORDED_STICKER;
        }
        if (i != 5) {
            return null;
        }
        return VIDEO_MAIL;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
