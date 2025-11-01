package p000X;

import com.google.common.p123io.Files;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class OCM implements Runnable {
    public static final String __redex_internal_original_name = "TimedMicroStorage$maybeWrite$1$1";
    public final /* synthetic */ C111255Jn A00;
    public final /* synthetic */ C142046ki A01;

    public OCM(C111255Jn c111255Jn, C142046ki c142046ki) {
        this.A00 = c111255Jn;
        this.A01 = c142046ki;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        C111255Jn c111255Jn = this.A00;
        C142046ki c142046ki = this.A01;
        try {
            c111255Jn.A03.set(false);
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(C111255Jn.A00(c111255Jn));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                C111265Jo c111265Jo = c142046ki.A00;
                synchronized (c111265Jo) {
                    dataOutputStream.writeInt(3);
                    dataOutputStream.writeLong(c111265Jo.A00);
                    dataOutputStream.writeLong(c111265Jo.A02);
                    dataOutputStream.writeLong(c111265Jo.A01);
                    dataOutputStream.writeLong(c111265Jo.A03);
                    dataOutputStream.writeLong(c111265Jo.A05);
                    dataOutputStream.writeLong(c111265Jo.A04);
                    c111265Jo.A0H.A01(dataOutputStream);
                    c111265Jo.A0I.A01(dataOutputStream);
                    dataOutputStream.writeLong(c111265Jo.A06);
                    dataOutputStream.writeLong(c111265Jo.A07);
                }
                Files.A04(C111255Jn.A00(c111255Jn), byteArrayOutputStream.toByteArray());
            } finally {
                fileOutputStreamA0b.close();
            }
        } catch (IOException e) {
            String str = C111255Jn.A07;
            C18960nH.A0R(str, e, "Cannot write to storage");
            c111255Jn.A00.softReport(str, "Cannot store video accumulated stats", e);
        }
    }
}
