package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.Qyr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54239Qyr implements InterfaceC56106Rw6 {
    public int A00;
    public C6OB A01;
    public InterfaceC165187nV A02;
    public final int A03;
    public final boolean A04;
    public final byte[] A05;

    public C54239Qyr(InterfaceC165187nV interfaceC165187nV, byte[] bArr, int i, boolean z) {
        this.A05 = bArr;
        this.A03 = i;
        this.A02 = interfaceC165187nV;
        this.A04 = z;
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        this.A02 = (InterfaceC165187nV) AbstractC50867Og2.A0P(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return null;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        C24750yX.A0G(c6ob, 0);
        this.A01 = c6ob;
        InterfaceC165187nV interfaceC165187nV = this.A02;
        if (interfaceC165187nV != null) {
            interfaceC165187nV.CbJ(c6ob, EnumC139586g8.CACHED);
        }
        this.A00 = 0;
        InterfaceC165187nV interfaceC165187nV2 = this.A02;
        if (interfaceC165187nV2 != null) {
            interfaceC165187nV2.CbL(this, c6ob, false);
        }
        return this.A03;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        InterfaceC165187nV interfaceC165187nV = this.A02;
        if (interfaceC165187nV != null) {
            C6OB c6ob = this.A01;
            C6OB c6ob2 = AbstractC139646gE.A00;
            if (c6ob == null) {
                c6ob = AbstractC139646gE.A00;
            }
            interfaceC165187nV.CbD(this, c6ob, false);
            this.A02 = null;
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        int i3 = this.A03;
        int i4 = this.A00;
        int i5 = i3 - i4;
        if (i5 == 0) {
            return -1;
        }
        if (i2 > i5) {
            i2 = i5;
        }
        byte[] bArr2 = this.A05;
        if (bArr2 == null) {
            return 0;
        }
        if (i2 > 0) {
            System.arraycopy(bArr2, i4, bArr, i, i2);
            this.A00 += i2;
            InterfaceC165187nV interfaceC165187nV = this.A02;
            if (interfaceC165187nV != null) {
                C6OB c6ob = this.A01;
                C6OB c6ob2 = AbstractC139646gE.A00;
                if (c6ob == null) {
                    c6ob = AbstractC139646gE.A00;
                }
                interfaceC165187nV.BsL(this, c6ob, i2, false);
            }
        }
        return i2;
    }
}
