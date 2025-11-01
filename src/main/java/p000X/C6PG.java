package p000X;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: X.6PG, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6PG {
    public static void A00(MediaFormat mediaFormat, C133286Oe c133286Oe) {
        if (c133286Oe != null) {
            A01(mediaFormat, "color-transfer", c133286Oe.A04);
            A01(mediaFormat, "color-standard", c133286Oe.A03);
            A01(mediaFormat, "color-range", c133286Oe.A02);
            byte[] bArr = c133286Oe.A06;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    public static void A01(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void A02(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(AbstractC10760Rg.A0V("csd-", i), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }
}
