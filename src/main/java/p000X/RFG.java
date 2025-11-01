package p000X;

import java.io.IOException;
import java.nio.charset.Charset;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RFG implements InterfaceC56192Rxq {
    public int A00 = 0;

    public static PSV A07(AbstractC51992PRh abstractC51992PRh) {
        return (PSV) abstractC51992PRh.A0A(C0RG.A0Y);
    }

    public int A08(InterfaceC55998Ru0 schema) {
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) this;
        if (abstractC51992PRh.A0B()) {
            if (schema == null) {
                schema = AbstractC50866Og1.A0b(abstractC51992PRh);
            }
            int iBD8 = schema.BD8(abstractC51992PRh);
            if (iBD8 >= 0) {
                return iBD8;
            }
            throw C18O.A0V("serialized size must be non-negative, was ", iBD8);
        }
        int i = abstractC51992PRh.A00 & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (schema == null) {
            schema = AbstractC50866Og1.A0b(abstractC51992PRh);
        }
        int iBD82 = schema.BD8(abstractC51992PRh);
        if (iBD82 < 0) {
            throw C18O.A0V("serialized size must be non-negative, was ", iBD82);
        }
        abstractC51992PRh.A00 = (iBD82 & Integer.MAX_VALUE) | (abstractC51992PRh.A00 & Integer.MIN_VALUE);
        return iBD82;
    }

    public byte[] A09() {
        try {
            int iA08 = A08(null);
            byte[] bArr = new byte[iA08];
            C51995PRk c51995PRk = new C51995PRk();
            if (((iA08 - iA08) | iA08) < 0) {
                Integer numValueOf = Integer.valueOf(iA08);
                throw C18O.A0T("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{numValueOf, 0, numValueOf});
            }
            c51995PRk.A03 = bArr;
            c51995PRk.A01 = 0;
            c51995PRk.A00 = iA08;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC55998Ru0 interfaceC55998Ru0A0b = AbstractC50866Og1.A0b(this);
            C52745Psf c52745Psf = c51995PRk.A02;
            if (c52745Psf == null) {
                c52745Psf = new C52745Psf();
                Charset charset = AbstractC53354QDk.A04;
                c52745Psf.A00 = c51995PRk;
                c51995PRk.A02 = c52745Psf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            interfaceC55998Ru0A0b.DMc(c52745Psf, this);
            if (c51995PRk.A00 - c51995PRk.A01 == 0) {
                return bArr;
            }
            throw AnonymousClass001.A0P("Did not write as much data as expected.");
        } catch (IOException e) {
            throw AbstractC50865Og0.A0p(this, "byte array", e);
        }
    }
}
