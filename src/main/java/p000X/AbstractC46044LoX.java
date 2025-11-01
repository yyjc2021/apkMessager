package p000X;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: X.LoX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46044LoX extends AbstractC90994Mq {
    public String A00;
    public long[] A01;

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
        return this.A00;
    }

    @Override // p000X.AbstractC90994Mq
    public String A03() {
        return "binary";
    }

    @Override // p000X.AbstractC90994Mq
    public void A04(OutputStream outputStream) throws IOException {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new MEu(this, outputStream));
        DataOutputStream dataOutputStream = new DataOutputStream(gZIPOutputStream);
        for (long j : this.A01) {
            dataOutputStream.writeLong(j);
        }
        gZIPOutputStream.close();
    }
}
