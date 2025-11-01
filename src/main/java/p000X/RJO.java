package p000X;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class RJO implements Closeable {
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public C53597QQu A04;
    public Qm5 A05;
    public PhG A06;
    public QON A07;
    public RJO A08;
    public RJO A09;
    public RJO A0A;
    public RJM A0B;
    public QOG A0C;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RJM rjm = this.A0B;
        if (rjm == null) {
            throw AnonymousClass001.A0P("response is not eligible for a body and must not be closed");
        }
        rjm.close();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Response{protocol=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC22351AkC.A00(89));
        sbA0k.append(this.A00);
        sbA0k.append(", message=");
        sbA0k.append(this.A03);
        sbA0k.append(", url=");
        sbA0k.append(this.A07.A03);
        return AnonymousClass001.A0f(sbA0k);
    }
}
