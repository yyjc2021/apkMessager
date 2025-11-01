package p000X;

import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* renamed from: X.Q8a */
/* loaded from: classes10.dex */
public abstract class AbstractC53227Q8a {
    public static final boolean A00(MediaFormat mediaFormat, InterfaceC55876RrV interfaceC55876RrV) {
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
        if (byteBuffer == null) {
            return false;
        }
        interfaceC55876RrV.Cwk(byteBuffer.limit(), 0L, 2);
        ByteBuffer byteBuffer2 = interfaceC55876RrV.getByteBuffer();
        if (byteBuffer2 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC50867Og2.A16(byteBuffer2, byteBuffer);
        return true;
    }
}
