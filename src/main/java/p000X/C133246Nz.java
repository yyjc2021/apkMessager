package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.6Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133246Nz implements InterfaceC56106Rw6 {
    public long A00;
    public Uri A01;
    public Map A02;
    public final InterfaceC56106Rw6 A03;

    public C133246Nz(InterfaceC56106Rw6 interfaceC56106Rw6) {
        if (interfaceC56106Rw6 == null) {
            AbstractC116205dI.A01(interfaceC56106Rw6);
            throw C0RU.createAndThrow();
        }
        this.A03 = interfaceC56106Rw6;
        this.A01 = Uri.EMPTY;
        this.A02 = Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        AbstractC116205dI.A01(interfaceC55897Rrz);
        this.A03.A7p(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public Map BAo() {
        return this.A03.BAo();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A03.BME();
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        this.A01 = c6ob.A06;
        this.A02 = Collections.emptyMap();
        try {
            InterfaceC56106Rw6 interfaceC56106Rw6 = this.A03;
            long jCf9 = interfaceC56106Rw6.Cf9(c6ob);
            Uri uriBME = interfaceC56106Rw6.BME();
            if (uriBME != null) {
                this.A01 = uriBME;
            }
            this.A02 = interfaceC56106Rw6.BAo();
            return jCf9;
        } catch (Throwable th) {
            InterfaceC56106Rw6 interfaceC56106Rw62 = this.A03;
            Uri uriBME2 = interfaceC56106Rw62.BME();
            if (uriBME2 != null) {
                this.A01 = uriBME2;
            }
            this.A02 = interfaceC56106Rw62.BAo();
            throw th;
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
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
