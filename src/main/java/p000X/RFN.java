package p000X;

import com.google.repack.protobuf.CodedOutputStream;
import com.google.repack.protobuf.MessageLite;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RFN implements InterfaceC55989Rtq {
    public QTf A00;
    public MessageLite A01;
    public QZE A02;

    public static RFN A00(QTf unknownFieldSchema, MessageLite extensionSchema, QZE defaultInstance) {
        RFN rfn = new RFN();
        rfn.A02 = defaultInstance;
        rfn.A00 = unknownFieldSchema;
        rfn.A01 = extensionSchema;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rfn;
    }

    @Override // p000X.InterfaceC55989Rtq
    public boolean AS4(Object message, Object other) {
        return ((AbstractC51181Om7) message).unknownFields.equals(((AbstractC51181Om7) other).unknownFields);
    }

    @Override // p000X.InterfaceC55989Rtq
    public int BD8(Object message) {
        C51199OmU c51199OmU = ((AbstractC51181Om7) message).unknownFields;
        int i = c51199OmU.A01;
        if (i != -1) {
            return i;
        }
        int iA01 = 0;
        for (int i2 = 0; i2 < c51199OmU.A00; i2++) {
            iA01 += 2 + CodedOutputStream.A01(c51199OmU.A03[i2] >>> 3) + 1 + AbstractC51206Omg.A04((AbstractC51192OmL) c51199OmU.A04[i2]) + 1;
        }
        c51199OmU.A01 = iA01;
        return iA01;
    }

    @Override // p000X.InterfaceC55989Rtq
    public int BS4(Object message) {
        return ((AbstractC51181Om7) message).unknownFields.hashCode();
    }

    @Override // p000X.InterfaceC55989Rtq
    public final boolean BYN(Object message) {
        throw AnonymousClass001.A0R("extensions");
    }

    @Override // p000X.InterfaceC55989Rtq
    public void Bi4(Object message) {
        C51199OmU c51199OmU = ((AbstractC51181Om7) message).unknownFields;
        if (c51199OmU.A02) {
            c51199OmU.A02 = false;
        }
        throw AnonymousClass001.A0R("extensions");
    }

    @Override // p000X.InterfaceC55989Rtq
    public void Bjz(Object message, Object other) {
        AbstractC54028QmY.A04(message, other);
    }

    @Override // p000X.InterfaceC55989Rtq
    public void Bk4(C51187OmF message, C51185OmD reader, Object extensionRegistry) {
        this.A02.A00(extensionRegistry);
        throw AnonymousClass001.A0R("ensureExtensionsAreMutable");
    }

    @Override // p000X.InterfaceC55989Rtq
    public AbstractC51181Om7 BlI() {
        MessageLite messageLite = this.A01;
        if (messageLite instanceof AbstractC51181Om7) {
            return (AbstractC51181Om7) ((AbstractC51181Om7) messageLite).dynamicMethod(PdU.NEW_MUTABLE_INSTANCE, null, null);
        }
        AbstractC51198OmT abstractC51198OmT = (AbstractC51198OmT) messageLite.newBuilderForType();
        AbstractC51181Om7 abstractC51181Om7 = abstractC51198OmT.A00;
        if (abstractC51181Om7.A0C()) {
            abstractC51181Om7.A0B();
        }
        return abstractC51198OmT.A00;
    }

    @Override // p000X.InterfaceC55989Rtq
    public void DMd(C51205Omf message, Object writer) {
        throw AnonymousClass001.A0R("extensions");
    }
}
