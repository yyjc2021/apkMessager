package p000X;

import com.google.repack.protobuf.CodedOutputStream;

/* renamed from: X.Omd */
/* loaded from: classes10.dex */
public final class C51204Omd extends CodedOutputStream {
    public int A00;
    public final int A01;
    public final byte[] A02;

    public C51204Omd(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            throw C18O.A0T("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", AbstractC44815L6u.A1Z(Integer.valueOf(length), 0, i));
        }
        this.A02 = bArr;
        this.A00 = 0;
        this.A01 = i;
    }

    public static final void A00(C51204Omd c51204Omd, byte[] bArr, int i, int i2) throws Pcw {
        try {
            System.arraycopy(bArr, i, c51204Omd.A02, c51204Omd.A00, i2);
            c51204Omd.A00 += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new Pcw(AbstractC10760Rg.A0Z("CodedOutputStream was writing to a flat byte array and ran out of space.: ", String.format("Pos: %d, limit: %d, len: %d", AbstractC44815L6u.A1Z(Integer.valueOf(c51204Omd.A00), c51204Omd.A01, i2))), e);
        }
    }
}
