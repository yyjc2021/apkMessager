package p000X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.2EG */
/* loaded from: classes2.dex */
public final class C2EG {
    public final C2EF A00;
    public final C4GQ A01;

    public C2EG(C2EF c2ef, C4GQ c4gq) {
        C24750yX.A0G(c2ef, 2);
        this.A01 = c4gq;
        this.A00 = c2ef;
    }

    public /* bridge */ /* synthetic */ C54292bT A00(InputStream inputStream, int i) throws IOException {
        C24750yX.A0G(inputStream, 0);
        C54172bG c54172bG = new C54172bG(this.A01, i);
        try {
            this.A00.A00(inputStream, c54172bG);
            return c54172bG.A00();
        } finally {
            c54172bG.close();
        }
    }

    public /* bridge */ /* synthetic */ C54292bT A01(byte[] bArr) throws IOException {
        C24750yX.A0G(bArr, 0);
        C4GQ c4gq = this.A01;
        int length = bArr.length;
        C54172bG c54172bG = new C54172bG(c4gq, length);
        try {
            try {
                c54172bG.write(bArr, 0, length);
                return c54172bG.A00();
            } catch (IOException e) {
                AbstractC17230jx.A00(e);
                throw C0RU.createAndThrow();
            }
        } finally {
            c54172bG.close();
        }
    }
}
