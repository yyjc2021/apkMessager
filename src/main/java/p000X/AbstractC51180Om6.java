package p000X;

import com.google.repack.protobuf.MessageLite;
import java.io.IOException;
import java.io.OutputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.Om6 */
/* loaded from: classes10.dex */
public abstract class AbstractC51180Om6 implements MessageLite {
    public int memoizedHashCode = 0;

    public static C51249OoU A00(AbstractC51181Om7 abstractC51181Om7) {
        return new C51249OoU(abstractC51181Om7);
    }

    public static C51267Ooz A01(MessageLite messageLite, String str, Object[] objArr) {
        return new C51267Ooz(messageLite, str, objArr);
    }

    public int A09(InterfaceC55989Rtq schema) {
        AbstractC51181Om7 abstractC51181Om7 = (AbstractC51181Om7) this;
        if (abstractC51181Om7.A0C()) {
            if (schema == null) {
                schema = AbstractC50864Ofz.A0l(abstractC51181Om7);
            }
            int iBD8 = schema.BD8(abstractC51181Om7);
            if (iBD8 >= 0) {
                return iBD8;
            }
            throw C18O.A0V("serialized size must be non-negative, was ", iBD8);
        }
        int i = abstractC51181Om7.memoizedSerializedSize & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (schema == null) {
            schema = AbstractC50864Ofz.A0l(abstractC51181Om7);
        }
        int iBD82 = schema.BD8(abstractC51181Om7);
        if (iBD82 < 0) {
            throw C18O.A0V("serialized size must be non-negative, was ", iBD82);
        }
        abstractC51181Om7.memoizedSerializedSize = (iBD82 & Integer.MAX_VALUE) | (abstractC51181Om7.memoizedSerializedSize & Integer.MIN_VALUE);
        return iBD82;
    }

    @Override // com.google.repack.protobuf.MessageLite
    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            C51204Omd c51204Omd = new C51204Omd(bArr, serializedSize);
            writeTo(c51204Omd);
            if (c51204Omd.A01 - c51204Omd.A00 == 0) {
                return bArr;
            }
            throw AnonymousClass001.A0P("Did not write as much data as expected.");
        } catch (IOException e) {
            throw AbstractC50865Og0.A0p(this, "byte array", e);
        }
    }

    @Override // com.google.repack.protobuf.MessageLite
    public void writeTo(final OutputStream output) {
        int serializedSize = getSerializedSize();
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        PTR ptr = new PTR();
        if (serializedSize < 0) {
            throw AnonymousClass001.A0L("bufferSize must be >= 0");
        }
        int iMax = Math.max(serializedSize, 20);
        ptr.A04 = new byte[iMax];
        ptr.A00 = iMax;
        if (output == null) {
            throw AnonymousClass001.A0R("out");
        }
        ptr.A03 = output;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        writeTo(ptr);
        if (ptr.A01 > 0) {
            PTR.A00(ptr);
        }
    }
}
