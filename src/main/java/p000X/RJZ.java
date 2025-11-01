package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class RJZ implements Closeable {
    public int A00;
    public long A01;
    public Writer A03;
    public final File A07;
    public final File A08;
    public final File A09;
    public final File A0D;
    public static final Charset A0F = Charset.forName("US-ASCII");
    public static final Charset A0G = Charset.forName("UTF-8");
    public static final Pattern A0H = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream A0E = new PdH();
    public long A02 = 0;
    public final LinkedHashMap A0A = new LinkedHashMap(0, 0.75f, true);
    public long A04 = 0;
    public final ThreadPoolExecutor A0C = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final Callable A0B = new RYD(this, 0);
    public final int A05 = 2;
    public final int A06 = 1;

    public RJZ(File file, long j) {
        this.A07 = file;
        this.A08 = AnonymousClass001.A0F(file, "journal");
        this.A09 = AnonymousClass001.A0F(file, "journal.tmp");
        this.A0D = AnonymousClass001.A0F(file, "journal.bkp");
        this.A01 = j;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.RJZ) */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00cd A[Catch: all -> 0x00db, TRY_LEAVE, TryCatch #0 {, blocks: (B:63:0x0001, B:67:0x000a, B:70:0x000f, B:72:0x0013, B:74:0x0019, B:76:0x0023, B:78:0x002a, B:105:0x00da, B:79:0x0035, B:81:0x0039, B:83:0x003f, B:85:0x0045, B:86:0x005d, B:88:0x0062, B:90:0x0070, B:92:0x0083, B:93:0x008f, B:95:0x009e, B:97:0x00ba, B:99:0x00c7, B:101:0x00cd, B:96:0x00a6, B:104:0x00d6), top: B:109:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0039 A[Catch: all -> 0x00db, TryCatch #0 {, blocks: (B:63:0x0001, B:67:0x000a, B:70:0x000f, B:72:0x0013, B:74:0x0019, B:76:0x0023, B:78:0x002a, B:105:0x00da, B:79:0x0035, B:81:0x0039, B:83:0x003f, B:85:0x0045, B:86:0x005d, B:88:0x0062, B:90:0x0070, B:92:0x0083, B:93:0x008f, B:95:0x009e, B:97:0x00ba, B:99:0x00c7, B:101:0x00cd, B:96:0x00a6, B:104:0x00d6), top: B:109:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0070 A[Catch: all -> 0x00db, TryCatch #0 {, blocks: (B:63:0x0001, B:67:0x000a, B:70:0x000f, B:72:0x0013, B:74:0x0019, B:76:0x0023, B:78:0x002a, B:105:0x00da, B:79:0x0035, B:81:0x0039, B:83:0x003f, B:85:0x0045, B:86:0x005d, B:88:0x0062, B:90:0x0070, B:92:0x0083, B:93:0x008f, B:95:0x009e, B:97:0x00ba, B:99:0x00c7, B:101:0x00cd, B:96:0x00a6, B:104:0x00d6), top: B:109:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a6 A[Catch: all -> 0x00db, TryCatch #0 {, blocks: (B:63:0x0001, B:67:0x000a, B:70:0x000f, B:72:0x0013, B:74:0x0019, B:76:0x0023, B:78:0x002a, B:105:0x00da, B:79:0x0035, B:81:0x0039, B:83:0x003f, B:85:0x0045, B:86:0x005d, B:88:0x0062, B:90:0x0070, B:92:0x0083, B:93:0x008f, B:95:0x009e, B:97:0x00ba, B:99:0x00c7, B:101:0x00cd, B:96:0x00a6, B:104:0x00d6), top: B:109:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A00(QOB qob, RJZ rjz, boolean z) {
        synchronized (rjz) {
            QPq qPq = qob.A02;
            if (qPq.A00 != qob) {
                throw AbstractC50863Ofy.A0g();
            }
            if (!z || qPq.A01) {
                for (int i = 0; i < rjz.A06; i = 1) {
                    File fileA01 = qPq.A01();
                    if (!z) {
                        A04(fileA01);
                    } else if (fileA01.exists()) {
                        File fileA00 = qPq.A00();
                        fileA01.renameTo(fileA00);
                        long[] jArr = qPq.A03;
                        long j = jArr[i];
                        long length = fileA00.length();
                        jArr[i] = length;
                        rjz.A02 = (rjz.A02 - j) + length;
                    }
                }
                rjz.A00++;
                qPq.A00 = null;
                if (qPq.A01 || z) {
                    LinkedHashMap linkedHashMap = rjz.A0A;
                    String str = qPq.A02;
                    linkedHashMap.remove(str);
                    rjz.A03.write(AbstractC10760Rg.A0a("REMOVE ", str, '\n'));
                } else {
                    qPq.A01 = true;
                    Writer writer = rjz.A03;
                    String str2 = qPq.A02;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    long[] jArr2 = qPq.A03;
                    int length2 = jArr2.length;
                    for (int i2 = 0; i2 < length2; i2 = 1) {
                        long j2 = jArr2[i2];
                        sbA0k.append(' ');
                        sbA0k.append(j2);
                    }
                    writer.write(AbstractC10760Rg.A0l("CLEAN ", str2, sbA0k.toString(), '\n'));
                    if (z) {
                        rjz.A04 = 1 + rjz.A04;
                    }
                }
                rjz.A03.flush();
                if (rjz.A02 <= rjz.A01 || A06(rjz)) {
                    rjz.A0C.submit(rjz.A0B);
                }
            } else {
                for (int i3 = 0; i3 < rjz.A06; i3 = 1) {
                    if (!qob.A03[i3]) {
                        qob.A00();
                        throw C18O.A0V("Newly created entry didn't create value for index ", i3);
                    }
                    if (!qPq.A01().exists()) {
                        qob.A00();
                        break;
                    }
                }
                while (i < rjz.A06) {
                }
                rjz.A00++;
                qPq.A00 = null;
                if (!(qPq.A01 | z)) {
                }
                rjz.A03.flush();
                if (rjz.A02 <= rjz.A01) {
                    rjz.A0C.submit(rjz.A0B);
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r12v0 X.RJZ) */
    public static synchronized void A01(RJZ rjz) throws IOException {
        synchronized (rjz) {
            Writer writer = rjz.A03;
            if (writer != null) {
                writer.close();
            }
            File file = rjz.A09;
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
            Charset charset = A0F;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStreamA0b, charset));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write(ConstantsKt.CAMERA_ID_BACK);
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(rjz.A05));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(rjz.A06));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                Iterator itA11 = AnonymousClass001.A11(rjz.A0A);
                while (itA11.hasNext()) {
                    QPq qPq = (QPq) itA11.next();
                    if (qPq.A00 != null) {
                        bufferedWriter.write(AbstractC10760Rg.A0a("DIRTY ", qPq.A02, '\n'));
                    } else {
                        String str = qPq.A02;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        long[] jArr = qPq.A03;
                        int length = jArr.length;
                        for (int i = 0; i < length; i = 1) {
                            long j = jArr[i];
                            sbA0k.append(' ');
                            sbA0k.append(j);
                        }
                        bufferedWriter.write(AbstractC10760Rg.A0l("CLEAN ", str, sbA0k.toString(), '\n'));
                    }
                }
                bufferedWriter.close();
                File file2 = rjz.A08;
                if (file2.exists()) {
                    File file3 = rjz.A0D;
                    A04(file3);
                    if (!file2.renameTo(file3)) {
                        throw new IOException();
                    }
                }
                if (!file.renameTo(file2)) {
                    throw new IOException();
                }
                rjz.A0D.delete();
                rjz.A03 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2, true), charset));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        }
    }

    public static void A02(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static void A03(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw AbstractC50865Og0.A0e(file, "not a readable directory: ", AnonymousClass001.A0k());
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                A03(file2);
            }
            if (!file2.delete()) {
                throw AbstractC50865Og0.A0e(file2, "failed to delete file: ", AnonymousClass001.A0k());
            }
        }
    }

    public static void A04(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void A05(String str) {
        if (!C18O.A1V(str, A0H)) {
            throw C18O.A0S("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\"");
        }
    }

    public static boolean A06(RJZ rjz) {
        int i = rjz.A00;
        return i >= 2000 && i >= rjz.A0A.size();
    }

    public synchronized void A07(String str) throws IOException {
        if (this.A03 == null) {
            throw AnonymousClass001.A0P("cache is closed");
        }
        A05(str);
        LinkedHashMap linkedHashMap = this.A0A;
        QPq qPq = (QPq) linkedHashMap.get(str);
        if (qPq != null && qPq.A00 == null) {
            for (int i = 0; i < this.A06; i = 1) {
                File fileA00 = qPq.A00();
                if (fileA00.exists() && !fileA00.delete()) {
                    throw AbstractC50865Og0.A0e(fileA00, "failed to delete ", AnonymousClass001.A0k());
                }
                long j = this.A02;
                long[] jArr = qPq.A03;
                this.A02 = j - jArr[i];
                jArr[i] = 0;
            }
            this.A00++;
            this.A03.append((CharSequence) AbstractC10760Rg.A0a("REMOVE ", str, '\n'));
            linkedHashMap.remove(str);
            if (A06(this)) {
                this.A0C.submit(this.A0B);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.A03 != null) {
            Iterator itA1E = AbstractC50864Ofz.A1E(this.A0A.values());
            while (itA1E.hasNext()) {
                QOB qob = ((QPq) itA1E.next()).A00;
                if (qob != null) {
                    qob.A00();
                }
            }
            while (this.A02 > this.A01) {
                A07((String) AbstractC50864Ofz.A0x(AnonymousClass001.A10(this.A0A)));
            }
            this.A03.close();
            this.A03 = null;
        }
    }
}
