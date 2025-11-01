package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHB implements InterfaceC56105Rw5 {
    public long A00;
    public Uri A01;
    public Map A02;
    public final InterfaceC56105Rw5 A03;

    public RHB(InterfaceC56105Rw5 interfaceC56105Rw5) {
        AbstractC116205dI.A01(interfaceC56105Rw5);
        this.A03 = interfaceC56105Rw5;
        this.A01 = Uri.EMPTY;
        this.A02 = Collections.emptyMap();
    }

    public static QJN A00(C53717QYy c53717QYy, RHB rhb) {
        Uri uri = rhb.A01;
        Map map = rhb.A02;
        QJN qjn = new QJN();
        qjn.A01 = c53717QYy;
        qjn.A00 = uri;
        qjn.A02 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qjn;
    }

    @Override // p000X.InterfaceC56105Rw5
    public Map BAo() {
        return this.A03.BAo();
    }

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        return this.A03.BME();
    }

    @Override // p000X.InterfaceC56105Rw5
    public long CfB(C53717QYy c53717QYy) {
        this.A01 = c53717QYy.A05;
        this.A02 = Collections.emptyMap();
        try {
            InterfaceC56105Rw5 interfaceC56105Rw5 = this.A03;
            long jCfB = interfaceC56105Rw5.CfB(c53717QYy);
            Uri uriBME = interfaceC56105Rw5.BME();
            if (uriBME != null) {
                this.A01 = uriBME;
            }
            this.A02 = interfaceC56105Rw5.BAo();
            return jCfB;
        } catch (Throwable th) {
            InterfaceC56105Rw5 interfaceC56105Rw52 = this.A03;
            Uri uriBME2 = interfaceC56105Rw52.BME();
            if (uriBME2 != null) {
                this.A01 = uriBME2;
            }
            this.A02 = interfaceC56105Rw52.BAo();
            throw th;
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() {
        this.A03.close();
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        int i3 = this.A03.read(bArr, i, i2);
        if (i3 != -1) {
            this.A00 += i3;
        }
        return i3;
    }
}
