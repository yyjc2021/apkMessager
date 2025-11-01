package p000X;

import android.net.Uri;
import android.util.Log;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.BlockingQueue;

/* renamed from: X.OwR */
/* loaded from: classes10.dex */
public abstract class AbstractC51621OwR extends AbstractC51615OwL {
    public InterfaceC56038Rum A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0174 A[LOOP:2: B:252:0x0172->B:253:0x0174, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.Mxf] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.QlE] */
    @Override // p000X.AbstractC51615OwL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53997QlF A09(int i, int i2, int i3) throws IOException {
        C52526Pot c52526PotA00;
        C53997QlF c53997QlFA00;
        boolean z;
        int i4;
        AbstractC51635Owf abstractC51635Owf = (AbstractC51635Owf) this.A00;
        if (i < 0) {
            throw AnonymousClass001.A0L("x cannot deceed 0");
        }
        if (i2 < 0) {
            throw AnonymousClass001.A0L("y cannot deceed 0");
        }
        int i5 = 2 << (i3 - 1);
        if (i > i5) {
            throw AbstractC50864Ofz.A0p("x cannot exceed ", " for zoom level ", i5, i3);
        }
        if (i2 > i5) {
            throw AbstractC50864Ofz.A0p("y cannot exceed ", " for zoom level ", i5, i3);
        }
        C51622OwS c51622OwS = (C51622OwS) abstractC51635Owf;
        try {
            String string = c51622OwS.A02;
            if (string.isEmpty()) {
                StringBuilder sbA0o = AnonymousClass001.A0o("&_nc_client_caller=");
                C53507QKs c53507QKs = c51622OwS.A01;
                sbA0o.append(Uri.encode(c53507QKs.A05));
                String str = c53507QKs.A06;
                if (str != null) {
                    sbA0o.append("&_nc_client_id=");
                    sbA0o.append(Uri.encode(str));
                }
                if (c51622OwS.A03 == null) {
                    c51622OwS.A03 = c51622OwS.A01.A08 ? "dark" : null;
                }
                string = sbA0o.toString();
                c51622OwS.A02 = string;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC85703yw.A00(i, i2, i3));
            sbA0k.append("&x=");
            sbA0k.append(i);
            sbA0k.append("&y=");
            sbA0k.append(i2);
            sbA0k.append("&z=");
            sbA0k.append(i3);
            sbA0k.append("&size=");
            sbA0k.append(((R1Z) c51622OwS).A00);
            sbA0k.append("&ppi=");
            sbA0k.append(c51622OwS.A00);
            sbA0k.append("&language=");
            sbA0k.append(AbstractC85703yw.A05);
            String str2 = c51622OwS.A03;
            ?? url = new URL(C18P.A0n(str2 != null ? AbstractC10760Rg.A0Z("&theme=", str2) : "", string, sbA0k));
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(i);
            sbA0k2.append("_");
            sbA0k2.append(i2);
            sbA0k2.append("_");
            sbA0k2.append(i3);
            sbA0k2.append("_");
            sbA0k2.append(AbstractC85703yw.A06);
            sbA0k2.append("_");
            sbA0k2.append(AbstractC85703yw.A0D.A02);
            String str3 = c51622OwS.A03;
            String strA0e = AnonymousClass001.A0e(str3 != null ? AbstractC10760Rg.A0Z("_", str3) : "", sbA0k2);
            if (AbstractC51635Owf.A05 != null) {
                InputStream[] inputStreamArr = null;
                C52526Pot c52526PotA002 = null;
                if (AbstractC51635Owf.A05 == null) {
                    abstractC51635Owf.A01.incrementAndGet();
                    long jNanoTime = System.nanoTime();
                    url = AbstractC48238Mxf.A01.A00(url);
                    c52526PotA00 = R1Z.A00(url, true);
                    if (url != 0) {
                    }
                    if (c52526PotA00 != null) {
                    }
                    return null;
                }
                try {
                    RJZ rjz = AbstractC51635Owf.A05;
                    synchronized (rjz) {
                        if (rjz.A03 == null) {
                            throw AnonymousClass001.A0P("cache is closed");
                        }
                        RJZ.A05(strA0e);
                        QPq qPq = (QPq) rjz.A0A.get(strA0e);
                        z = false;
                        if (qPq != null && qPq.A01) {
                            int i6 = rjz.A06;
                            InputStream[] inputStreamArr2 = new InputStream[i6];
                            for (int i7 = 0; i7 < i6; i7 = 1) {
                                try {
                                    inputStreamArr2[i7] = new FileInputStream(qPq.A00());
                                } catch (FileNotFoundException unused) {
                                    for (int i8 = 0; i8 < i6; i8 = 1) {
                                        InputStream inputStream = inputStreamArr2[i8];
                                        if (inputStream == null) {
                                            break;
                                        }
                                        RJZ.A02(inputStream);
                                    }
                                }
                            }
                            rjz.A00++;
                            rjz.A03.append((CharSequence) AbstractC10760Rg.A0a("READ ", strA0e, '\n'));
                            if (RJZ.A06(rjz)) {
                                rjz.A0C.submit(rjz.A0B);
                            }
                            z = true;
                            inputStreamArr = inputStreamArr2;
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    z = false;
                }
                if (z) {
                    try {
                        try {
                            InputStream inputStream2 = inputStreamArr[0];
                            if (inputStream2 != null) {
                                c52526PotA002 = R1Z.A00(inputStream2, false);
                            }
                        } catch (Throwable th) {
                            if (!z) {
                                throw th;
                            }
                            for (InputStream inputStream3 : inputStreamArr) {
                                RJZ.A02(inputStream3);
                            }
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        C53996QlE.A0D.A04(e);
                        if (z) {
                            while (i < r2) {
                            }
                            if (c52526PotA002 == null) {
                                abstractC51635Owf.A01.incrementAndGet();
                                long jNanoTime2 = System.nanoTime();
                                try {
                                    url = AbstractC48238Mxf.A01.A00(url);
                                } catch (IOException e3) {
                                    e = e3;
                                    url = 0;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                                try {
                                    c52526PotA00 = R1Z.A00(url, true);
                                    if (url != 0) {
                                    }
                                    if (c52526PotA00 != null) {
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    C53996QlE.A0T.A04(e);
                                    if (url != 0) {
                                        try {
                                            url.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    return null;
                                }
                                return null;
                            }
                        }
                        return c53997QlFA00;
                    }
                    for (InputStream inputStream4 : inputStreamArr) {
                        RJZ.A02(inputStream4);
                    }
                    if (c52526PotA002 == null && (i4 = c52526PotA002.A00) != 0) {
                        c53997QlFA00 = C53997QlF.A00(c52526PotA002.A02, i4);
                        R1Z.A01(c52526PotA002);
                        if (c53997QlFA00 != null) {
                            abstractC51635Owf.A00.incrementAndGet();
                        }
                    }
                }
                abstractC51635Owf.A01.incrementAndGet();
                long jNanoTime22 = System.nanoTime();
                try {
                    url = AbstractC48238Mxf.A01.A00(url);
                    c52526PotA00 = R1Z.A00(url, true);
                    if (url != 0) {
                        try {
                            url.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (c52526PotA00 != null) {
                        ((R1Z) abstractC51635Owf).A01.getAndAdd(c52526PotA00.A00);
                        url = C53996QlE.A0U;
                        url.A02(c52526PotA00.A00);
                        AbstractC50864Ofz.A1N(C53996QlE.A0V, jNanoTime22);
                        int i9 = c52526PotA00.A00;
                        if (i9 != 0) {
                            c53997QlFA00 = C53997QlF.A00(c52526PotA00.A02, i9);
                            if (c53997QlFA00 == null) {
                                R1Z.A01(c52526PotA00);
                                return c53997QlFA00;
                            }
                            if (AbstractC51635Owf.A05 == null) {
                                R1Z.A01(c52526PotA00);
                            }
                            c52526PotA00.A01 = strA0e;
                            while (true) {
                                BlockingQueue blockingQueue = AbstractC51635Owf.A03;
                                if (blockingQueue.offer(c52526PotA00)) {
                                    break;
                                }
                                C52526Pot c52526Pot = (C52526Pot) blockingQueue.poll();
                                if (c52526Pot != null) {
                                    R1Z.A01(c52526Pot);
                                }
                            }
                        }
                    }
                    return null;
                } finally {
                }
            }
            return c53997QlFA00;
        } catch (MalformedURLException e5) {
            Log.e("MapTileProvider", "Broken URL provided", e5);
            return InterfaceC56038Rum.A00;
        }
    }
}
