package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.RBz */
/* loaded from: classes10.dex */
public final class C54590RBz implements InterfaceC56028RuZ {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public Context A06;
    public C53733QZw A07;
    public InterfaceC56077RvR A08;
    public C53926Qj3 A09;
    public InterfaceC55726RnR A0A;
    public InterfaceC55877RrW A0B;
    public QZ6 A0C;
    public C52651Pqz A0D;
    public InterfaceC55826RqM A0E;
    public C55245RdH A0F;
    public ExecutorService A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public P1I A0M;
    public C52787PtN A0N;
    public volatile long A0O;
    public volatile long A0P;
    public volatile InterfaceC56022RuS A0Q;
    public volatile InterfaceC56003Ru7 A0R;
    public volatile boolean A0S;
    public volatile boolean A0T;
    public volatile boolean A0U;
    public volatile boolean A0V;
    public volatile boolean A0W;
    public volatile Future A0X;
    public volatile boolean A0Y;
    public volatile boolean A0Z;
    public volatile boolean A0a;

    private final long A00(long j) {
        C52651Pqz c52651Pqz = this.A0D;
        if (c52651Pqz == null || j < 0) {
            return j;
        }
        if (c52651Pqz.A04) {
            c52651Pqz.A01 = (long) (c52651Pqz.A01 + ((j - c52651Pqz.A02) / c52651Pqz.A00));
            c52651Pqz.A00 = c52651Pqz.A03.A00(TimeUnit.MICROSECONDS, j);
        } else {
            QR5 qr5 = c52651Pqz.A03;
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            c52651Pqz.A00 = qr5.A00(timeUnit, j);
            c52651Pqz.A04 = true;
            C53778Qax c53778Qax = qr5.A01;
            if (c53778Qax == null) {
                throw AnonymousClass001.A0O();
            }
            Iterator itA1E = AbstractC50864Ofz.A1E(c53778Qax.A06);
            long j2 = 0;
            while (true) {
                if (!itA1E.hasNext()) {
                    break;
                }
                C52850PuV c52850PuV = (C52850PuV) itA1E.next();
                C51764P1g c51764P1g = c52850PuV.A01;
                long jMax = Math.max(0L, c51764P1g.A02(timeUnit));
                long jA01 = c51764P1g.A01(timeUnit);
                if (c51764P1g.A05(timeUnit, j, true)) {
                    long j3 = j - jMax;
                    j2 += ((long) (j3 / c52850PuV.A00)) - j3;
                    break;
                }
                if (jA01 > 0 && j >= jA01) {
                    long jA00 = c51764P1g.A00(timeUnit);
                    j2 += ((long) (jA00 / c52850PuV.A00)) - jA00;
                }
            }
            c52651Pqz.A01 = j + j2;
        }
        c52651Pqz.A02 = j;
        return c52651Pqz.A01;
    }

    private final long A01(long j) {
        C53778Qax c53778Qax;
        C52787PtN c52787PtN;
        C52787PtN c52787PtN2 = this.A0N;
        if (c52787PtN2 == null || (c53778Qax = c52787PtN2.A02) == null || !(!AnonymousClass001.A0v(c53778Qax.A05).isEmpty())) {
            C54044Qmv c54044Qmv = this.A0C.A0C;
            if (c54044Qmv == null) {
                return j;
            }
            QR5 qr5 = new QR5(c54044Qmv, !this.A0L);
            qr5.A01(PfR.A05, this.A02);
            C53778Qax c53778Qax2 = qr5.A01;
            if (c53778Qax2 == null) {
                throw AnonymousClass001.A0O();
            }
            Iterator itA1E = AbstractC50864Ofz.A1E(c53778Qax2.A06);
            long j2 = 0;
            long j3 = 0;
            while (true) {
                if (!itA1E.hasNext()) {
                    break;
                }
                C52850PuV c52850PuV = (C52850PuV) itA1E.next();
                C51764P1g c51764P1g = c52850PuV.A01;
                TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                long jMax = Math.max(0L, c51764P1g.A02(timeUnit));
                long jA01 = c51764P1g.A01(timeUnit);
                long j4 = jMax + j2;
                if (jA01 > 0) {
                    jA01 += j2;
                }
                long j5 = jA01 - j4;
                float f = c52850PuV.A00;
                long j6 = ((long) (j5 / f)) - j5;
                j2 += j6;
                if (jA01 > 0) {
                    jA01 += j6;
                }
                C51764P1g c51764P1g2 = new C51764P1g(timeUnit, j4, jA01);
                if (c51764P1g2.A05(timeUnit, j, true)) {
                    long j7 = j - j4;
                    j3 += ((long) (j7 * f)) - j7;
                    break;
                }
                if (jA01 > 0 && j >= jA01) {
                    long jA00 = c51764P1g2.A00(timeUnit);
                    j3 += ((long) (jA00 * f)) - jA00;
                }
            }
            return j + j3;
        }
        C54044Qmv c54044Qmv2 = this.A0C.A0C;
        if (c54044Qmv2 != null) {
            boolean z = !this.A0L;
            c52787PtN = new C52787PtN();
            c52787PtN.A01 = c54044Qmv2;
            c52787PtN.A05 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52787PtN.A00(PfR.A05, this.A02);
        } else {
            c52787PtN = null;
        }
        this.A0N = c52787PtN;
        if (c52787PtN == null) {
            throw AnonymousClass001.A0O();
        }
        TimeUnit timeUnit2 = TimeUnit.MICROSECONDS;
        AbstractC54086QoK.A09(AnonymousClass001.A1S(c52787PtN.A00), "No track is selected");
        long micros = timeUnit2.toMicros(j);
        C53778Qax c53778Qax3 = c52787PtN.A02;
        long j8 = 0;
        if (c53778Qax3 != null) {
            Iterator itA1E2 = AbstractC50864Ofz.A1E(c53778Qax3.A05);
            long jA9C = 0;
            long jCpS = 0;
            while (true) {
                if (!itA1E2.hasNext()) {
                    break;
                }
                InterfaceC55941Rss interfaceC55941Rss = (InterfaceC55941Rss) itA1E2.next();
                C51764P1g c51764P1gBEy = interfaceC55941Rss.BEy();
                long jMax2 = Math.max(0L, c51764P1gBEy.A02(timeUnit2));
                long jA012 = c51764P1gBEy.A01(timeUnit2);
                long j9 = jMax2 + jA9C;
                long j10 = jA012 > 0 ? jA012 + jA9C : jA012;
                jA9C += (interfaceC55941Rss.A9C(jA012, timeUnit2) - interfaceC55941Rss.A9C(jMax2, timeUnit2)) - (j10 - j9);
                if (jA012 > 0) {
                    j10 = jA012 + jA9C;
                }
                C51764P1g c51764P1g3 = new C51764P1g(timeUnit2, j9, j10);
                if (c51764P1g3.A05(timeUnit2, micros, c52787PtN.A05)) {
                    jCpS += (interfaceC55941Rss.CpS(micros, timeUnit2) - interfaceC55941Rss.CpS(j9, timeUnit2)) - (micros - j9);
                    break;
                }
                if (j10 > 0 && micros >= j10) {
                    jCpS += (interfaceC55941Rss.CpS(j10, timeUnit2) - interfaceC55941Rss.CpS(j9, timeUnit2)) - c51764P1g3.A00(timeUnit2);
                }
            }
            j8 = jCpS;
        }
        return micros + j8;
    }

