package p000X;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: X.6OP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6OP {
    public final ByteArrayOutputStream A00;
    public final DataOutputStream A01;

    public C6OP() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.A00 = byteArrayOutputStream;
        this.A01 = new DataOutputStream(byteArrayOutputStream);
    }

    public byte[] A00(C54209QyN c54209QyN) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.A00;
        byteArrayOutputStream.reset();
        try {
            DataOutputStream dataOutputStream = this.A01;
            dataOutputStream.writeBytes(c54209QyN.A02);
            dataOutputStream.writeByte(0);
            String str = c54209QyN.A03;
            if (str == null) {
                str = "";
            }
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(c54209QyN.A00);
            dataOutputStream.writeLong(c54209QyN.A01);
            dataOutputStream.write(c54209QyN.A04);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
