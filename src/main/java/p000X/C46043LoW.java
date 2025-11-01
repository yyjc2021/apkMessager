package p000X;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.LoW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46043LoW extends AbstractC90994Mq {
    public byte[] A00;

    @Override // p000X.AbstractC90994Mq
    public long A00() {
        return -1L;
    }

    @Override // p000X.AbstractC90994Mq
    public String A01() {
        return null;
    }

    @Override // p000X.AbstractC90994Mq
    public String A02() {
        return "message";
    }

    @Override // p000X.AbstractC90994Mq
    public String A03() {
        return "binary";
    }

    @Override // p000X.AbstractC90994Mq
    public void A04(OutputStream outputStream) throws IOException {
        C24750yX.A0G(outputStream, 0);
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.write(this.A00);
        dataOutputStream.close();
    }
}
