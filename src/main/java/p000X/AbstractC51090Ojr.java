package p000X;

import android.media.MediaFormat;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Random;

/* renamed from: X.Ojr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51090Ojr {
    public static final Random A00 = new Random();

    public static String A00(String str, long j, String str2) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(".");
        sbA0n.append(str2);
        sbA0n.append(".");
        return AbstractC50863Ofy.A0u(sbA0n, j);
    }

    public static void A01(MediaFormat mediaFormat, C6K7 c6k7) {
        if (c6k7.A01) {
            try {
                if (AbstractC53310QBr.A00()) {
                    if (c6k7.A0O) {
                        int integer = mediaFormat.getInteger(Property.ICON_TEXT_FIT_WIDTH);
                        int integer2 = mediaFormat.getInteger(Property.ICON_TEXT_FIT_HEIGHT);
                        if (integer < 480 || integer2 < 480 || integer > 3840 || integer2 > 2160) {
                            return;
                        }
                    }
                    long j = c6k7.A00;
                    if (j > 0) {
                        mediaFormat.setLong("vendor.sec-aifrc-video-duration.value", j);
                    }
                    mediaFormat.setInteger("vendor.sec-aifrc-video-qfd-level.value", c6k7.A02);
                    mediaFormat.setInteger("vendor.sec-aifrc-transfer-request.value", 1);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C6K7 c6k7, int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        if (!c6k7.A01 || !c6k7.A0O) {
            return false;
        }
        if (i < 480 || i2 < 480 || i > 3840) {
            z = false;
        } else {
            z = true;
            if (i2 > 2160) {
            }
        }
        if (i3 < 480 || i4 < 480 || i3 > 3840) {
            z2 = false;
        } else {
            z2 = true;
            if (i4 > 2160) {
            }
        }
        return z != z2;
    }
}
