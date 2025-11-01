package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5Yc, reason: invalid class name */
/* loaded from: classes4.dex */
public enum C5Yc {
    NONE(0),
    PHOTO(1),
    VIDEO(2),
    VOICE(3),
    STICKER(4),
    OTHER(5),
    P2P_PAYMENT(6),
    ANIMATED_IMAGE(7),
    AUDIO(8),
    LOCATION(9),
    LINK(10);

    public static final Map A00 = new HashMap();
    public int value;

    static {
        for (C5Yc c5Yc : values()) {
            A00.put(Integer.valueOf(c5Yc.value), c5Yc);
        }
    }

    C5Yc(int i) {
        this.value = i;
    }
}
