package p000X;

import androidx.media3.common.util.Util;
import java.io.IOException;

/* renamed from: X.Qzn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54293Qzn implements InterfaceC133076Ni {
    public long A00;
    public C132756Mc A01;
    public C6OP A02;
    public C52611PqI A03;
    public long[] A04;
    public int A05;
    public boolean A06;
    public boolean A07;

    public void A00(long j) {
        int iA06 = Util.A06(this.A04, j, true);
        this.A05 = iA06;
        if (!this.A06 || iA06 != this.A04.length) {
            j = -9223372036854775807L;
        }
        this.A00 = j;
    }

    public void A01(C52611PqI c52611PqI, boolean z) {
        int i = this.A05;
        long j = i == 0 ? -9223372036854775807L : this.A04[i - 1];
        this.A06 = z;
        this.A03 = c52611PqI;
        long[] jArr = c52611PqI.A02;
        this.A04 = jArr;
        long j2 = this.A00;
        if (j2 != -9223372036854775807L) {
            A00(j2);
        } else if (j != -9223372036854775807L) {
            this.A05 = Util.A06(jArr, j, false);
        }
    }

    @Override // p000X.InterfaceC133076Ni
    public boolean BaO() {
        return true;
    }

    @Override // p000X.InterfaceC133076Ni
    public void Bji() {
    }

    @Override // p000X.InterfaceC133076Ni
    public int Cks(C6KI c6ki, C6KH c6kh, int i) throws IOException {
        int i2 = this.A05;
        boolean zA1P = AnonymousClass001.A1P(i2, this.A04.length);
        if (zA1P && !this.A06) {
            ((AbstractC50902Ogg) c6ki).A00 = 4;
            return -4;
        }
        if ((i & 2) != 0 || !this.A07) {
            c6kh.A00 = this.A01;
            this.A07 = true;
            return -5;
        }
        if (zA1P) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.A05 = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] bArrA00 = this.A02.A00(this.A03.A03[i2]);
            c6ki.A03(bArrA00.length);
            c6ki.A01.put(bArrA00);
        }
        c6ki.A00 = this.A04[i2];
        ((AbstractC50902Ogg) c6ki).A00 = 1;
        return -4;
    }

    @Override // p000X.InterfaceC133076Ni
    public int DB4(long j) {
        int iMax = Math.max(this.A05, Util.A06(this.A04, j, true));
        int i = iMax - this.A05;
        this.A05 = iMax;
        return i;
    }
}
