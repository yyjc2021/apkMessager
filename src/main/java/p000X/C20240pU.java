package p000X;

import android.util.Log;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldString;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;

/* renamed from: X.0pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20240pU implements InterfaceC13230bV {
    public File A00;
    public File A01;
    public final int A02;
    public final ReportFieldString A03;
    public final boolean A04;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0J;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(2:4|(1:10)(2:8|9))|11|105|12|(3:14|(1:16)(1:20)|17)(17:21|(1:23)|19|24|(2:25|(1:27)(1:111))|28|97|29|(1:31)(1:32)|33|(2:35|113)|112|40|(2:42|(15:104|46|109|47|(4:52|(2:54|(3:56|58|116)(1:117))(2:57|118)|59|48)|115|60|(1:64)|65|103|73|(3:76|74|107)|119|77|78))|(1:87)|88|(4:90|(1:92)|93|94)(2:95|96))|18|19|24|(3:25|(0)(0)|27)|28|97|29|(0)(0)|33|(0)|112|40|(0)|(0)|88|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
    
        p000X.AbstractC23000uN.A00().C3q(p000X.AbstractC19750od.A00(p000X.C0RG.A0J), r2, null);
        android.util.Log.e("LogcatCollector", "LogCatCollector.collectLogcat could not retrieve data.", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0092 A[EDGE_INSN: B:111:0x0092->B:28:0x0092 BREAK  A[LOOP:0: B:25:0x0081->B:27:0x0087], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087 A[Catch: IOException -> 0x00b6, LOOP:0: B:25:0x0081->B:27:0x0087, LOOP_END, TryCatch #5 {IOException -> 0x00b6, blocks: (B:12:0x0022, B:14:0x003e, B:16:0x0042, B:17:0x0046, B:18:0x004b, B:19:0x004e, B:25:0x0081, B:27:0x0087, B:28:0x0092, B:20:0x006d, B:21:0x0072, B:23:0x0076), top: B:105:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a A[Catch: IOException -> 0x00b9, TryCatch #0 {IOException -> 0x00b9, blocks: (B:29:0x0096, B:31:0x009a, B:35:0x00aa, B:32:0x009f), top: B:97:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f A[Catch: IOException -> 0x00b9, TryCatch #0 {IOException -> 0x00b9, blocks: (B:29:0x0096, B:31:0x009a, B:35:0x00aa, B:32:0x009f), top: B:97:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa A[Catch: IOException -> 0x00b9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00b9, blocks: (B:29:0x0096, B:31:0x009a, B:35:0x00aa, B:32:0x009f), top: B:97:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ae  */
    @Override // p000X.InterfaceC13230bV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sbA0l;
        File file;
        File file2;
        ArrayList arrayListA0t;
        File file3;
        String strValueOf;
        BufferedReader bufferedReader;
        ArrayList arrayListA0t2;
        int length;
        String line;
        int size;
        int i;
        if (!this.A04) {
            File file4 = this.A00;
            if (file4 != null && file4.exists()) {
                c19700oY.A0B(C19690oW.A07, enumC20320pd, this.A00);
                return;
            }
            this.A00 = null;
        }
        try {
            arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add("logcat");
            arrayListA0t.add("-d");
            arrayListA0t.add("-v");
            arrayListA0t.add("year");
            file3 = this.A00;
        } catch (IOException e) {
            e = e;
            sbA0l = null;
        }
        if (file3 == null) {
            int i2 = this.A02;
            if (i2 > 0) {
                arrayListA0t.add("-t");
                strValueOf = String.valueOf(i2);
            }
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(AnonymousClass001.A1b(arrayListA0t)).getInputStream()));
            arrayListA0t2 = AnonymousClass001.A0t();
            length = 0;
            while (true) {
                line = bufferedReader.readLine();
                if (line != null) {
                    break;
                }
                arrayListA0t2.add(line);
                length = length + line.length() + 1;
            }
            sbA0l = AnonymousClass001.A0l(length);
            int i3 = this.A02;
            size = i3 >= 0 ? arrayListA0t2.size() : Math.min(arrayListA0t2.size(), i3);
            for (i = 0; i < size; i++) {
                AnonymousClass001.A1I(sbA0l, (String) arrayListA0t2.get(i));
            }
            file = this.A01;
            if (file != null) {
                LinkedList linkedList = new LinkedList();
                if (file.exists() && this.A00 != null) {
                    try {
                        RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                        try {
                            long length2 = randomAccessFileA0I.length() - 1;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            int i4 = 0;
                            while (length2 >= 0 && i4 < this.A02) {
                                long j = length2 - 1;
                                randomAccessFileA0I.seek(length2);
                                char c = (char) randomAccessFileA0I.read();
                                if (c != '\n') {
                                    sbA0k.append(c);
                                } else if (sbA0k.length() > 0) {
                                    sbA0k.reverse();
                                    linkedList.offer(sbA0k.toString());
                                    sbA0k.setLength(0);
                                    i4++;
                                }
                                length2 = j;
                            }
                            if (sbA0k.length() > 0 && i4 < this.A02) {
                                sbA0k.reverse();
                                linkedList.offer(sbA0k.toString());
                            }
                            randomAccessFileA0I.close();
                        } finally {
                        }
                    } catch (IOException e2) {
                        AbstractC23000uN.A00().C3q(AbstractC19750od.A00(C0RG.A0J), e2, null);
                        Log.e("LogcatCollector", "LogCatCollector.truncateLogCatFileSize could not read logcat data.", e2);
                    }
                    try {
                        FileWriter fileWriter = new FileWriter(this.A00);
                        while (!linkedList.isEmpty()) {
                            try {
                                fileWriter.write((String) linkedList.removeLast());
                                fileWriter.write("\n");
                            } finally {
                            }
                        }
                        file.delete();
                        fileWriter.close();
                    } catch (IOException e3) {
                        AbstractC23000uN.A00().C3q(AbstractC19750od.A00(C0RG.A0J), e3, null);
                        Log.e("LogcatCollector", "LogCatCollector.truncateLogCatFileSize could not write logcat data.", e3);
                    }
                }
            }
            String string = sbA0l != null ? sbA0l.toString() : null;
            file2 = this.A00;
            if (file2 != null) {
                c19700oY.A0B(C19690oW.A07, enumC20320pd, file2);
                return;
            }
            ReportFieldString reportFieldString = this.A03;
            if (string == null) {
                string = XplatRemoteAsset.UNKNOWN;
            }
            c19700oY.A0A(reportFieldString, string);
            return;
        }
        File file5 = this.A01;
        strValueOf = file5 == null ? file3.getPath() : file5.getPath();
        arrayListA0t.add("-f");
        arrayListA0t.add(strValueOf);
        bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(AnonymousClass001.A1b(arrayListA0t)).getInputStream()));
        arrayListA0t2 = AnonymousClass001.A0t();
        length = 0;
        while (true) {
            line = bufferedReader.readLine();
            if (line != null) {
            }
            arrayListA0t2.add(line);
            length = length + line.length() + 1;
        }
        sbA0l = AnonymousClass001.A0l(length);
        int i32 = this.A02;
        if (i32 >= 0) {
        }
        while (i < size) {
        }
        file = this.A01;
        if (file != null) {
        }
        if (sbA0l != null) {
        }
        file2 = this.A00;
        if (file2 != null) {
        }
    }

    public C20240pU(ReportFieldString reportFieldString, File file, int i, boolean z) {
        this.A03 = reportFieldString;
        this.A00 = file;
        this.A02 = i;
        this.A04 = z;
        if (file == null || i <= 0) {
            return;
        }
        this.A01 = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(file.getPath(), "_tmp"));
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }

    public C20240pU() {
        this(AbstractC19630oQ.A7K, null, -1, true);
    }
}
