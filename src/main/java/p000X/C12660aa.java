package p000X;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteOrder;

/* renamed from: X.0aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12660aa {
    public int A00;
    public int A01;
    public C12660aa A02;
    public DataInputStream A03;

    private void A00() throws EOFException {
        int i;
        int i2 = this.A01;
        if (i2 >= 0 && (i = this.A00) > i2) {
            throw new EOFException(AbstractC10760Rg.A0C(i2, i, "Invalid access: limit=", ", consumed="));
        }
    }

    public byte A01() throws EOFException {
        this.A00++;
        A00();
        DataInputStream dataInputStream = this.A03;
        if (dataInputStream != null) {
            return dataInputStream.readByte();
        }
        C12660aa c12660aa = this.A02;
        if (c12660aa != null) {
            return c12660aa.A01();
        }
        throw AnonymousClass001.A0R("Source input stream was not setup.");
    }

    public int A02() throws IOException {
        this.A00 += 4;
        A00();
        DataInputStream dataInputStream = this.A03;
        if (dataInputStream != null) {
            int i = dataInputStream.readInt();
            return ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? Integer.reverseBytes(i) : i;
        }
        C12660aa c12660aa = this.A02;
        if (c12660aa != null) {
            return c12660aa.A02();
        }
        throw AnonymousClass001.A0R("Source input stream was not setup.");
    }

    public short A03() throws IOException {
        this.A00 += 2;
        A00();
        DataInputStream dataInputStream = this.A03;
        if (dataInputStream != null) {
            short s = dataInputStream.readShort();
            return ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? Short.reverseBytes(s) : s;
        }
        C12660aa c12660aa = this.A02;
        if (c12660aa != null) {
            return c12660aa.A03();
        }
        throw AnonymousClass001.A0R("Source input stream was not setup.");
    }

    public void A04(int i) throws IOException {
        this.A00 += i;
        A00();
        DataInputStream dataInputStream = this.A03;
        if (dataInputStream != null) {
            dataInputStream.skipBytes(i);
            return;
        }
        C12660aa c12660aa = this.A02;
        if (c12660aa == null) {
            throw AnonymousClass001.A0R("Source input stream was not setup.");
        }
        c12660aa.A04(i);
    }

    public void A05(byte[] bArr) throws IOException {
        this.A00 += bArr.length;
        A00();
        DataInputStream dataInputStream = this.A03;
        if (dataInputStream != null) {
            dataInputStream.readFully(bArr);
            return;
        }
        C12660aa c12660aa = this.A02;
        if (c12660aa == null) {
            throw AnonymousClass001.A0R("Source input stream was not setup.");
        }
        c12660aa.A05(bArr);
    }
}
