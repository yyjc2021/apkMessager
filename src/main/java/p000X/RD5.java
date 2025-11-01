package p000X;

import com.facebook.wearable.airshield.stream.Framing;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RD5 implements InterfaceC55743Rnn {
    public Framing A00;
    public ByteBuffer A01;

    @Override // p000X.InterfaceC55743Rnn
    public ByteBuffer DFc(ByteBuffer byteBuffer) throws C52147Pcy {
        ByteBuffer byteBuffer2 = this.A01;
        if (byteBuffer2.hasRemaining()) {
            return byteBuffer2;
        }
        Framing framing = this.A00;
        byteBuffer2.clear();
        PfY pfYUnpack = framing.unpack(byteBuffer, byteBuffer2);
        switch (pfYUnpack.ordinal()) {
            case 0:
                byteBuffer2.flip();
                return byteBuffer2;
            case 1:
                throw new C52147Pcy(pfYUnpack, "unable to process secure frame", null);
            case 2:
            case 3:
                byteBuffer2.position(byteBuffer2.limit());
                return null;
            case 4:
                throw new C52147Pcy(pfYUnpack, "unable to authenticate secure frame", null);
            case 5:
                throw new C52147Pcy(pfYUnpack, "unable to decrypt secure frame", null);
            default:
                throw C18N.A16();
        }
    }
}
