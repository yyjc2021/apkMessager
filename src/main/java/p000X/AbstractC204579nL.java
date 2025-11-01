package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.9nL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204579nL {
    public static final Map A00;

    static {
        Integer numA10 = AbstractC93734aB.A10();
        Integer numA11 = AbstractC165607oQ.A11();
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        mapA0w.put(EnumC55002cn.NONE, numA10);
        mapA0w.put(EnumC55002cn.STICKER, 7);
        mapA0w.put(EnumC55002cn.IMAGE, 2);
        mapA0w.put(EnumC55002cn.ANIMATED_IMAGE, 5);
        mapA0w.put(EnumC55002cn.VIDEO, numA11);
        mapA0w.put(EnumC55002cn.AUDIO, 4);
        mapA0w.put(EnumC55002cn.FILE, -1);
        mapA0w.put(EnumC55002cn.XMA, -1);
        mapA0w.put(EnumC55002cn.EPHEMERAL_IMAGE, 2);
        mapA0w.put(EnumC55002cn.EPHEMERAL_VIDEO, numA11);
        mapA0w.put(EnumC55002cn.SELFIE_STICKER, 7);
        mapA0w.put(EnumC55002cn.POWER_UP, -1);
    }
}
