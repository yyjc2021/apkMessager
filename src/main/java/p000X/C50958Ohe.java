package p000X;

import android.net.Uri;
import java.util.Map;

/* renamed from: X.Ohe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50958Ohe implements InterfaceC56106Rw6 {
    public long A00;
    public boolean A01;
    public final InterfaceC56106Rw6 A02;
    public final boolean A03;
    public final InterfaceC55851Rr3 A04;

    public C50958Ohe(InterfaceC55851Rr3 interfaceC55851Rr3, InterfaceC56106Rw6 interfaceC56106Rw6, boolean z) {
        this.A02 = interfaceC56106Rw6;
        this.A04 = interfaceC55851Rr3;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        C24750yX.A0G(interfaceC55897Rrz, 0);
        this.A02.A7p(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public Map BAo() {
        Map mapBAo = this.A02.BAo();
        C24750yX.A0C(mapBAo);
        return mapBAo;
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A02.BME();
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        C24750yX.A0G(c6ob, 0);
        long jCf9 = this.A02.Cf9(c6ob);
        this.A00 = jCf9;
        if (jCf9 == 0) {
            return 0L;
        }
        if (c6ob.A03 == -1 && jCf9 != -1) {
            c6ob = c6ob.A00(0L, jCf9);
        }
        this.A01 = true;
        this.A04.CfE(c6ob);
        return this.A00;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        try {
            this.A02.close();
        } finally {
            if (this.A01) {
                this.A01 = false;
                this.A04.close();
            }
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        if (this.A00 == 0) {
            return -1;
        }
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A02;
        int i3 = interfaceC56106Rw6.read(bArr, i, i2);
        if (i3 <= 0) {
            return i3;
        }
        if (!this.A03 || !(interfaceC56106Rw6 instanceof InterfaceC163887lD) || !((InterfaceC163887lD) interfaceC56106Rw6).DB3(null)) {
            this.A04.write(bArr, i, i3);
        }
        long j = this.A00;
        if (j == -1) {
            return i3;
        }
        this.A00 = j - i3;
        return i3;
    }
}
