package p000X;

import android.media.MediaCodec;
import android.os.Build;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.QBr */
/* loaded from: classes10.dex */
public abstract class AbstractC53310QBr {
    public static Boolean A00;

    public static boolean A00() throws IOException {
        Boolean bool = A00;
        if (bool == null) {
            A00 = C18N.A0g();
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("video/avc");
                    Iterator<String> it = mediaCodecCreateDecoderByType.getSupportedVendorParameters().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (AnonymousClass001.A0h(it).equals("vendor.sec-aifrc-transfer-request.value")) {
                            A00 = AnonymousClass001.A0K();
                            break;
                        }
                    }
                    mediaCodecCreateDecoderByType.release();
                }
            } catch (IOException unused) {
            }
            bool = A00;
        }
        return bool.booleanValue();
    }
}
