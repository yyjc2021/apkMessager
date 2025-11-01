package p000X;

import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.nio.ByteOrder;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Qj0 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public C6OY A0A;
    public C52502PoU A0B;

    public Qj0(byte[] bArr, int i) {
        C133336Oj c133336Oj = new C133336Oj(bArr);
        c133336Oj.A06(i * 8);
        this.A05 = c133336Oj.A03(16);
        this.A03 = c133336Oj.A03(16);
        this.A06 = c133336Oj.A03(24);
        this.A04 = c133336Oj.A03(24);
        int iA03 = c133336Oj.A03(20);
        this.A07 = iA03;
        this.A08 = A01(iA03);
        this.A02 = AbstractC50865Og0.A07(c133336Oj, 3);
        int iA07 = AbstractC50865Og0.A07(c133336Oj, 5);
        this.A00 = iA07;
        this.A01 = A00(iA07);
        int iA032 = c133336Oj.A03(4);
        this.A09 = (c133336Oj.A03(32) & KeyPairVersion.UINT32MAX) | ((iA032 & KeyPairVersion.UINT32MAX) << 32);
        this.A0B = null;
        this.A0A = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static int A00(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int A01(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public long A02() {
        long j = this.A09;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.A07;
    }

    public C132756Mc A03(C6OY c6oy, byte[] bArr) {
        bArr[4] = -128;
        int i = this.A04;
        if (i <= 0) {
            i = -1;
        }
        C6OY c6oy2 = this.A0A;
        if (c6oy2 != null) {
            c6oy = c6oy == null ? c6oy2 : c6oy2.A00(c6oy.A01);
        }
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        c133136NoA0M.A02("audio/flac");
        c133136NoA0M.A0C = i;
        c133136NoA0M.A04 = this.A02;
        c133136NoA0M.A0J = this.A07;
        c133136NoA0M.A0F = Util.A05(ByteOrder.LITTLE_ENDIAN, this.A00);
        c133136NoA0M.A0a = Collections.singletonList(bArr);
        c133136NoA0M.A0S = c6oy;
        return AbstractC50863Ofy.A0O(c133136NoA0M);
    }

    public Qj0 A04(C52502PoU c52502PoU) {
        int i = this.A05;
        int i2 = this.A03;
        int i3 = this.A06;
        int i4 = this.A04;
        int i5 = this.A07;
        int i6 = this.A02;
        int i7 = this.A00;
        long j = this.A09;
        C6OY c6oy = this.A0A;
        Qj0 qj0 = new Qj0();
        qj0.A05 = i;
        qj0.A03 = i2;
        qj0.A06 = i3;
        qj0.A04 = i4;
        qj0.A07 = i5;
        qj0.A08 = A01(i5);
        qj0.A02 = i6;
        qj0.A00 = i7;
        qj0.A01 = A00(i7);
        qj0.A09 = j;
        qj0.A0B = c52502PoU;
        qj0.A0A = c6oy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qj0;
    }
}
