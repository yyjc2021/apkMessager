package p000X;

import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.collect.ImmutableList;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QQF {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public C7B7 A06;
    public InterfaceC55965RtN A07;
    public InterfaceC55854Rr6 A08;
    public boolean A0A;
    public boolean A0B;
    public final C53549QNo A0C = new C53549QNo();
    public QH5 A09 = new QH5();

    public boolean A01(C6OJ c6oj, QH5 qh5, long j) {
        C133136No c133136NoA0N;
        if (this instanceof C51490OuB) {
            C51490OuB c51490OuB = (C51490OuB) this;
            if (C51490OuB.A00(c6oj, C51490OuB.A02)) {
                byte[] bArrCopyOf = Arrays.copyOf(c6oj.A02, c6oj.A00);
                int i = bArrCopyOf[9] & 255;
                ArrayList arrayListA01 = QSa.A01(bArrCopyOf);
                if (qh5.A00 != null) {
                    return true;
                }
                c133136NoA0N = AbstractC50863Ofy.A0M();
                c133136NoA0N.A01("audio/ogg");
                c133136NoA0N.A02("audio/opus");
                c133136NoA0N.A04 = i;
                c133136NoA0N.A0J = 48000;
                c133136NoA0N.A0a = arrayListA01;
            } else {
                boolean zA00 = C51490OuB.A00(c6oj, C51490OuB.A01);
                C132756Mc c132756Mc = qh5.A00;
                if (!zA00) {
                    AbstractC116205dI.A02(c132756Mc);
                    return false;
                }
                AbstractC116205dI.A02(c132756Mc);
                if (c51490OuB.A00) {
                    return true;
                }
                c51490OuB.A00 = true;
                c6oj.A0Y(8);
                C6OY c6oyA00 = AbstractC53792QbO.A00(ImmutableList.copyOf(AbstractC53792QbO.A01(c6oj, false, false).A00));
                if (c6oyA00 == null) {
                    return true;
                }
                C132756Mc c132756Mc2 = qh5.A00;
                c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc2);
                C6OY c6oy = c132756Mc2.A0U;
                if (c6oy != null) {
                    c6oyA00 = c6oyA00.A00(c6oy.A01);
                }
                c133136NoA0N.A0S = c6oyA00;
            }
            qh5.A00 = AbstractC50863Ofy.A0O(c133136NoA0N);
            return true;
        }
        C51488Ou9 c51488Ou9 = (C51488Ou9) this;
        byte[] bArr = c6oj.A02;
        C52707Prz c52707Prz = c51488Ou9.A00;
        if (c52707Prz == null) {
            C52707Prz c52707Prz2 = new C52707Prz();
            C133336Oj c133336Oj = new C133336Oj(bArr);
            c133336Oj.A06(136);
            c52707Prz2.A04 = c133336Oj.A03(16);
            c52707Prz2.A02 = c133336Oj.A03(16);
            c52707Prz2.A05 = c133336Oj.A03(24);
            c52707Prz2.A03 = c133336Oj.A03(24);
            c52707Prz2.A06 = c133336Oj.A03(20);
            c52707Prz2.A01 = AbstractC50865Og0.A07(c133336Oj, 3);
            c52707Prz2.A00 = AbstractC50865Og0.A07(c133336Oj, 5);
            c52707Prz2.A07 = (c133336Oj.A03(32) & KeyPairVersion.UINT32MAX) | ((c133336Oj.A03(4) & KeyPairVersion.UINT32MAX) << 32);
            c52707Prz2.A09 = null;
            c52707Prz2.A08 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51488Ou9.A00 = c52707Prz2;
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 9, c6oj.A00);
            bArrCopyOfRange[4] = -128;
            int i2 = c52707Prz2.A03;
            if (i2 <= 0) {
                i2 = -1;
            }
            C6OY c6oy2 = c52707Prz2.A08;
            C6OY c6oy3 = c6oy2 != null ? c6oy2 : null;
            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
            c133136NoA0M.A02("audio/flac");
            c133136NoA0M.A0C = i2;
            c133136NoA0M.A04 = c52707Prz2.A01;
            c133136NoA0M.A0J = c52707Prz2.A06;
            c133136NoA0M.A0F = Util.A05(ByteOrder.LITTLE_ENDIAN, c52707Prz2.A00);
            c133136NoA0M.A0a = Collections.singletonList(bArrCopyOfRange);
            c133136NoA0M.A0S = c6oy3;
            C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(AbstractC50863Ofy.A0O(c133136NoA0M));
            c133136NoA0N2.A01("audio/ogg");
            qh5.A00 = AbstractC50863Ofy.A0O(c133136NoA0N2);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) != 3) {
            if (b != -1) {
                return true;
            }
            C54314R0i c54314R0i = c51488Ou9.A01;
            if (c54314R0i != null) {
                c54314R0i.A00 = j;
                qh5.A01 = c54314R0i;
            }
            AbstractC116205dI.A01(qh5.A00);
            return false;
        }
        c6oj.A0Y(1);
        int iA0D = c6oj.A0D();
        long j2 = c6oj.A01 + iA0D;
        int i3 = iA0D / 18;
        long[] jArrCopyOf = new long[i3];
        long[] jArrCopyOf2 = new long[i3];
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            long jA0K = c6oj.A0K();
            if (jA0K == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i4);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i4);
                break;
            }
            jArrCopyOf[i4] = jA0K;
            jArrCopyOf2[i4] = c6oj.A0K();
            c6oj.A0Y(2);
            i4++;
        }
        c6oj.A0Y((int) (j2 - c6oj.A01));
        C52429PnA c52429PnA = new C52429PnA();
        c52429PnA.A01 = jArrCopyOf;
        c52429PnA.A00 = jArrCopyOf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i5 = c52707Prz.A04;
        int i6 = c52707Prz.A02;
        int i7 = c52707Prz.A05;
        int i8 = c52707Prz.A03;
        int i9 = c52707Prz.A06;
        int i10 = c52707Prz.A01;
        int i11 = c52707Prz.A00;
        long j3 = c52707Prz.A07;
        C6OY c6oy4 = c52707Prz.A08;
        C52707Prz c52707Prz3 = new C52707Prz();
        c52707Prz3.A04 = i5;
        c52707Prz3.A02 = i6;
        c52707Prz3.A05 = i7;
        c52707Prz3.A03 = i8;
        c52707Prz3.A06 = i9;
        c52707Prz3.A01 = i10;
        c52707Prz3.A00 = i11;
        c52707Prz3.A07 = j3;
        c52707Prz3.A09 = c52429PnA;
        c52707Prz3.A08 = c6oy4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51488Ou9.A00 = c52707Prz3;
        C54314R0i c54314R0i2 = new C54314R0i();
        c54314R0i2.A03 = c52707Prz3;
        c54314R0i2.A02 = c52429PnA;
        c54314R0i2.A00 = -1L;
        c54314R0i2.A01 = -1L;
        c51488Ou9.A01 = c54314R0i2;
        return true;
    }

    public void A02(boolean z) {
        int i;
        if (z) {
            this.A09 = new QH5();
            this.A04 = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.A01 = i;
        this.A05 = -1L;
        this.A02 = 0L;
    }
}
