package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.stash.core.FileStash;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import redex.C$StoreFenceHelper;

/* renamed from: X.ROu */
/* loaded from: classes10.dex */
public abstract class AbstractRunnableC54828ROu implements Runnable {
    public static final String __redex_internal_original_name = "NamedRunnable";
    public final String A00;

    public AbstractRunnableC54828ROu(String str, Object... objArr) {
        this.A00 = AbstractC50865Og0.A0v(str, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:639:? A[LOOP:3: B:343:0x006d->B:639:?, LOOP_END, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        PfW pfW;
        PfW pfW2;
        PfW pfW3;
        Object[] objArr;
        String str;
        boolean z;
        RJO rjoA00;
        RJX rjx;
        QPO qpo;
        C53781Qb3[] c53781Qb3Arr;
        long j;
        int i;
        C53872Qhj c53872Qhj;
        int iMin;
        int i2;
        int i3;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(this.A00);
        try {
            C55472RiS c55472RiS = this;
            if (this instanceof C55472RiS) {
                try {
                    c55472RiS = c55472RiS;
                    pfW = PfW.INTERNAL_ERROR;
                    IOException e = null;
                    try {
                        RJW rjw = c55472RiS.A00;
                        if (rjw.A03) {
                            if (!rjw.A02(c55472RiS, true)) {
                                str = "Required SETTINGS preface not received";
                                objArr = new Object[0];
                                C53966Qk2.A01(str, objArr);
                                throw C0RU.createAndThrow();
                            }
                            while (rjw.A02(c55472RiS, false)) {
                            }
                            pfW2 = PfW.NO_ERROR;
                            pfW3 = PfW.CANCEL;
                        } else {
                            InterfaceC56221RyP interfaceC56221RyP = rjw.A02;
                            C111865Md c111865Md = C53966Qk2.A00;
                            C111865Md c111865MdCkq = interfaceC56221RyP.Ckq(c111865Md.A06());
                            Logger logger = RJW.A04;
                            if (logger.isLoggable(Level.FINE)) {
                                logger.fine(AbstractC50865Og0.A0v("<< CONNECTION %s", new Object[]{c111865MdCkq.A08()}));
                            }
                            if (!c111865Md.equals(c111865MdCkq)) {
                                objArr = new Object[]{c111865MdCkq.A09()};
                                str = "Expected a connection header but was %s";
                                C53966Qk2.A01(str, objArr);
                                throw C0RU.createAndThrow();
                            }
                            while (rjw.A02(c55472RiS, false)) {
                            }
                            pfW2 = PfW.NO_ERROR;
                            pfW3 = PfW.CANCEL;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        pfW2 = PfW.PROTOCOL_ERROR;
                        pfW3 = pfW2;
                    }
                    c55472RiS.A01.A05(e, pfW2, pfW3);
                    AbstractC54088QoN.A08(c55472RiS.A00);
                } catch (Throwable th) {
                    c55472RiS.A01.A05(null, pfW, pfW);
                    AbstractC54088QoN.A08(c55472RiS.A00);
                    throw th;
                }
            } else if (this instanceof C55468RiO) {
                RJX rjx2 = ((C55468RiO) c55472RiS).A00.A01;
                C55484Rie c55484Rie = (C55484Rie) rjx2.A0F;
                synchronized (c55484Rie.A0B) {
                    try {
                        synchronized (rjx2) {
                            QPO qpo2 = rjx2.A0K;
                            i3 = (qpo2.A00 & 16) != 0 ? qpo2.A01[4] : Integer.MAX_VALUE;
                        }
                        c55484Rie.A00 = i3;
                    } finally {
                    }
                }
            } else if (this instanceof C55471RiR) {
                C55471RiR c55471RiR = (C55471RiR) c55472RiS;
                C55472RiS c55472RiS2 = c55471RiR.A00;
                QPO qpo3 = c55471RiR.A01;
                RJX rjx3 = c55472RiS2.A01;
                RJU rju = rjx3.A0H;
                synchronized (rju) {
                    try {
                        synchronized (rjx3) {
                            qpo = rjx3.A0K;
                            int iA00 = qpo.A00();
                            int i4 = 0;
                            do {
                                if (((1 << i4) & qpo3.A00) != 0) {
                                    qpo.A01(i4, qpo3.A01[i4]);
                                }
                                i4++;
                            } while (i4 < 10);
                            int iA002 = qpo.A00();
                            c53781Qb3Arr = null;
                            if (iA002 == -1 || iA002 == iA00) {
                                j = 0;
                            } else {
                                j = iA002 - iA00;
                                Map map = rjx3.A0B;
                                if (!map.isEmpty()) {
                                    c53781Qb3Arr = (C53781Qb3[]) map.values().toArray(new C53781Qb3[map.size()]);
                                }
                            }
                        }
                        try {
                            if (rju.A05) {
                                throw AnonymousClass001.A0H("closed");
                            }
                            int i5 = rju.A00;
                            int i6 = qpo.A00;
                            if ((i6 & 32) != 0) {
                                i5 = qpo.A01[5];
                            }
                            rju.A00 = i5;
                            if ((i6 & 2) != 0 && (i = qpo.A01[1]) != -1 && (i2 = (c53872Qhj = rju.A01).A02) != (iMin = Math.min(i, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET))) {
                                if (iMin < i2) {
                                    c53872Qhj.A04 = Math.min(c53872Qhj.A04, iMin);
                                }
                                c53872Qhj.A06 = true;
                                c53872Qhj.A02 = iMin;
                                int i7 = c53872Qhj.A00;
                                if (iMin < i7) {
                                    if (iMin == 0) {
                                        Arrays.fill(c53872Qhj.A08, (Object) null);
                                        c53872Qhj.A03 = c53872Qhj.A08.length - 1;
                                        c53872Qhj.A01 = 0;
                                        c53872Qhj.A00 = 0;
                                    } else {
                                        C53872Qhj.A00(c53872Qhj, i7 - iMin);
                                    }
                                }
                            }
                            RJU.A00(rju, (byte) 4, (byte) 1, 0, 0);
                            rju.A03.flush();
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (IOException e3) {
                                PfW pfW4 = PfW.PROTOCOL_ERROR;
                                rjx3.A05(e3, pfW4, pfW4);
                            }
                        }
                    } finally {
                    }
                }
                if (c53781Qb3Arr != null) {
                    for (C53781Qb3 c53781Qb3 : c53781Qb3Arr) {
                        synchronized (c53781Qb3) {
                            try {
                                c53781Qb3.A00 += j;
                                if (j > 0) {
                                    c53781Qb3.notifyAll();
                                }
                            } finally {
                            }
                        }
                    }
                }
                RJX.A0N.execute(new C55468RiO(c55472RiS2, rjx3.A09));
            } else {
                try {
                    if (this instanceof C55470RiQ) {
                        C55470RiQ c55470RiQ = (C55470RiQ) c55472RiS;
                        try {
                            c55470RiQ.A01.A04(null, PfW.REFUSED_STREAM);
                        } catch (IOException e4) {
                            C53944QjW.A01.A03(AbstractC10760Rg.A0Z("Http2Connection.Listener failure for ", c55470RiQ.A00.A01.A09), e4, 4);
                            c55470RiQ.A01.A04(e4, PfW.PROTOCOL_ERROR);
                        }
                    } else if (this instanceof C55478RiY) {
                        C55478RiY c55478RiY = (C55478RiY) c55472RiS;
                        c55478RiY.A02.A07(true, c55478RiY.A00, c55478RiY.A01);
                    } else if (this instanceof C55469RiP) {
                        C55469RiP c55469RiP = (C55469RiP) c55472RiS;
                        RJX rjx4 = c55469RiP.A01;
                        int i8 = c55469RiP.A00;
                        synchronized (rjx4) {
                            try {
                                rjx4.A0C.remove(Integer.valueOf(i8));
                            } finally {
                            }
                        }
                    } else if (this instanceof C55479RiZ) {
                        C55479RiZ c55479RiZ = (C55479RiZ) c55472RiS;
                        RJX rjx5 = c55479RiZ.A02;
                        int i9 = c55479RiZ.A01;
                        c55479RiZ.A03.DB2(c55479RiZ.A00);
                        rjx5.A0H.A03(PfW.CANCEL, i9);
                        synchronized (rjx5) {
                            try {
                                rjx5.A0C.remove(Integer.valueOf(i9));
                            } finally {
                            }
                        }
                    } else if (this instanceof C55477RiX) {
                        C55477RiX c55477RiX = (C55477RiX) c55472RiS;
                        RJX rjx6 = c55477RiX.A02;
                        int i10 = c55477RiX.A00;
                        rjx6.A0H.A03(PfW.CANCEL, i10);
                        synchronized (rjx6) {
                            try {
                                rjx6.A0C.remove(Integer.valueOf(i10));
                            } finally {
                            }
                        }
                    } else if (this instanceof C55476RiW) {
                        C55476RiW c55476RiW = (C55476RiW) c55472RiS;
                        RJX rjx7 = c55476RiW.A02;
                        int i11 = c55476RiW.A00;
                        rjx7.A0H.A03(PfW.CANCEL, i11);
                        synchronized (rjx7) {
                            try {
                                rjx7.A0C.remove(Integer.valueOf(i11));
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } else if (this instanceof C55467RiN) {
                        ((C55467RiN) c55472RiS).A00.A07(false, 2, 0);
                    } else if (this instanceof C55475RiV) {
                        C55475RiV c55475RiV = (C55475RiV) c55472RiS;
                        try {
                            c55475RiV.A02.A0H.A02(c55475RiV.A00, c55475RiV.A01);
                        } catch (IOException e5) {
                            e = e5;
                            rjx = c55475RiV.A02;
                            ExecutorService executorService = RJX.A0N;
                            PfW pfW5 = PfW.PROTOCOL_ERROR;
                            rjx.A05(e, pfW5, pfW5);
                        }
                    } else if (this instanceof C55474RiU) {
                        C55474RiU c55474RiU = (C55474RiU) c55472RiS;
                        try {
                            c55474RiU.A02.A0H.A03(c55474RiU.A01, c55474RiU.A00);
                        } catch (IOException e6) {
                            e = e6;
                            rjx = c55474RiU.A02;
                            ExecutorService executorService2 = RJX.A0N;
                            PfW pfW52 = PfW.PROTOCOL_ERROR;
                            rjx.A05(e, pfW52, pfW52);
                        }
                    } else {
                        C55473RiT c55473RiT = (C55473RiT) c55472RiS;
                        RK6 rk6 = c55473RiT.A02;
                        rk6.A02.A09.A07();
                        try {
                            try {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                RK7 rk7 = rk6.A00;
                                arrayListA0t.addAll(rk7.A05);
                                C55115RaW c55115RaW = new C55115RaW();
                                c55115RaW.A00 = rk7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c55115RaW);
                                InterfaceC56048Ruw interfaceC56048Ruw = rk7.A0F;
                                C55113RaU c55113RaU = new C55113RaU();
                                c55113RaU.A00 = interfaceC56048Ruw;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c55113RaU);
                                C55111RaS c55111RaS = new C55111RaS();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c55111RaS);
                                C55112RaT c55112RaT = new C55112RaT();
                                c55112RaT.A00 = rk7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c55112RaT);
                                boolean z2 = rk6.A04;
                                if (!z2) {
                                    arrayListA0t.addAll(rk7.A06);
                                }
                                C55114RaV c55114RaV = new C55114RaV();
                                c55114RaV.A00 = z2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c55114RaV);
                                QSD qsd = rk6.A02;
                                QON qon = rk6.A01;
                                int i12 = rk7.A00;
                                int i13 = rk7.A01;
                                int i14 = rk7.A02;
                                C52797PtX c52797PtX = new C52797PtX();
                                c52797PtX.A04 = arrayListA0t;
                                c52797PtX.A08 = qsd;
                                c52797PtX.A07 = null;
                                c52797PtX.A01 = 0;
                                c52797PtX.A06 = qon;
                                c52797PtX.A05 = rk6;
                                c52797PtX.A00 = i12;
                                c52797PtX.A02 = i13;
                                c52797PtX.A03 = i14;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                try {
                                    rjoA00 = c52797PtX.A00(qon, null, qsd);
                                } catch (IOException e7) {
                                    try {
                                        throw rk6.A02.A01(e7);
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                } catch (Throwable th5) {
                                    rk6.A02.A01(null);
                                    throw th5;
                                }
                            } catch (IOException e8) {
                                c55473RiT.A00.A00(e8);
                            } catch (Throwable th6) {
                                th = th6;
                                z = false;
                            }
                            if (rk6.A02.A07()) {
                                AbstractC54088QoN.A08(rjoA00);
                                throw AnonymousClass001.A0H("Canceled");
                            }
                            rk6.A02.A01(null);
                            z = true;
                            try {
                                C53553QNt c53553QNt = c55473RiT.A00;
                                byte[] bArr = new byte[EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH];
                                try {
                                    RJM rjm = rjoA00.A0B;
                                    if (rjm != null) {
                                        FileStash fileStash = c53553QNt.A02;
                                        String str2 = c53553QNt.A03;
                                        Qm2 qm2 = c53553QNt.A01;
                                        InterfaceC55799Rpt interfaceC55799Rpt = c53553QNt.A00;
                                        try {
                                            InputStream inputStreamBUD = (rjm instanceof C55465RiL ? ((C55465RiL) rjm).A01 : ((C55466RiM) rjm).A00).BUD();
                                            try {
                                                OutputStream outputStreamWrite = fileStash.write(str2);
                                                while (true) {
                                                    try {
                                                        int i15 = inputStreamBUD.read(bArr);
                                                        if (i15 == -1) {
                                                            break;
                                                        } else {
                                                            outputStreamWrite.write(bArr, 0, i15);
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                outputStreamWrite.flush();
                                                AbstractC93754aD.A0I(qm2.A04).post(new RunnableC54952RUf(interfaceC55799Rpt, qm2, fileStash, str2));
                                                outputStreamWrite.close();
                                                inputStreamBUD.close();
                                                rjm.close();
                                            } finally {
                                            }
                                        } catch (Throwable th7) {
                                            try {
                                                throw th7;
                                            } catch (Throwable th8) {
                                                C0GM.A00(rjm, th7);
                                                throw th8;
                                            }
                                        }
                                    }
                                } catch (IOException e9) {
                                    c53553QNt.A00(e9);
                                }
                            } catch (IOException e10) {
                                C53944QjW.A01.A03(AbstractC10760Rg.A0Z("Callback failure for ", AbstractC10760Rg.A0x(rk6.A02.A07() ? "canceled " : "", rk6.A04 ? "web socket" : "call", " to ", rk6.A01.A03.A0A())), e10, 4);
                            } catch (Throwable th9) {
                                th = th9;
                                rk6.A02.A04();
                                if (!z) {
                                    IOException iOExceptionA0e = AbstractC50865Og0.A0e(th, "canceled due to ", AnonymousClass001.A0k());
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(iOExceptionA0e, th);
                                    c55473RiT.A00.A00(iOExceptionA0e);
                                }
                                throw th;
                            }
                            rk6.A00.A0G.A01(c55473RiT);
                        } catch (Throwable th10) {
                            rk6.A00.A0G.A01(c55473RiT);
                            throw th10;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        } finally {
            threadCurrentThread.setName(name);
        }
    }
}
