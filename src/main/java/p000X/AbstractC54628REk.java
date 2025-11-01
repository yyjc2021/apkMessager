package p000X;

import java.io.IOException;
import java.nio.charset.Charset;
import redex.C$StoreFenceHelper;

/* renamed from: X.REk */
/* loaded from: classes10.dex */
public abstract class AbstractC54628REk implements InterfaceC56191Rxp {
    public int memoizedHashCode = 0;

    public static QO1 A09(PjI pjI, PPK ppk, Class cls, String str) {
        return new QO1(pjI, (InterfaceC55583Rkq) ppk.A0G(C0RG.A0u), cls, str);
    }

    public static C51967PQc A0A(C54619REb c54619REb) {
        PQ2 pq2 = (PQ2) ((PPJ) C51967PQc.DEFAULT_INSTANCE.A0G(C0RG.A0Y));
        pq2.A09(c54619REb.A05);
        pq2.A08(c54619REb.A02);
        pq2.A07(c54619REb.A00);
        return (C51967PQc) pq2.A04();
    }

    public static PjK A0B(C51969PQe c51969PQe) {
        PjK pjKA00 = PjK.A00(c51969PQe.outputPrefixType_);
        return pjKA00 == null ? PjK.UNRECOGNIZED : pjKA00;
    }

    public static PPJ A0C(PPK ppk) {
        return (PPJ) ppk.A0G(C0RG.A0Y);
    }

    public int A0D(InterfaceC55997Rtz schema) {
        int iBD8;
        PPK ppk = (PPK) this;
        int i = ppk.memoizedSerializedSize;
        if ((i & Integer.MIN_VALUE) != 0) {
            if (schema == null) {
                schema = AbstractC50864Ofz.A0h(ppk);
            }
            iBD8 = schema.BD8(ppk);
            if (iBD8 < 0) {
                throw C18O.A0V("serialized size must be non-negative, was ", iBD8);
            }
        } else {
            iBD8 = i & Integer.MAX_VALUE;
            if (iBD8 == Integer.MAX_VALUE) {
                if (schema == null) {
                    schema = AbstractC50864Ofz.A0h(ppk);
                }
                int iBD82 = schema.BD8(ppk);
                if (iBD82 < 0) {
                    throw C18O.A0V("serialized size must be non-negative, was ", iBD82);
                }
                ppk.memoizedSerializedSize = (Integer.MAX_VALUE & iBD82) | (ppk.memoizedSerializedSize & Integer.MIN_VALUE);
                return iBD82;
            }
        }
        return iBD8;
    }

    public PPP A0E() {
        try {
            int iA0D = A0D(null);
            RKR rkr = RKR.A00;
            byte[] bArr = new byte[iA0D];
            PPN ppnA02 = PPN.A02(bArr);
            InterfaceC55997Rtz interfaceC55997RtzA0h = AbstractC50864Ofz.A0h(this);
            C52744Pse c52744Pse = ppnA02.A02;
            if (c52744Pse == null) {
                c52744Pse = new C52744Pse();
                Charset charset = AbstractC53353QDj.A04;
                c52744Pse.A00 = ppnA02;
                ppnA02.A02 = c52744Pse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            interfaceC55997RtzA0h.DMb(c52744Pse, this);
            if (ppnA02.A00 - ppnA02.A01 == 0) {
                return new PPP(bArr);
            }
            throw AnonymousClass001.A0P("Did not write as much data as expected.");
        } catch (IOException e) {
            throw AbstractC50865Og0.A0p(this, "ByteString", e);
        }
    }

    public byte[] A0F() {
        try {
            byte[] bArr = new byte[A0D(null)];
            PPN ppnA02 = PPN.A02(bArr);
            InterfaceC55997Rtz interfaceC55997RtzA0h = AbstractC50864Ofz.A0h(this);
            C52744Pse c52744Pse = ppnA02.A02;
            if (c52744Pse == null) {
                c52744Pse = new C52744Pse();
                Charset charset = AbstractC53353QDj.A04;
                c52744Pse.A00 = ppnA02;
                ppnA02.A02 = c52744Pse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            interfaceC55997RtzA0h.DMb(c52744Pse, this);
            if (ppnA02.A00 - ppnA02.A01 == 0) {
                return bArr;
            }
            throw AnonymousClass001.A0P("Did not write as much data as expected.");
        } catch (IOException e) {
            throw AbstractC50865Og0.A0p(this, "byte array", e);
        }
    }
}
