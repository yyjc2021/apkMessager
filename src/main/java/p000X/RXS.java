package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXS implements Iterator {

    /* renamed from: $t */
    public final int f3211$t;
    public int A00;
    public final int A01;
    public final Object A02;

    public RXS(final AbstractC51192OmL this$0) {
        this.f3211$t = 2;
        this.A02 = this$0;
        this.A00 = 0;
        this.A01 = this$0.A02();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A01;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i;
        byte[] bArr;
        byte[] bArr2;
        int i2;
        byte b;
        switch (this.f3211$t) {
            case 0:
                i = this.A00;
                if (i >= this.A01) {
                    throw AnonymousClass001.A14();
                }
                this.A00 = i + 1;
                PPP ppp = (PPP) ((RKR) this.A02);
                if (!(ppp instanceof PPO)) {
                    bArr = ppp.bytes;
                    b = bArr[i];
                    return Byte.valueOf(b);
                }
                PPO ppo = (PPO) ppp;
                bArr2 = ppo.bytes;
                i2 = ppo.bytesOffset;
                b = bArr2[i2 + i];
                return Byte.valueOf(b);
            case 1:
                i = this.A00;
                if (i >= this.A01) {
                    throw AnonymousClass001.A14();
                }
                this.A00 = i + 1;
                C51997PRm c51997PRm = (C51997PRm) ((RKS) this.A02);
                if (!(c51997PRm instanceof C51996PRl)) {
                    bArr = c51997PRm.bytes;
                    b = bArr[i];
                    return Byte.valueOf(b);
                }
                C51996PRl c51996PRl = (C51996PRl) c51997PRm;
                bArr2 = c51996PRl.bytes;
                i2 = c51996PRl.bytesOffset;
                b = bArr2[i2 + i];
                return Byte.valueOf(b);
            case 2:
                i = this.A00;
                if (i >= this.A01) {
                    throw AnonymousClass001.A14();
                }
                this.A00 = i + 1;
                C51193OmM c51193OmM = (C51193OmM) ((AbstractC51192OmL) this.A02);
                if (!(c51193OmM instanceof PTN)) {
                    bArr = c51193OmM.bytes;
                    b = bArr[i];
                    return Byte.valueOf(b);
                }
                PTN ptn = (PTN) c51193OmM;
                bArr2 = ptn.bytes;
                i2 = ptn.bytesOffset;
                b = bArr2[i2 + i];
                return Byte.valueOf(b);
            default:
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3211$t) {
            case 0:
                throw AnonymousClass001.A0p();
            case 1:
                throw AnonymousClass001.A0p();
            case 2:
                throw AnonymousClass001.A0p();
            default:
                return;
        }
    }

    public RXS(final RKR this$0) {
        this.f3211$t = 0;
        this.A02 = this$0;
        this.A00 = 0;
        this.A01 = this$0.A02();
    }

    public RXS(final RKS this$0) {
        this.f3211$t = 1;
        this.A02 = this$0;
        this.A00 = 0;
        this.A01 = this$0.A02();
    }

    public RXS(int i) {
        this.f3211$t = i;
    }
}
