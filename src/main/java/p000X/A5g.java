package p000X;

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.os.Handler;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class A5g {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public AudioRecord A04;
    public boolean A05;
    public boolean A06;
    public final int A07;
    public final Handler A08;
    public final InterfaceC21926Ack A09;
    public final A54 A0A;
    public final C8EJ A0B;
    public final InterfaceC22194AhS A0C;
    public final Runnable A0D;
    public final boolean A0E;
    public volatile Integer A0F;

    public A5g(Handler handler, InterfaceC21926Ack interfaceC21926Ack, A54 a54, InterfaceC22194AhS interfaceC22194AhS, int i, boolean z) {
        C18O.A1M(handler, 2, interfaceC21926Ack);
        this.A0A = a54;
        this.A08 = handler;
        this.A0C = interfaceC22194AhS;
        this.A09 = interfaceC21926Ack;
        this.A0E = z;
        C8EJ c8ej = new C8EJ();
        this.A0B = c8ej;
        this.A0D = new AP3(this);
        this.A0F = C0RG.A00;
        this.A07 = a54.A04;
        int i2 = a54.A05;
        int i3 = a54.A01;
        int i4 = a54.A02;
        int minBufferSize = AudioRecord.getMinBufferSize(i2, i3, i4);
        this.A00 = minBufferSize;
        this.A00 = minBufferSize > 0 ? Math.min(minBufferSize * i, 409600) : 409600;
        c8ej.A01("c");
        a54.toString();
        A5R.A00(i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Pair A00(A5g a5g, long j) {
        long j2;
        int i;
        if (a5g.A06) {
            j2 = -1;
        } else if (a5g.A04 != null) {
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            AudioRecord audioRecord = a5g.A04;
            if (audioRecord == null) {
                throw AnonymousClass001.A0O();
            }
            int timestamp = audioRecord.getTimestamp(audioTimestamp, 0);
            if (a5g.A03 == 1) {
                long j3 = audioTimestamp.nanoTime;
                long j4 = audioTimestamp.framePosition;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long j5 = j - j3;
                timeUnit.toMillis(j5);
                Long lValueOf = Long.valueOf(j4);
                C209519xh c209519xhAW4 = a5g.A09.AW4();
                if (c209519xhAW4 != null) {
                    if (timestamp == 0) {
                        c209519xhAW4.A03 = j3 == 0 ? -2L : j3 < 0 ? -3L : timeUnit.toMillis(j5);
                        c209519xhAW4.A0H = lValueOf;
                        i = a5g.A0A.A05;
                        long j6 = a5g.A02;
                        if (i >= 0) {
                            throw AnonymousClass001.A0L("sampleRate must be greater than 0.");
                        }
                        if (j6 < 0) {
                            throw AnonymousClass001.A0L("framePosition must be no less than 0.");
                        }
                        long nanos = audioTimestamp.nanoTime + (((j6 - audioTimestamp.framePosition) * TimeUnit.SECONDS.toNanos(1L)) / i);
                        j2 = nanos >= 0 ? nanos : 0L;
                        C209519xh c209519xhAW42 = a5g.A09.AW4();
                        if (c209519xhAW42 != null) {
                            if (a5g.A03 == 1) {
                                c209519xhAW42.A02 = TimeUnit.NANOSECONDS.toMillis(j - j2);
                            }
                            if (audioTimestamp.framePosition < 0) {
                                c209519xhAW42.A08++;
                            }
                        }
                        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                        timeUnit2.toMillis(j2);
                        timeUnit2.toMillis(audioTimestamp.nanoTime);
                        if (j2 <= 0) {
                            j2 = -1;
                        }
                        if (j2 <= 0) {
                            TimeUnit timeUnit3 = TimeUnit.NANOSECONDS;
                            long millis = timeUnit3.toMillis(j - j2);
                            C209519xh c209519xhAW43 = a5g.A09.AW4();
                            if (c209519xhAW43 != null) {
                                c209519xhAW43.A01 = millis;
                                c209519xhAW43.A04 = Math.max(c209519xhAW43.A04, Math.abs(millis));
                            }
                            timeUnit3.toMillis(j2);
                            timeUnit3.toMillis(j);
                            if (Math.abs(millis) > a5g.A0A.A00) {
                                long j7 = a5g.A01 + 1;
                                a5g.A01 = j7;
                                boolean z = false;
                                if (j7 == a5g.A03) {
                                    A54 a54 = a5g.A0A;
                                    boolean z2 = a54.A07;
                                    int i2 = a54.A03;
                                    if (z2 && j7 <= i2) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    long nanos2 = TimeUnit.SECONDS.toNanos(1L);
                                    if (nanos2 <= 0 || !a5g.A0A.A08 || Math.abs(j - j2) <= nanos2 || a5g.A03 > 5) {
                                        a5g.A06 = true;
                                        C209519xh c209519xhAW44 = a5g.A09.AW4();
                                        if (c209519xhAW44 != null) {
                                            c209519xhAW44.A0J = a5g.A06;
                                        }
                                    }
                                }
                                return new Pair(Long.valueOf(j2), true);
                            }
                        }
                    } else {
                        c209519xhAW4.A03 = timestamp - 10;
                        j2 = -1;
                        if (j2 <= 0) {
                        }
                    }
                } else if (timestamp == 0) {
                    i = a5g.A0A.A05;
                    long j62 = a5g.A02;
                    if (i >= 0) {
                    }
                }
            }
        }
        return new Pair(Long.valueOf(j2), false);
    }

    private final void A01(Handler handler) {
        if (C24750yX.areEqual(this.A08.getLooper(), handler.getLooper())) {
            throw AnonymousClass001.A0P("The handler must be on a separate thread then the recording one");
        }
    }

    public static final void A02(C51782P2n c51782P2n, A5g a5g) {
        String str;
        switch (a5g.A0F.intValue()) {
            case 1:
                str = "PREPARED";
                break;
            case 2:
                str = "STARTED";
                break;
            default:
                str = "STOPPED";
                break;
        }
        c51782P2n.A04("mState", str);
        c51782P2n.A04("mSystemAudioBufferSizeB", String.valueOf(a5g.A00));
        c51782P2n.A04("mAudioBufferSizeB", String.valueOf(a5g.A07));
        c51782P2n.A05(a5g.A0A.A01());
    }

    public final int A03(RJS rjs) {
        int i;
        ByteBuffer byteBuffer = rjs.A02;
        Integer num = this.A0F;
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            AudioRecord audioRecord = this.A04;
            if (audioRecord == null) {
                throw AnonymousClass001.A0O();
            }
            i = audioRecord.read(byteBuffer, byteBuffer.capacity());
        } else {
            i = 0;
        }
        long jNanoTime = System.nanoTime();
        if (this.A0F == num2) {
            if (i > 0) {
                this.A03++;
                C209519xh c209519xhAW4 = this.A09.AW4();
                if (c209519xhAW4 != null) {
                    c209519xhAW4.A0D += i;
                    c209519xhAW4.A09++;
                }
                if (!this.A05) {
                    this.A05 = true;
                    this.A0C.C66();
                }
                Pair pairA00 = A00(this, jNanoTime);
                A54 a54 = this.A0A;
                if (A5R.A00(a54.A02) * Integer.bitCount(a54.A01) > 0) {
                    this.A02 += i / r0;
                }
                Number numberValueOf = (Number) pairA00.first;
                if (!AnonymousClass001.A1U(pairA00.second)) {
                    if (this.A06 || numberValueOf.longValue() < 0) {
                        numberValueOf = Long.valueOf(jNanoTime);
                    }
                    InterfaceC22194AhS interfaceC22194AhS = this.A0C;
                    C24750yX.A0F(numberValueOf);
                    interfaceC22194AhS.BzB(rjs, i, numberValueOf.longValue());
                    return 0;
                }
            } else {
                C8EJ c8ej = this.A0B;
                if (i == 0) {
                    c8ej.A01("oerAR");
                    C209519xh c209519xhAW42 = this.A09.AW4();
                    if (c209519xhAW42 != null) {
                        c209519xhAW42.A07++;
                        return 1;
                    }
                } else {
                    c8ej.A01("oreAR");
                    C209519xh c209519xhAW43 = this.A09.AW4();
                    if (c209519xhAW43 != null) {
                        c209519xhAW43.A0A++;
                    }
                    C51782P2n c51782P2n = new C51782P2n(i == -3 ? 22004 : 22003, C18N.A0x(null, "Failure to read input data, bytesRead=%d", Arrays.copyOf(AnonymousClass001.A1Z(i), 1)));
                    A02(c51782P2n, this);
                    this.A0C.C3F(c51782P2n);
                }
            }
        }
        return 1;
    }

    public final void A04(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        C24750yX.A0G(handler, 1);
        this.A0B.A01("pARc");
        A01(handler);
        this.A08.post(new ATM(handler, this, interfaceC55800Rpu));
    }

    public final void A05(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        C24750yX.A0G(handler, 1);
        this.A0B.A01("stARc");
        A01(handler);
        this.A08.post(new ATN(handler, this, interfaceC55800Rpu));
    }

    public final void A06(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        C24750yX.A0G(handler, 1);
        synchronized (this) {
            this.A0B.A01("sARc");
            A01(handler);
            this.A0F = C0RG.A00;
            this.A08.post(new ATO(handler, this, interfaceC55800Rpu));
        }
    }
}
