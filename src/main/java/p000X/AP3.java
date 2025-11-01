package p000X;

import android.media.AudioRecord;
import android.util.Pair;
import java.util.Arrays;

/* loaded from: classes5.dex */
public final class AP3 implements Runnable {
    public static final String __redex_internal_original_name = "AudioRecorder$recordingRunnable$1";
    public final /* synthetic */ A5g A00;

    public AP3(A5g a5g) {
        this.A00 = a5g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A5g a5g = this.A00;
        C8EJ c8ej = a5g.A0B;
        c8ej.A01("recAR");
        int i = a5g.A07;
        byte[] bArr = new byte[i];
        while (true) {
            Integer num = a5g.A0F;
            Integer num2 = C0RG.A0C;
            if (num != num2) {
                c8ej.A01("recRECs");
                return;
            }
            if (a5g.A0F == num2) {
                c8ej.A01("rbAR");
                AudioRecord audioRecord = a5g.A04;
                if (audioRecord == null) {
                    throw AnonymousClass001.A0O();
                }
                int i2 = audioRecord.read(bArr, 0, i);
                c8ej.A01("rbARs");
                long jNanoTime = System.nanoTime();
                if (a5g.A0F == num2) {
                    if (i2 > 0) {
                        a5g.A03++;
                        C209519xh c209519xhAW4 = a5g.A09.AW4();
                        if (c209519xhAW4 != null) {
                            c209519xhAW4.A0D += i2;
                            c209519xhAW4.A09++;
                        }
                        if (!a5g.A05) {
                            a5g.A05 = true;
                            c8ej.A01("ffAR");
                            a5g.A0C.C66();
                            c8ej.A01("ffARs");
                        }
                        c8ej.A01("daAR");
                        Pair pairA00 = A5g.A00(a5g, jNanoTime);
                        A54 a54 = a5g.A0A;
                        if (A5R.A00(a54.A02) * Integer.bitCount(a54.A01) > 0) {
                            a5g.A02 += i2 / r0;
                        }
                        Number numberValueOf = (Number) pairA00.first;
                        if (!AnonymousClass001.A1U(pairA00.second)) {
                            if (a5g.A06 || numberValueOf.longValue() < 0) {
                                numberValueOf = Long.valueOf(jNanoTime);
                            }
                            InterfaceC22194AhS interfaceC22194AhS = a5g.A0C;
                            C24750yX.A0F(numberValueOf);
                            interfaceC22194AhS.BzD(numberValueOf.longValue(), i2, bArr);
                            c8ej.A01("daARs");
                        }
                    } else if (i2 == 0) {
                        c8ej.A01("oerAR");
                        C209519xh c209519xhAW42 = a5g.A09.AW4();
                        if (c209519xhAW42 != null) {
                            c209519xhAW42.A07++;
                        }
                    } else {
                        c8ej.A01("oreAR");
                        C209519xh c209519xhAW43 = a5g.A09.AW4();
                        if (c209519xhAW43 != null) {
                            c209519xhAW43.A0A++;
                        }
                        C51782P2n c51782P2n = new C51782P2n(i2 == -3 ? 22004 : 22003, C18N.A0x(null, "Failure to read input data, bytesRead=%d", Arrays.copyOf(AnonymousClass001.A1Z(i2), 1)));
                        A5g.A02(c51782P2n, a5g);
                        a5g.A0C.C3F(c51782P2n);
                    }
                }
            }
        }
    }
}
