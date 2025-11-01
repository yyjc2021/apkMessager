package p000X;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public final class RKn implements Runnable {
    public static final String __redex_internal_original_name = "CacheableUrlTileProvider$BackgroundWriter";

    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        OutputStream pcV;
        Throwable th;
        QOB qob;
        RJZ rjz;
        int i;
        IllegalArgumentException th2;
        QPq qPq;
        FileOutputStream fileOutputStreamA0b;
        while (true) {
            try {
                C52526Pot c52526Pot = (C52526Pot) AbstractC51635Owf.A03.take();
                QOB qob2 = null;
                try {
                } catch (IOException e) {
                    e = e;
                    pcV = null;
                } catch (Throwable th3) {
                    throw th3;
                }
                if (c52526Pot.A01 == null) {
                    C53996QlE.A0C.A03("Tile stringKey is null");
                } else {
                    RJZ rjz2 = AbstractC51635Owf.A05;
                    String str = c52526Pot.A01;
                    synchronized (rjz2) {
                        if (rjz2.A03 == null) {
                            throw AnonymousClass001.A0P("cache is closed");
                        }
                        RJZ.A05(str);
                        LinkedHashMap linkedHashMap = rjz2.A0A;
                        QPq qPq2 = (QPq) linkedHashMap.get(str);
                        qob = null;
                        if (qPq2 == null) {
                            qPq2 = new QPq(rjz2, str);
                            linkedHashMap.put(str, qPq2);
                        } else if (qPq2.A00 == null) {
                        }
                        qob = new QOB(qPq2, rjz2);
                        qPq2.A00 = qob;
                        rjz2.A03.write(AbstractC10760Rg.A0a("DIRTY ", str, '\n'));
                        rjz2.A03.flush();
                    }
                    if (qob != null) {
                        try {
                            rjz = qob.A04;
                            i = rjz.A06;
                        } catch (IOException e2) {
                            e = e2;
                            pcV = null;
                            qob2 = qob;
                            try {
                                C53996QlE.A0E.A04(e);
                                if (qob2 != null && !qob2.A00) {
                                    try {
                                        qob2.A00();
                                    } catch (IOException unused) {
                                    }
                                }
                                if (pcV != null) {
                                    try {
                                        pcV.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                R1Z.A01(c52526Pot);
                            } catch (Throwable th4) {
                                th = th4;
                                if (qob2 != null) {
                                    if (!qob2.A00) {
                                        try {
                                            qob2.A00();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                }
                                if (pcV != null) {
                                    throw th;
                                }
                                try {
                                    pcV.close();
                                    throw th;
                                } catch (IOException unused4) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            pcV = null;
                            qob2 = qob;
                            if (!qob2.A00) {
                            }
                            if (pcV != null) {
                            }
                        }
                        if (0 < i) {
                            synchronized (rjz) {
                                try {
                                    qPq = qob.A02;
                                    if (qPq.A00 != qob) {
                                        throw AbstractC50863Ofy.A0g();
                                    }
                                    if (!qPq.A01) {
                                        qob.A03[0] = true;
                                    }
                                    File fileA01 = qPq.A01();
                                    try {
                                        fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA01);
                                    } catch (FileNotFoundException unused5) {
                                        rjz.A07.mkdirs();
                                        try {
                                            fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA01);
                                        } catch (FileNotFoundException unused6) {
                                            pcV = RJZ.A0E;
                                        }
                                    }
                                    pcV = new PcV(qob, fileOutputStreamA0b);
                                } catch (Throwable th6) {
                                    th2 = th6;
                                }
                                th2 = th6;
                            }
                            OutputStream outputStream = pcV;
                            pcV.write(c52526Pot.A02, 0, c52526Pot.A00);
                            if (qob.A01) {
                                RJZ.A00(qob, rjz, false);
                                rjz.A07(qPq.A02);
                            } else {
                                RJZ.A00(qob, rjz, true);
                            }
                            qob.A00 = true;
                            pcV.close();
                        } else {
                            th2 = AbstractC50864Ofz.A0p("Expected index ", " to be greater than 0 and less than the maximum value count of ", 0, i);
                        }
                        throw th2;
                    }
                }
                R1Z.A01(c52526Pot);
            } catch (InterruptedException unused7) {
            }
        }
    }
}
