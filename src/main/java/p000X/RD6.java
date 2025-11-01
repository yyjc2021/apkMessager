package p000X;

import com.facebook.wearable.airshield.stream.Framing;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RD6 implements InterfaceC55743Rnn {
    public Framing A00;
    public ByteBuffer A01;

    @Override // p000X.InterfaceC55743Rnn
    public ByteBuffer DFc(ByteBuffer byteBuffer) throws C52147Pcy {
        ByteBuffer byteBuffer2 = this.A01;
        if (byteBuffer2.hasRemaining()) {
            return byteBuffer2;
        }
        try {
            Framing framing = this.A00;
            byteBuffer2.clear();
            PfY pfYPack = framing.pack(byteBuffer, byteBuffer2);
            switch (pfYPack.ordinal()) {
                case 0:
                    byteBuffer2.flip();
                    return byteBuffer2;
                case 1:
                    throw new C52147Pcy(pfYPack, "unable to process data", null);
                case 2:
                case 3:
                    C18960nH.A0G("SecureLinkOutputTransformer", "Incomplete or Invalid frame while writing, should not happen!");
                    return null;
                case 4:
                case 5:
                    throw new C52147Pcy(pfYPack, "unable to encrypt secure frame", null);
                default:
                    throw C18N.A16();
            }
        } catch (IllegalArgumentException e) {
            C18960nH.A0J("SecureLinkOutputTransformer", "Unable to pack frame", e);
            throw new C52147Pcy(PfY.A03, "out of bounds exception, unable to encrypt", e);
        }
    }
}