    private final C52651Pqz A02() {
        C54044Qmv c54044Qmv = this.A0C.A0C;
        if (c54044Qmv == null) {
            return null;
        }
        QR5 qr5 = new QR5(c54044Qmv, !this.A0L);
        qr5.A01(PfR.A05, this.A02);
        C52651Pqz c52651Pqz = new C52651Pqz();
        c52651Pqz.A03 = qr5;
        c52651Pqz.A00 = 1.0f;
        return c52651Pqz;
    }

    public static final String A03() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA10 = AnonymousClass001.A10(AbstractC17580ke.A00);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(C0CQ.A02(AnonymousClass001.A0j(entryA13), 15));
            sbA0k2.append('=');
            sbA0k2.append(AbstractC50864Ofz.A0F(entryA13));
            sbA0k2.append('|');
            AnonymousClass001.A1H(sbA0k, sbA0k2);
        }
        return C24750yX.A03(sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0042 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A04() {
        A09("cancelExtractionFuture", new Object[0]);
        Future future = this.A0X;
        if (future == null || future.isDone()) {
            return;
        }
        C55245RdH c55245RdH = this.A0F;
        if (!c55245RdH.isEnabled) {
            A09("cancelExtractionFuture: mExtractFuture.cancel", new Object[0]);
            future.cancel(true);
            try {
                future.get();
                return;
            } catch (Throwable th) {
                A09("cancelExtractionFuture Throwable=%s", th);
                return;
            }
        }
        A09("cancelExtractionFuture mExtractFuturelock.isEnabled", new Object[0]);
        this.A0T = true;
        try {
            long j = this.A03;
            if (j >= 0) {
                future.get(j, TimeUnit.MILLISECONDS);
            } else {
                future.get();
            }
        } finally {
            try {
                if (c55245RdH.isEnabled) {
                }
                A09("cancelExtractionFuture mExtractFuturelock.open", new Object[0]);
                c55245RdH.close();
                A09("cancelExtractionFuture mExtractFuturelock done", new Object[0]);
            } finally {
            }
        }
        if (c55245RdH.isEnabled) {
            c55245RdH.lock();
        }
        try {
            A09("cancelExtractionFuture mExtractFuturelock.open", new Object[0]);
            c55245RdH.close();
            A09("cancelExtractionFuture mExtractFuturelock done", new Object[0]);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15W.A00(c55245RdH, th2);
                throw th3;
            }
        }
    }

    private final void A05() throws C52313PkT {
        if (this.A0Z) {
            return;
        }
        A09("throwIfNotStartedNonRealtime: VideoDemuxDecodeWrapper not configured", C18N.A1Z());
        throw new C52313PkT(AbstractC10760Rg.A0V("VideoDemuxDecodeWrapper not configured for trackIndex: ", this.A02));
    }

    private final void A06() throws C52313PkT {
        if (this.A0K || this.A0W) {
            return;
        }
        A09("throwIfNotStartedNonRealtime: VideoDemuxDecodeWrapper not started", C18N.A1Z());
        throw new C52313PkT("VideoDemuxDecodeWrapper not started");
    }

    private final void A07(int i, boolean z) throws C52307PkM {
        InterfaceC56022RuS interfaceC56022RuS = this.A0Q;
        Exception e = null;
        if (interfaceC56022RuS != null) {
            MediaFormat mediaFormatBBa = interfaceC56022RuS.BBa();
            if (mediaFormatBBa == null) {
                throw AnonymousClass001.A0R("videoDecoder or mediaFormat is null");
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i2 = 0;
            while (i2 < 4) {
                C53849QhG.A00 = i2;
                try {
                    InterfaceC56003Ru7 interfaceC56003Ru7 = this.A0R;
                    if (interfaceC56003Ru7 == null) {
                        C24750yX.A0O("videoDecoder");
                        throw C0RU.createAndThrow();
                    }
                    interfaceC56003Ru7.Cik(mediaFormatBBa, this.A0C.A0E, arrayListA0t, i, z);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    if (C53849QhG.A00(e)) {
                        C53849QhG.A04.add(e);
                    }
                    if (!(e instanceof IllegalStateException)) {
                        break;
                    }
                    String message = e.getMessage();
                    if (message != null && C24750yX.A0W("codec name:", 1, message)) {
                        String message2 = e.getMessage();
                        if (message2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        arrayListA0t.add(AbstractC93734aB.A18(message2, 11));
                        i2++;
                        InterfaceC56022RuS interfaceC56022RuS2 = this.A0Q;
                        if (interfaceC56022RuS2 != null) {
                            mediaFormatBBa = interfaceC56022RuS2.BBa();
                            if (mediaFormatBBa == null) {
                                throw AnonymousClass001.A0R("videoDecoder or mediaFormat is null");
                            }
                        }
                    } else {
                        if (!this.A0C.A0E.A1z()) {
                            break;
                        }
                        i2++;
                        InterfaceC56022RuS interfaceC56022RuS3 = this.A0Q;
                        if (interfaceC56022RuS3 != null) {
                            mediaFormatBBa = interfaceC56022RuS3.BBa();
                            if (mediaFormatBBa == null) {
                                throw AnonymousClass001.A0R("videoDecoder or mediaFormat is null");
                            }
                        }
                    }
                }
            }
            String strA0s = AbstractC50865Og0.A0s(e);
            ActivityManager activityManagerA0C = AbstractC165637oT.A0C(this.A06);
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManagerA0C.getMemoryInfo(memoryInfo);
            long j = memoryInfo.availMem;
            long j2 = AbstractC17580ke.A04.get();
            long j3 = AbstractC17580ke.A03.get();
            long j4 = AbstractC17580ke.A05.get();
            long j5 = AbstractC17580ke.A01.get();
            long j6 = AbstractC17580ke.A02.get();
            Integer numValueOf = Integer.valueOf(i2);
            String string = Arrays.toString(arrayListA0t.toArray(new String[0]));
            C24750yX.A0C(string);
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(j2);
            Long lValueOf3 = Long.valueOf(j3);
            Long lValueOf4 = Long.valueOf(j4);
            Long lValueOf5 = Long.valueOf(j5);
            Long lValueOf6 = Long.valueOf(j6);
            String strA03 = A03();
            if (e == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A09("prepareDecoderWithRetry: media format=%s, number of retries=%s, blacklisted decoders=%s, availMem=%s, successCreateCodecs=%d, requestReleaseCodecs=%d, successReleaseCodecs=%d, failedReleaseCodecs=%d, inprogressReleaseCodecs=%d, badThreads=%s, mediaCodecException=%s, Exception=%s", mediaFormatBBa, numValueOf, string, lValueOf, lValueOf2, lValueOf3, lValueOf4, lValueOf5, lValueOf6, strA03, strA0s, e);
            List listA00 = AbstractC17540ka.A00();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("media format:");
            sbA0k.append(mediaFormatBBa);
            sbA0k.append(", number of retries:");
            sbA0k.append(i2);
            sbA0k.append(", avail mem:");
            sbA0k.append(j);
            sbA0k.append(", successCreateCodecs:");
            sbA0k.append(j2);
            sbA0k.append(", requestReleaseCodecs:");
            sbA0k.append(j3);
            sbA0k.append(", successReleaseCodecs:");
            sbA0k.append(j4);
            sbA0k.append(", failedReleaseCodecs:");
            sbA0k.append(j5);
            sbA0k.append(", inprogressReleaseCodecs:");
            sbA0k.append(j6);
            sbA0k.append(", badThreads:");
            sbA0k.append(A03());
            sbA0k.append(", blacklisted decoders:");
            String string2 = Arrays.toString(arrayListA0t.toArray(new String[0]));
            C24750yX.A0C(string2);
            sbA0k.append(string2);
            sbA0k.append(" mediaCodecException: ");
            sbA0k.append(strA0s);
            AbstractC36438HSt.A1X(", unreleasedSize: ", sbA0k, listA00);
            throw new C52307PkM(EnumC52176Peg.A03, AnonymousClass001.A0Z(listA00, ", unreleasedList: ", sbA0k), e);
        }
        C24750yX.A0O("videoDemuxer");
        throw C0RU.createAndThrow();
    }

    private final void A08(long j) {
        long jMax = Math.max(this.A0P, 0L);
        if (j <= -1 || BWP() || this.A0S) {
            return;
        }
        if (this.A0C.A0E.A0U()) {
            j += jMax;
        }
        this.A0O = A00(j);
    }

    public static final void A09(String str, Object... objArr) {
        AbstractC53801QbX.A02("VideoDemuxDecodeWrapperTag", str, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0A(long j, long j2) {
        boolean z;
        boolean z2;
        P1I p1i;
        if ((j <= j2 || (j < (this.A04 / 2) + j2 && Math.abs(j - j2) < Math.abs(this.A0O - j2))) && !BWP()) {
            z = this.A0S ? false : true;
        }
        if (j > j2 || BWP()) {
            z2 = false;
        } else {
            z2 = true;
            if (this.A0S) {
            }
        }
        if (z != z2 && (p1i = this.A0M) != null) {
            p1i.A00++;
        }
        return z2;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AFa() {
        A09("clearInterruptSeek", new Object[0]);
        this.A0U = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC56028RuZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHT(int i) throws C52307PkM, P6G {
        float f;
        C54044Qmv c54044Qmv;
        C52787PtN c52787PtN;
        InterfaceC56003Ru7 interfaceC56003Ru7;
        int i2;
        A09("configure", new Object[0]);
        this.A02 = i;
        InterfaceC55726RnR interfaceC55726RnR = this.A0A;
        InterfaceC56077RvR interfaceC56077RvR = this.A08;
        InterfaceC55877RrW interfaceC55877RrW = this.A0B;
        QZ6 qz6 = this.A0C;
        QSX qsx = qz6.A0E;
        this.A0Q = interfaceC55726RnR.AJM(interfaceC56077RvR, interfaceC55877RrW, qsx, i, this.A0L);
        this.A0R = this.A0E.AK3();
        InterfaceC56022RuS interfaceC56022RuS = this.A0Q;
        String str = "videoDemuxer";
        if (interfaceC56022RuS != null) {
            QTB.A01(interfaceC56022RuS, qz6);
            InterfaceC56022RuS interfaceC56022RuS2 = this.A0Q;
            if (interfaceC56022RuS2 != null) {
                PfR pfR = PfR.A05;
                interfaceC56022RuS2.Cuk(pfR, i);
                C53926Qj3 c53926Qj3 = this.A09;
                HashMap map = c53926Qj3.A0R;
                Object objA0w = map.get(pfR);
                if (objA0w == null) {
                    objA0w = AnonymousClass001.A0w();
                    map.put(pfR, objA0w);
                }
                Map map2 = (Map) objA0w;
                Integer numValueOf = Integer.valueOf(i);
                Object p1i = map2.get(numValueOf);
                if (p1i == null) {
                    p1i = new P1I();
                    map2.put(numValueOf, p1i);
                }
                P1I p1i2 = (P1I) p1i;
                this.A0M = p1i2;
                if (p1i2 != null) {
                    InterfaceC56022RuS interfaceC56022RuS3 = this.A0Q;
                    if (interfaceC56022RuS3 != null) {
                        p1i2.A01 = interfaceC56022RuS3.Aov();
                        if (AbstractC54083QoE.A0C(qz6)) {
                        }
                    }
                } else if (AbstractC54083QoE.A0C(qz6)) {
                    if (qsx.A0g()) {
                        InterfaceC56022RuS interfaceC56022RuS4 = this.A0Q;
                        if (interfaceC56022RuS4 != null) {
                            MediaFormat mediaFormatBBa = interfaceC56022RuS4.BBa();
                            if (mediaFormatBBa != null) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                int i3 = 0;
                                while (true) {
                                    i2 = i3 + 1;
                                    if (i3 >= 4) {
                                        break;
                                    }
                                    C53849QhG.A00 = i2 - 1;
                                    try {
                                        InterfaceC56003Ru7 interfaceC56003Ru72 = this.A0R;
                                        if (interfaceC56003Ru72 == null) {
                                            C24750yX.A0O("videoDecoder");
                                            throw C0RU.createAndThrow();
                                        }
                                        interfaceC56003Ru72.Cik(mediaFormatBBa, this.A0C.A0E, arrayListA0t, i, false);
                                    } catch (Throwable th) {
                                        if (C53849QhG.A00(th)) {
                                            C53849QhG.A04.add(th);
                                        }
                                        if ((th instanceof IllegalStateException) && i2 <= 4) {
                                            String message = th.getMessage();
                                            if (message != null && C24750yX.A0W("codec name:", 1, message)) {
                                                String message2 = th.getMessage();
                                                if (message2 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                arrayListA0t.add(AbstractC93734aB.A18(message2, 11));
                                            } else if (!this.A0C.A0E.A1z()) {
                                                break;
                                            }
                                            InterfaceC56022RuS interfaceC56022RuS5 = this.A0Q;
                                            if (interfaceC56022RuS5 != null) {
                                                mediaFormatBBa = interfaceC56022RuS5.BBa();
                                                if (mediaFormatBBa == null) {
                                                    break;
                                                } else {
                                                    i3 = i2;
                                                }
                                            } else {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                        String strA0s = AbstractC50865Og0.A0s(th);
                                        Integer numValueOf2 = Integer.valueOf(i2);
                                        String string = Arrays.toString(arrayListA0t.toArray(new String[0]));
                                        C24750yX.A0C(string);
                                        A09("prepareDecoderWithRetry: media format=%s, number of retries=%s, blacklisted decoders=%s, mediaCodecException=%s, Exception=%s", mediaFormatBBa, numValueOf2, string, strA0s, th);
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("media format:");
                                        sbA0k.append(mediaFormatBBa);
                                        sbA0k.append(", number of retries:");
                                        sbA0k.append(i2);
                                        sbA0k.append(", blacklisted decoders:");
                                        String string2 = Arrays.toString(arrayListA0t.toArray(new String[0]));
                                        C24750yX.A0C(string2);
                                        sbA0k.append(string2);
                                        throw AbstractC50863Ofy.A0h(C18P.A0n(" mediaCodecException: ", strA0s, sbA0k), th);
                                    }
                                }
                                String strA0s2 = AbstractC50865Og0.A0s(th);
                                Integer numValueOf22 = Integer.valueOf(i2);
                                String string3 = Arrays.toString(arrayListA0t.toArray(new String[0]));
                                C24750yX.A0C(string3);
                                A09("prepareDecoderWithRetry: media format=%s, number of retries=%s, blacklisted decoders=%s, mediaCodecException=%s, Exception=%s", mediaFormatBBa, numValueOf22, string3, strA0s2, th);
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append("media format:");
                                sbA0k2.append(mediaFormatBBa);
                                sbA0k2.append(", number of retries:");
                                sbA0k2.append(i2);
                                sbA0k2.append(", blacklisted decoders:");
                                String string22 = Arrays.toString(arrayListA0t.toArray(new String[0]));
                                C24750yX.A0C(string22);
                                sbA0k2.append(string22);
                                throw AbstractC50863Ofy.A0h(C18P.A0n(" mediaCodecException: ", strA0s2, sbA0k2), th);
                            }
                        }
                    } else {
                        try {
                            A07(i, false);
                        } catch (Throwable th2) {
                            if (qsx.A0O()) {
                                QSX qsx2 = this.A0C.A0E;
                                if (!qsx2.A0v()) {
                                    C53733QZw c53733QZw = this.A07;
                                    if (c53733QZw != null) {
                                        boolean zA1N = AnonymousClass001.A1N(c53733QZw.A04 % 180);
                                        int i4 = c53733QZw.A05;
                                        int i5 = c53733QZw.A03;
                                        try {
                                            int i6 = c53733QZw.A02;
                                            if (i6 != 6 && i6 != 7) {
                                                int integer = 0;
                                                try {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        InterfaceC56022RuS interfaceC56022RuS6 = this.A0Q;
                                                        if (interfaceC56022RuS6 == null) {
                                                            C24750yX.A0O("videoDemuxer");
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        MediaFormat mediaFormatBBa2 = interfaceC56022RuS6.BBa();
                                                        if (mediaFormatBBa2 == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        if (this.A0C.A0E.A0X()) {
                                                            int valueTypeForKey = mediaFormatBBa2.getValueTypeForKey("frame-rate");
                                                            if (valueTypeForKey == 1) {
                                                                integer = mediaFormatBBa2.getInteger("frame-rate", 0);
                                                            } else if (valueTypeForKey == 3) {
                                                                f = mediaFormatBBa2.getFloat("frame-rate", 0.0f);
                                                            }
                                                        } else {
                                                            f = mediaFormatBBa2.getFloat("frame-rate", 0.0f);
                                                        }
                                                        integer = (int) f;
                                                    }
                                                } catch (Exception unused) {
                                                }
                                                if (i5 > -1 && i4 > -1 && integer > 0) {
                                                    if (zA1N) {
                                                        i4 = i5;
                                                    }
                                                    if (i4 <= qsx2.A0B() && integer <= qsx2.A0A()) {
                                                    }
                                                }
                                            }
                                        } catch (Exception unused2) {
                                        }
                                    }
                                } else if (qsx.A0u()) {
                                    A07(i, true);
                                }
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            throw th2;
                        }
                    }
                    this.A0D = A02();
                    c54044Qmv = this.A0C.A0C;
                    if (c54044Qmv == null) {
                        boolean z = !this.A0L;
                        c52787PtN = new C52787PtN();
                        c52787PtN.A01 = c54044Qmv;
                        c52787PtN.A05 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c52787PtN.A00(pfR, this.A02);
                    } else {
                        c52787PtN = null;
                    }
                    this.A0N = c52787PtN;
                    interfaceC56003Ru7 = this.A0R;
                    str = "videoDecoder";
                    if (interfaceC56003Ru7 != null) {
                        c53926Qj3.A0K = interfaceC56003Ru7.Ait();
                        InterfaceC56003Ru7 interfaceC56003Ru73 = this.A0R;
                        if (interfaceC56003Ru73 != null) {
                            c53926Qj3.A0J = interfaceC56003Ru73.Air();
                            this.A0Z = true;
                            A09("configure: mIsConfigured done", new Object[0]);
                            return;
                        }
                    }
                } else {
                    InterfaceC56022RuS interfaceC56022RuS7 = this.A0Q;
                    if (interfaceC56022RuS7 != null) {
                        C53733QZw c53733QZwAya = interfaceC56022RuS7.Aya();
                        this.A07 = c53733QZwAya;
                        if (c53733QZwAya == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C53734QZx c53734QZx = this.A0C.A0A;
                        if (c53734QZx == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c53734QZx.A08 = c53733QZwAya.A05;
                        c53734QZx.A06 = c53733QZwAya.A03;
                        c53734QZx.A07 = c53733QZwAya.A04;
                        if (qsx.A0g()) {
                        }
                        this.A0D = A02();
                        c54044Qmv = this.A0C.A0C;
                        if (c54044Qmv == null) {
                        }
                        this.A0N = c52787PtN;
                        interfaceC56003Ru7 = this.A0R;
                        str = "videoDecoder";
                        if (interfaceC56003Ru7 != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x007d, code lost:
    
        if (r3.isDone() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0081, code lost:
    
        if (r14.A0Y != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0083, code lost:
    
        r3.get();
        r14.A0Y = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0089, code lost:
    
        r0 = r14.A0R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x008b, code lost:
    
        if (r0 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0091, code lost:
    
        if (r0.Bc7() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0095, code lost:
    
        if (r14.A0Y != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0099, code lost:
    
        if (r14.A0I == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x009b, code lost:
    
        A09("decodeFrameAndAdvance mEnableCancelDecoderExtractFuture", new java.lang.Object[0]);
        A04();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00a5, code lost:
    
        p000X.AbstractC53794QbQ.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x00b0, code lost:
    
        if (r14.A0C.A0E.A2A() == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00b4, code lost:
    
        return r14.A0O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x00b5, code lost:
    
        r3.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00bd, code lost:
    
        return A00(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x00ca, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0075, code lost:
    
        r3 = r14.A0X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0077, code lost:
    
        if (r3 == null) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0075 A[EDGE_INSN: B:128:0x0075->B:97:0x0075 BREAK  A[LOOP:0: B:80:0x003b->B:96:0x006e], SYNTHETIC] */
    @Override // p000X.InterfaceC56028RuZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long AMt() throws ExecutionException, InterruptedException, C52313PkT {
        AbstractC53794QbQ.A01("VideoDemuxDecodeWrapper.decodeFrameAndAdvance");
        A06();
        this.A0a = false;
        long jMax = Math.max(this.A0P, 0L);
        try {
            InterfaceC56003Ru7 interfaceC56003Ru7 = this.A0R;
            if (interfaceC56003Ru7 == null) {
                C24750yX.A0O("videoDecoder");
                throw C0RU.createAndThrow();
            }
            long j = this.A00;
            long jAMv = interfaceC56003Ru7.AMv(j);
            boolean zA1X = AbstractC50864Ofz.A1X(this.A0C.A0E.A0U() ? 1 : 0);
            if (!zA1X) {
                jAMv += jMax;
            }
            A08(jAMv);
            while (true) {
                long j2 = jAMv;
                if (!this.A0C.A0E.A2A()) {
                    if (j2 >= 0) {
                        break;
                    }
                    if (!BWP() && !this.A0S) {
                        AbstractC53794QbQ.A01("VideoDemuxDecodeWrapper.decodeFrameAndAdvanceLoop");
                        InterfaceC56003Ru7 interfaceC56003Ru72 = this.A0R;
                        if (interfaceC56003Ru72 == null) {
                            break;
                        }
                        jAMv = interfaceC56003Ru72.AMv(j);
                        if (!zA1X) {
                            jAMv += jMax;
                        }
                        A08(jAMv);
                        AbstractC53794QbQ.A00();
                    } else {
                        break;
                    }
                } else {
                    if (B1w() >= 0) {
                        j2 = this.A0O;
                        if (j2 >= 0) {
                            break;
                            break;
                        }
                    }
                    if (!BWP()) {
                        break;
                    }
                    break;
                    break;
                }
            }
            C24750yX.A0O("videoDecoder");
            throw C0RU.createAndThrow();
        } catch (IllegalStateException e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Previous Enqueue Buffer: ");
            sbA0k.append(this);
            throw AbstractC50863Ofy.A0h(AnonymousClass001.A0e(".decoderTimeCorrectionUs", sbA0k), e);
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AMu(long j) throws ExecutionException, InterruptedException, IllegalArgumentException, C52313PkT {
        QR5 qr5;
        A06();
        long jB1w = B1w();
        A09(AbstractC10760Rg.A0j("decodeFrameAndAdvance: decoderPtsUs=", " targetPtsUs=", jB1w, j), new Object[0]);
        if (A0A(jB1w, j)) {
            QSX qsx = this.A0C.A0E;
            if (qsx.A0e()) {
                C52651Pqz c52651Pqz = this.A0D;
                Float fValueOf = (c52651Pqz == null || (qr5 = c52651Pqz.A03) == null) ? null : Float.valueOf(qr5.A00(TimeUnit.MICROSECONDS, j));
                if (this.A0K && fValueOf != null && fValueOf.floatValue() >= qsx.A01() && BRQ(j)) {
                    CuX(j);
                    AMt();
                    jB1w = B1w();
                }
            }
        }
        while (A0A(jB1w, j)) {
            AMt();
            jB1w = B1w();
            if (this.A0U && this.A0V) {
                A09("decodeFrameAndAdvance interruptSeek", new Object[0]);
                return;
            }
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AOP() {
        A09("disableInterruptions", new Object[0]);
        this.A0V = false;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AQX() {
        A09("enableInterruptions", C18N.A1Z());
        this.A0V = true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public long Ahd() {
        return this.A0O;
    }

    @Override // p000X.InterfaceC56028RuZ
    public Map AyQ() {
        InterfaceC56022RuS interfaceC56022RuS = this.A0Q;
        if (interfaceC56022RuS != null) {
            return interfaceC56022RuS.AyQ();
        }
        C24750yX.A0O("videoDemuxer");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long B1w() {
        C53778Qax c53778Qax;
        InterfaceC56003Ru7 interfaceC56003Ru7 = this.A0R;
        if (interfaceC56003Ru7 == null) {
            C24750yX.A0O("videoDecoder");
            throw C0RU.createAndThrow();
        }
        long jAiq = interfaceC56003Ru7.Aiq();
        if (jAiq < 0 && this.A0C.A0E.A2A()) {
            return jAiq;
        }
        long jMax = jAiq + Math.max(this.A0P, 0L);
        C52787PtN c52787PtN = this.A0N;
        if (c52787PtN == null || (c53778Qax = c52787PtN.A02) == null || !(!AnonymousClass001.A0v(c53778Qax.A05).isEmpty())) {
            return A00(jMax);
        }
        C52787PtN c52787PtN2 = this.A0N;
        if (c52787PtN2 == null) {
            throw AnonymousClass001.A0O();
        }
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        long micros = timeUnit.toMicros(jMax);
        C53778Qax c53778Qax2 = c52787PtN2.A02;
        long jA9C = 0;
        if (c53778Qax2 != null) {
            Iterator itA1E = AbstractC50864Ofz.A1E(c53778Qax2.A05);
            while (true) {
                if (!itA1E.hasNext()) {
                    break;
                }
                InterfaceC55941Rss interfaceC55941Rss = (InterfaceC55941Rss) itA1E.next();
                C51764P1g c51764P1gBEy = interfaceC55941Rss.BEy();
                long jMax2 = Math.max(0L, c51764P1gBEy.A02(timeUnit));
                long jA01 = c51764P1gBEy.A01(timeUnit);
                if (c51764P1gBEy.A05(timeUnit, micros, true)) {
                    jA9C += (interfaceC55941Rss.A9C(micros, timeUnit) - interfaceC55941Rss.A9C(jMax2, timeUnit)) - (micros - jMax2);
                    break;
                }
                if (jA01 > 0 && micros >= jA01) {
                    jA9C += (interfaceC55941Rss.A9C(jA01, timeUnit) - interfaceC55941Rss.A9C(jMax2, timeUnit)) - c51764P1gBEy.A00(timeUnit);
                }
            }
        }
        return micros + jA9C;
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BRA() {
        return false;
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BRQ(long j) throws C52313PkT {
        A09("hasKeyFrameChanged: start targetPtsUs=%s", C18N.A1a(j));
        A05();
        if (!this.A0K && this.A0W) {
            A09("throwIfNotStartedNonRealtime: VideoDemuxDecodeWrapper has already started", new Object[0]);
            throw new C52313PkT("VideoDemuxDecodeWrapper has already started");
        }
        long jB1w = this.A0C.A0E.A2A() ? this.A0O : B1w();
        InterfaceC56022RuS interfaceC56022RuS = this.A0Q;
        if (interfaceC56022RuS != null) {
            return interfaceC56022RuS.BRJ(A01(jB1w), A01(j));
        }
        C24750yX.A0O("videoDemuxer");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BS2() {
        return this.A0a;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void BUU() {
        A09("interruptSeek", C18N.A1Z());
        this.A0U = true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BWP() {
        InterfaceC56003Ru7 interfaceC56003Ru7 = this.A0R;
        if (interfaceC56003Ru7 != null) {
            return interfaceC56003Ru7.Bc7();
        }
        C24750yX.A0O("videoDecoder");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long CuX(long j) throws IllegalArgumentException, C52313PkT {
        long jBBb;
        A09("seekTo: ptsUs=%s", Long.valueOf(j));
        A05();
        if (!this.A0K && this.A0W) {
            A09("throwIfNotStartedNonRealtime: VideoDemuxDecodeWrapper has already started", new Object[0]);
            throw new C52313PkT("VideoDemuxDecodeWrapper has already started");
        }
        long jA01 = A01(j);
        String str = "videoDemuxer";
        if (!this.A0K) {
            if (jA01 >= 0) {
                InterfaceC56022RuS interfaceC56022RuS = this.A0Q;
                if (interfaceC56022RuS != null) {
                    interfaceC56022RuS.CuY(jA01);
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            InterfaceC56022RuS interfaceC56022RuS2 = this.A0Q;
            if (interfaceC56022RuS2 != null) {
                jBBb = interfaceC56022RuS2.BBb();
                return Math.max(A00(jBBb), 0L);
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (this.A0a && jA01 == 0) {
            return 0L;
        }
        this.A0a = false;
        A09("seekTo mIsRealtime", new Object[0]);
        A04();
        InterfaceC56003Ru7 interfaceC56003Ru7 = this.A0R;
        if (interfaceC56003Ru7 == null) {
            str = "videoDecoder";
        } else {
            interfaceC56003Ru7.flush();
            InterfaceC56022RuS interfaceC56022RuS3 = this.A0Q;
            if (interfaceC56022RuS3 != null) {
                interfaceC56022RuS3.CuY(jA01);
                InterfaceC56022RuS interfaceC56022RuS4 = this.A0Q;
                if (interfaceC56022RuS4 != null) {
                    jBBb = interfaceC56022RuS4.BBb();
                    this.A0P = jBBb;
                    this.A0D = A02();
                    this.A0O = -1L;
                    start();
                    return Math.max(A00(jBBb), 0L);
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DI7(long j) {
        this.A04 = j;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DJZ(C51764P1g c51764P1g) {
        C24750yX.A0G(c51764P1g, 0);
        A09("updateTrim", new Object[0]);
        A04();
        InterfaceC56022RuS interfaceC56022RuS = this.A0Q;
        if (interfaceC56022RuS == null) {
            C24750yX.A0O("videoDemuxer");
            throw C0RU.createAndThrow();
        }
        interfaceC56022RuS.DJc(c51764P1g);
        this.A0a = false;
    }

    @Override // p000X.InterfaceC56028RuZ
    public synchronized void DLR(long j) {
        if (!this.A0a) {
            AbstractC53794QbQ.A01("VideoDemuxDecodeWrapper.warmup");
            A06();
            if (j > -1) {
                CuX(j);
            }
            InterfaceC56003Ru7 interfaceC56003Ru7 = this.A0R;
            if (interfaceC56003Ru7 == null) {
                C24750yX.A0O("videoDecoder");
            } else {
                long jAiq = interfaceC56003Ru7.Aiq();
                long jMax = Math.max(this.A0P, 0L);
                boolean z = true;
                if (!this.A0C.A0E.A0U()) {
                    z = false;
                    jAiq += jMax;
                }
                while (jAiq < 0 && !BWP() && !this.A0S) {
                    InterfaceC56003Ru7 interfaceC56003Ru72 = this.A0R;
                    if (interfaceC56003Ru72 == null) {
                        C24750yX.A0O("videoDecoder");
                    } else {
                        interfaceC56003Ru72.AMv(this.A00);
                        InterfaceC56003Ru7 interfaceC56003Ru73 = this.A0R;
                        if (interfaceC56003Ru73 == null) {
                            C24750yX.A0O("videoDecoder");
                        } else {
                            jAiq = interfaceC56003Ru73.Aiq();
                            if (!z) {
                                jAiq += jMax;
                            }
                        }
                    }
                }
                A08(jAiq);
                this.A0a = true;
                AbstractC53794QbQ.A00();
            }
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void cancel() {
        A09("cancel", C18N.A1Z());
        this.A0S = true;
        A04();
    }

    @Override // p000X.InterfaceC56028RuZ
    public void release() throws Throwable {
        String str;
        A09("release", C18N.A1Z());
        int i = this.A02;
        Map map = QVZ.A09;
        Integer numValueOf = Integer.valueOf(i);
        map.remove(numValueOf);
        QVZ.A0B.remove(numValueOf);
        QVZ.A06.remove(numValueOf);
        QVZ.A00.remove(numValueOf);
        QVZ.A01.remove(numValueOf);
        QVZ.A02.remove(numValueOf);
        QVZ.A03.remove(numValueOf);
        if (this.A0H) {
            cancel();
        }
        QZR qzr = new QZR();
        InterfaceC56022RuS interfaceC56022RuS = this.A0Q;
        if (interfaceC56022RuS == null) {
            str = "videoDemuxer";
        } else {
            try {
                interfaceC56022RuS.release();
            } catch (Throwable th) {
                QZR.A00(qzr, th);
            }
            InterfaceC56003Ru7 interfaceC56003Ru7 = this.A0R;
            if (interfaceC56003Ru7 != null) {
                try {
                    interfaceC56003Ru7.AUb();
                } catch (Throwable th2) {
                    QZR.A00(qzr, th2);
                }
                qzr.A02();
                return;
            }
            str = "videoDecoder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56028RuZ
    public void start() throws IllegalArgumentException, C52313PkT {
        A05();
        int threadPriority = Process.getThreadPriority(Process.myTid());
        A09("start", new Object[0]);
        this.A0T = false;
        this.A0U = false;
        this.A0X = this.A0G.submit(new CallableC55027RXp(threadPriority, 11, this));
        this.A0W = true;
    }
}
