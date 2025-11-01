package p000X;

import com.google.repack.protobuf.MessageLite;

/* renamed from: X.Ooz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51267Ooz {
    public final int A00;
    public final MessageLite A01;
    public final String A02;
    public final Object[] A03;

    public C51267Ooz(MessageLite defaultInstance, String info, Object[] objects) {
        char cCharAt;
        this.A01 = defaultInstance;
        this.A02 = info;
        this.A03 = objects;
        int i = 1;
        int iCharAt = info.charAt(0);
        if (iCharAt >= 55296) {
            int iA06 = iCharAt & 8191;
            int i2 = 13;
            while (true) {
                int i3 = i + 1;
                cCharAt = info.charAt(i);
                if (cCharAt < '\ud800') {
                    break;
                }
                iA06 = AbstractC50863Ofy.A06(cCharAt, i2, iA06);
                i2 += 13;
                i = i3;
            }
            iCharAt = (cCharAt << i2) | iA06;
        }
        this.A00 = iCharAt;
    }
}
