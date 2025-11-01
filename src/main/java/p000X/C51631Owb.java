package p000X;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.Owb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51631Owb extends OGP {
    public static final String __redex_internal_original_name = "CacheableUrlTileProvider$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ AbstractC51635Owf A01;

    public C51631Owb(Context context, AbstractC51635Owf abstractC51635Owf) {
        this.A01 = abstractC51635Owf;
        this.A00 = context;
    }

    @Override // p000X.OGP, java.lang.Runnable
    public void run() throws IOException {
        String strA00;
        String strSubstring;
        File cacheDir = this.A00.getCacheDir();
        long freeSpace = cacheDir.getFreeSpace();
        if (freeSpace >= 30) {
            int i = freeSpace >= 100 ? 5242880 : 2097152;
            File fileA0F = AnonymousClass001.A0F(cacheDir, ".facebook_cache");
            long j = i;
            try {
                if (j <= 0) {
                    throw AnonymousClass001.A0L(AnonymousClass000.A00(248));
                }
                File fileA0F2 = AnonymousClass001.A0F(fileA0F, "journal.bkp");
                if (fileA0F2.exists()) {
                    File fileA0F3 = AnonymousClass001.A0F(fileA0F, "journal");
                    if (fileA0F3.exists()) {
                        fileA0F2.delete();
                    } else if (!fileA0F2.renameTo(fileA0F3)) {
                        throw new IOException();
                    }
                }
                RJZ rjz = new RJZ(fileA0F, j);
                File file = rjz.A08;
                if (file.exists()) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        Charset charset = RJZ.A0F;
                        RJR rjr = new RJR(rjz, fileInputStream, charset);
                        try {
                            String strA002 = rjr.A00();
                            String strA003 = rjr.A00();
                            String strA004 = rjr.A00();
                            String strA005 = rjr.A00();
                            String strA006 = rjr.A00();
                            if (!"libcore.io.DiskLruCache".equals(strA002) || !ConstantsKt.CAMERA_ID_BACK.equals(strA003) || !Integer.toString(2).equals(strA004) || !Integer.toString(1).equals(strA005) || !"".equals(strA006)) {
                                throw AnonymousClass001.A0H(AbstractC10760Rg.A18("unexpected journal header: [", strA002, ", ", strA003, ", ", strA005, ", ", strA006, "]"));
                            }
                            int i2 = 0;
                            while (true) {
                                try {
                                    strA00 = rjr.A00();
                                    int iIndexOf = strA00.indexOf(32);
                                    if (iIndexOf == -1) {
                                        throw C18O.A0P("unexpected journal line: ", strA00);
                                    }
                                    int i3 = iIndexOf + 1;
                                    int iIndexOf2 = strA00.indexOf(32, i3);
                                    if (iIndexOf2 == -1) {
                                        strSubstring = strA00.substring(i3);
                                        if (iIndexOf == 6 && strA00.startsWith("REMOVE")) {
                                            rjz.A0A.remove(strSubstring);
                                        }
                                        i2++;
                                    } else {
                                        strSubstring = strA00.substring(i3, iIndexOf2);
                                    }
                                    LinkedHashMap linkedHashMap = rjz.A0A;
                                    QPq qPq = (QPq) linkedHashMap.get(strSubstring);
                                    if (qPq == null) {
                                        qPq = new QPq(rjz, strSubstring);
                                        linkedHashMap.put(strSubstring, qPq);
                                    }
                                    if (iIndexOf2 != -1) {
                                        if (iIndexOf != 5 || !strA00.startsWith("CLEAN")) {
                                            break;
                                        }
                                        String[] strArrSplit = AnonymousClass001.A0W(iIndexOf2, strA00).split(" ");
                                        qPq.A01 = true;
                                        qPq.A00 = null;
                                        int length = strArrSplit.length;
                                        if (length != qPq.A04.A06) {
                                            throw C18O.A0P("unexpected journal line: ", Arrays.toString(strArrSplit));
                                        }
                                        for (int i4 = 0; i4 < length; i4 = 1) {
                                            try {
                                                qPq.A03[i4] = C18N.A0C(strArrSplit, i4);
                                            } catch (NumberFormatException unused) {
                                                throw C18O.A0P("unexpected journal line: ", Arrays.toString(strArrSplit));
                                            }
                                        }
                                        i2++;
                                    } else if (iIndexOf == 5) {
                                        if (!strA00.startsWith("DIRTY")) {
                                            break;
                                        }
                                        qPq.A00 = new QOB(qPq, rjz);
                                        i2++;
                                    } else if (iIndexOf != 4 || !strA00.startsWith("READ")) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                } catch (EOFException unused2) {
                                    LinkedHashMap linkedHashMap2 = rjz.A0A;
                                    rjz.A00 = i2 - linkedHashMap2.size();
                                    RJZ.A02(rjr);
                                    RJZ.A04(rjz.A09);
                                    Iterator itA11 = AnonymousClass001.A11(linkedHashMap2);
                                    while (itA11.hasNext()) {
                                        QPq qPq2 = (QPq) itA11.next();
                                        if (qPq2.A00 == null) {
                                            rjz.A02 += qPq2.A03[0];
                                        } else {
                                            qPq2.A00 = null;
                                            RJZ.A04(qPq2.A00());
                                            RJZ.A04(qPq2.A01());
                                            itA11.remove();
                                        }
                                    }
                                    rjz.A03 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), charset));
                                }
                            }
                            throw C18O.A0P("unexpected journal line: ", strA00);
                        } catch (Throwable th) {
                            RJZ.A02(rjr);
                            throw th;
                        }
                    } catch (IOException e) {
                        PrintStream printStream = System.out;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("DiskLruCache ");
                        sbA0k.append(fileA0F);
                        AbstractC36438HSt.A1W(" is corrupt: ", sbA0k, e);
                        printStream.println(AnonymousClass001.A0e(", removing", sbA0k));
                        rjz.close();
                        RJZ.A03(rjz.A07);
                    }
                } else {
                    fileA0F.mkdirs();
                    rjz = new RJZ(fileA0F, j);
                    RJZ.A01(rjz);
                }
                AbstractC51635Owf.A05 = rjz;
                Thread thread = new Thread(new RKn());
                AbstractC51635Owf.A02 = thread;
                thread.start();
            } catch (IOException e2) {
                C53996QlE.A0B.A04(e2);
            }
        }
    }
}
