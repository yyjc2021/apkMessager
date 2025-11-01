package p000X;

import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.errorreporting.memory.heapsanitizer.HeapSanitizer;
import com.facebook.location.platform.api.Location;
import com.facebook.quicklog.EventBuilder;
import com.facebook.zstd.ZstdOutputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import org.tukaani.p133xz.LZMA2Options;
import org.tukaani.p133xz.lzma.LZMAEncoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.5gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117915gd extends MYR {
    public static final SparseArray A02 = new SparseArray();
    public final Runnable A00;
    public final Executor A01;

    public C117915gd(Executor executor, Runnable runnable) {
        this.A01 = executor;
        this.A00 = runnable;
    }

    @Override // p000X.MYR
    public boolean A01(int i) {
        SparseArray sparseArray = A02;
        C117925ge c117925ge = (C117925ge) sparseArray.get(i);
        if (c117925ge != null && c117925ge.A00 != null) {
            sparseArray.remove(i);
            if (!c117925ge.A00.isDone()) {
                if (c117925ge.A01) {
                    C18960nH.A0O("DumpUploadJob", "Job %d running past cancel - interrupt not supported", AnonymousClass001.A1Z(i));
                } else {
                    c117925ge.A00.cancel(false);
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.MYR
    public boolean A02(Bundle bundle, final InterfaceC50450OTf interfaceC50450OTf, final int i) {
        final C117925ge c117925ge = new C117925ge();
        FutureTask futureTask = new FutureTask(new Runnable() { // from class: X.5gf
            public static final String __redex_internal_original_name = "DumpUploadJob$$ExternalSyntheticLambda0";

            public static long A00(File file, File file2, int i2, int i3) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                OutputStream zstdOutputStream;
                Runtime runtime = Runtime.getRuntime();
                long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                    try {
                        if (i2 == 1) {
                            zstdOutputStream = new GZIPOutputStream(bufferedOutputStream);
                        } else if (i2 == 2) {
                            zstdOutputStream = new ZstdOutputStream(bufferedOutputStream, 4096, i3);
                        } else {
                            LZMA2Options lZMA2Options = new LZMA2Options();
                            LZMA2Options.A00(lZMA2Options, i3);
                            C11130Sz c11130Sz = new C11130Sz();
                            C0SW c0sw = new C0SW();
                            c11130Sz.A04 = c0sw;
                            c11130Sz.A05 = new C0SV();
                            c11130Sz.A02 = null;
                            c11130Sz.A00 = null;
                            c11130Sz.A07 = false;
                            c11130Sz.A01 = bufferedOutputStream;
                            c11130Sz.A06 = true;
                            LZMA2Options lZMA2Options2 = new LZMA2Options[]{lZMA2Options}[0];
                            C11140Tb c11140Tb = new C11140Tb();
                            byte[] bArr = new byte[1];
                            c11140Tb.A01 = bArr;
                            if (lZMA2Options2.A04 == 0) {
                                bArr[0] = 0;
                            } else {
                                bArr[0] = (byte) (LZMAEncoder.A00(Math.max(lZMA2Options2.A01, 4096) - 1) - 23);
                            }
                            c11140Tb.A00 = (LZMA2Options) lZMA2Options2.clone();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c11130Sz.A06 &= true;
                            c11130Sz.A08 = new InterfaceC11240Tm[]{c11140Tb};
                            c0sw.A00 = 4;
                            c11130Sz.A03 = new C0Sr();
                            c11130Sz.A01.write(C0T0.A01);
                            byte[] bArr2 = {0, (byte) c11130Sz.A04.A00};
                            c11130Sz.A01.write(bArr2);
                            C0SX.A00(c11130Sz.A01, bArr2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            zstdOutputStream = c11130Sz;
                        }
                        try {
                            byte[] bArr3 = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                            while (true) {
                                int i4 = bufferedInputStream.read(bArr3);
                                if (i4 == -1) {
                                    long jFreeMemory2 = runtime.totalMemory() - runtime.freeMemory();
                                    zstdOutputStream.flush();
                                    zstdOutputStream.close();
                                    bufferedOutputStream.close();
                                    bufferedInputStream.close();
                                    return jFreeMemory2 - jFreeMemory;
                                }
                                zstdOutputStream.write(bArr3, 0, i4);
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                        throw th;
                    } finally {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                    }
                }
            }

            public static void A01(InterfaceC161987i0 interfaceC161987i0, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                try {
                    DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(file.toPath());
                    if (directoryStreamNewDirectoryStream != null) {
                        try {
                            Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
                            if (it == null) {
                                C0OO.A00(it);
                                throw C0RU.createAndThrow();
                            }
                            while (it.hasNext()) {
                                interfaceC161987i0.DL0(it.next().toFile());
                            }
                            directoryStreamNewDirectoryStream.close();
                        } finally {
                        }
                    }
                } catch (IOException unused) {
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:143:0x02e7  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0313  */
            /* JADX WARN: Removed duplicated region for block: B:181:0x038f A[Catch: all -> 0x07b7, TryCatch #11 {all -> 0x07b7, blocks: (B:20:0x005c, B:22:0x0060, B:23:0x0062, B:25:0x006c, B:27:0x0076, B:29:0x0095, B:31:0x00ac, B:33:0x00c3, B:35:0x00c9, B:37:0x00cf, B:39:0x00d6, B:41:0x00da, B:43:0x00eb, B:44:0x00fc, B:46:0x0102, B:69:0x0159, B:71:0x0175, B:72:0x019d, B:74:0x01a3, B:76:0x01ad, B:78:0x01bc, B:79:0x01c8, B:80:0x01cd, B:82:0x01ea, B:95:0x0231, B:97:0x0238, B:98:0x023c, B:99:0x0240, B:103:0x0260, B:104:0x0261, B:107:0x026b, B:132:0x02c6, B:116:0x027d, B:118:0x0287, B:120:0x028b, B:122:0x028f, B:125:0x029c, B:127:0x02a0, B:131:0x02bb, B:134:0x02c8, B:136:0x02cc, B:138:0x02d0, B:175:0x0363, B:177:0x036b, B:179:0x038b, B:48:0x0108, B:50:0x010c, B:52:0x0110, B:53:0x0112, B:54:0x0122, B:181:0x038f, B:141:0x02df, B:285:0x07a1, B:289:0x07b3, B:150:0x02f3, B:151:0x02ff, B:154:0x0316, B:182:0x03bf, B:184:0x03c3, B:186:0x03c7, B:188:0x03d2, B:189:0x0417, B:156:0x031c, B:158:0x0320, B:160:0x0324, B:174:0x034f, B:164:0x0331, B:166:0x0335, B:168:0x0339, B:171:0x0344, B:173:0x034e, B:94:0x022e, B:288:0x07b0, B:190:0x041e, B:192:0x042f, B:194:0x043e, B:247:0x0657, B:248:0x0660, B:249:0x0663, B:197:0x044f, B:199:0x045a, B:200:0x045c, B:203:0x0469, B:206:0x04d9, B:208:0x052f, B:209:0x0535, B:211:0x0539, B:212:0x053f, B:214:0x0543, B:215:0x0549, B:217:0x054d, B:219:0x0553, B:220:0x0559, B:222:0x055d, B:223:0x0563, B:225:0x0567, B:226:0x056d, B:236:0x05f5, B:237:0x0604, B:239:0x0618, B:241:0x0625, B:244:0x063b, B:246:0x064f, B:242:0x062c, B:252:0x066d, B:254:0x067c, B:256:0x0698, B:258:0x06a0, B:259:0x06aa, B:260:0x06ad, B:262:0x06b1, B:251:0x0669, B:263:0x06ea, B:264:0x06f0, B:266:0x06f2, B:268:0x06fe, B:270:0x071e, B:272:0x0726, B:273:0x0732, B:274:0x0735, B:276:0x0739, B:55:0x0127, B:57:0x012d, B:66:0x014f, B:68:0x0155, B:60:0x013c, B:63:0x0146, B:286:0x07a8, B:47:0x0105, B:278:0x0778, B:280:0x077c, B:281:0x077e, B:282:0x078e, B:283:0x0793, B:84:0x01ff, B:88:0x0220, B:93:0x022d, B:92:0x022a), top: B:319:0x005c, outer: #0, inners: #5, #6, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:188:0x03d2 A[Catch: all -> 0x07b7, TryCatch #11 {all -> 0x07b7, blocks: (B:20:0x005c, B:22:0x0060, B:23:0x0062, B:25:0x006c, B:27:0x0076, B:29:0x0095, B:31:0x00ac, B:33:0x00c3, B:35:0x00c9, B:37:0x00cf, B:39:0x00d6, B:41:0x00da, B:43:0x00eb, B:44:0x00fc, B:46:0x0102, B:69:0x0159, B:71:0x0175, B:72:0x019d, B:74:0x01a3, B:76:0x01ad, B:78:0x01bc, B:79:0x01c8, B:80:0x01cd, B:82:0x01ea, B:95:0x0231, B:97:0x0238, B:98:0x023c, B:99:0x0240, B:103:0x0260, B:104:0x0261, B:107:0x026b, B:132:0x02c6, B:116:0x027d, B:118:0x0287, B:120:0x028b, B:122:0x028f, B:125:0x029c, B:127:0x02a0, B:131:0x02bb, B:134:0x02c8, B:136:0x02cc, B:138:0x02d0, B:175:0x0363, B:177:0x036b, B:179:0x038b, B:48:0x0108, B:50:0x010c, B:52:0x0110, B:53:0x0112, B:54:0x0122, B:181:0x038f, B:141:0x02df, B:285:0x07a1, B:289:0x07b3, B:150:0x02f3, B:151:0x02ff, B:154:0x0316, B:182:0x03bf, B:184:0x03c3, B:186:0x03c7, B:188:0x03d2, B:189:0x0417, B:156:0x031c, B:158:0x0320, B:160:0x0324, B:174:0x034f, B:164:0x0331, B:166:0x0335, B:168:0x0339, B:171:0x0344, B:173:0x034e, B:94:0x022e, B:288:0x07b0, B:190:0x041e, B:192:0x042f, B:194:0x043e, B:247:0x0657, B:248:0x0660, B:249:0x0663, B:197:0x044f, B:199:0x045a, B:200:0x045c, B:203:0x0469, B:206:0x04d9, B:208:0x052f, B:209:0x0535, B:211:0x0539, B:212:0x053f, B:214:0x0543, B:215:0x0549, B:217:0x054d, B:219:0x0553, B:220:0x0559, B:222:0x055d, B:223:0x0563, B:225:0x0567, B:226:0x056d, B:236:0x05f5, B:237:0x0604, B:239:0x0618, B:241:0x0625, B:244:0x063b, B:246:0x064f, B:242:0x062c, B:252:0x066d, B:254:0x067c, B:256:0x0698, B:258:0x06a0, B:259:0x06aa, B:260:0x06ad, B:262:0x06b1, B:251:0x0669, B:263:0x06ea, B:264:0x06f0, B:266:0x06f2, B:268:0x06fe, B:270:0x071e, B:272:0x0726, B:273:0x0732, B:274:0x0735, B:276:0x0739, B:55:0x0127, B:57:0x012d, B:66:0x014f, B:68:0x0155, B:60:0x013c, B:63:0x0146, B:286:0x07a8, B:47:0x0105, B:278:0x0778, B:280:0x077c, B:281:0x077e, B:282:0x078e, B:283:0x0793, B:84:0x01ff, B:88:0x0220, B:93:0x022d, B:92:0x022a), top: B:319:0x005c, outer: #0, inners: #5, #6, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:192:0x042f A[Catch: all -> 0x07b7, TryCatch #11 {all -> 0x07b7, blocks: (B:20:0x005c, B:22:0x0060, B:23:0x0062, B:25:0x006c, B:27:0x0076, B:29:0x0095, B:31:0x00ac, B:33:0x00c3, B:35:0x00c9, B:37:0x00cf, B:39:0x00d6, B:41:0x00da, B:43:0x00eb, B:44:0x00fc, B:46:0x0102, B:69:0x0159, B:71:0x0175, B:72:0x019d, B:74:0x01a3, B:76:0x01ad, B:78:0x01bc, B:79:0x01c8, B:80:0x01cd, B:82:0x01ea, B:95:0x0231, B:97:0x0238, B:98:0x023c, B:99:0x0240, B:103:0x0260, B:104:0x0261, B:107:0x026b, B:132:0x02c6, B:116:0x027d, B:118:0x0287, B:120:0x028b, B:122:0x028f, B:125:0x029c, B:127:0x02a0, B:131:0x02bb, B:134:0x02c8, B:136:0x02cc, B:138:0x02d0, B:175:0x0363, B:177:0x036b, B:179:0x038b, B:48:0x0108, B:50:0x010c, B:52:0x0110, B:53:0x0112, B:54:0x0122, B:181:0x038f, B:141:0x02df, B:285:0x07a1, B:289:0x07b3, B:150:0x02f3, B:151:0x02ff, B:154:0x0316, B:182:0x03bf, B:184:0x03c3, B:186:0x03c7, B:188:0x03d2, B:189:0x0417, B:156:0x031c, B:158:0x0320, B:160:0x0324, B:174:0x034f, B:164:0x0331, B:166:0x0335, B:168:0x0339, B:171:0x0344, B:173:0x034e, B:94:0x022e, B:288:0x07b0, B:190:0x041e, B:192:0x042f, B:194:0x043e, B:247:0x0657, B:248:0x0660, B:249:0x0663, B:197:0x044f, B:199:0x045a, B:200:0x045c, B:203:0x0469, B:206:0x04d9, B:208:0x052f, B:209:0x0535, B:211:0x0539, B:212:0x053f, B:214:0x0543, B:215:0x0549, B:217:0x054d, B:219:0x0553, B:220:0x0559, B:222:0x055d, B:223:0x0563, B:225:0x0567, B:226:0x056d, B:236:0x05f5, B:237:0x0604, B:239:0x0618, B:241:0x0625, B:244:0x063b, B:246:0x064f, B:242:0x062c, B:252:0x066d, B:254:0x067c, B:256:0x0698, B:258:0x06a0, B:259:0x06aa, B:260:0x06ad, B:262:0x06b1, B:251:0x0669, B:263:0x06ea, B:264:0x06f0, B:266:0x06f2, B:268:0x06fe, B:270:0x071e, B:272:0x0726, B:273:0x0732, B:274:0x0735, B:276:0x0739, B:55:0x0127, B:57:0x012d, B:66:0x014f, B:68:0x0155, B:60:0x013c, B:63:0x0146, B:286:0x07a8, B:47:0x0105, B:278:0x0778, B:280:0x077c, B:281:0x077e, B:282:0x078e, B:283:0x0793, B:84:0x01ff, B:88:0x0220, B:93:0x022d, B:92:0x022a), top: B:319:0x005c, outer: #0, inners: #5, #6, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:277:0x0775  */
            /* JADX WARN: Removed duplicated region for block: B:314:0x044f A[EXC_TOP_SPLITTER, LOOP:0: B:314:0x044f->B:242:0x062c, LOOP_START, PHI: r6
              0x044f: PHI (r6v6 long) = (r6v5 long), (r6v9 long) binds: [B:191:0x042d, B:242:0x062c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x010c A[Catch: all -> 0x07b7, TryCatch #11 {all -> 0x07b7, blocks: (B:20:0x005c, B:22:0x0060, B:23:0x0062, B:25:0x006c, B:27:0x0076, B:29:0x0095, B:31:0x00ac, B:33:0x00c3, B:35:0x00c9, B:37:0x00cf, B:39:0x00d6, B:41:0x00da, B:43:0x00eb, B:44:0x00fc, B:46:0x0102, B:69:0x0159, B:71:0x0175, B:72:0x019d, B:74:0x01a3, B:76:0x01ad, B:78:0x01bc, B:79:0x01c8, B:80:0x01cd, B:82:0x01ea, B:95:0x0231, B:97:0x0238, B:98:0x023c, B:99:0x0240, B:103:0x0260, B:104:0x0261, B:107:0x026b, B:132:0x02c6, B:116:0x027d, B:118:0x0287, B:120:0x028b, B:122:0x028f, B:125:0x029c, B:127:0x02a0, B:131:0x02bb, B:134:0x02c8, B:136:0x02cc, B:138:0x02d0, B:175:0x0363, B:177:0x036b, B:179:0x038b, B:48:0x0108, B:50:0x010c, B:52:0x0110, B:53:0x0112, B:54:0x0122, B:181:0x038f, B:141:0x02df, B:285:0x07a1, B:289:0x07b3, B:150:0x02f3, B:151:0x02ff, B:154:0x0316, B:182:0x03bf, B:184:0x03c3, B:186:0x03c7, B:188:0x03d2, B:189:0x0417, B:156:0x031c, B:158:0x0320, B:160:0x0324, B:174:0x034f, B:164:0x0331, B:166:0x0335, B:168:0x0339, B:171:0x0344, B:173:0x034e, B:94:0x022e, B:288:0x07b0, B:190:0x041e, B:192:0x042f, B:194:0x043e, B:247:0x0657, B:248:0x0660, B:249:0x0663, B:197:0x044f, B:199:0x045a, B:200:0x045c, B:203:0x0469, B:206:0x04d9, B:208:0x052f, B:209:0x0535, B:211:0x0539, B:212:0x053f, B:214:0x0543, B:215:0x0549, B:217:0x054d, B:219:0x0553, B:220:0x0559, B:222:0x055d, B:223:0x0563, B:225:0x0567, B:226:0x056d, B:236:0x05f5, B:237:0x0604, B:239:0x0618, B:241:0x0625, B:244:0x063b, B:246:0x064f, B:242:0x062c, B:252:0x066d, B:254:0x067c, B:256:0x0698, B:258:0x06a0, B:259:0x06aa, B:260:0x06ad, B:262:0x06b1, B:251:0x0669, B:263:0x06ea, B:264:0x06f0, B:266:0x06f2, B:268:0x06fe, B:270:0x071e, B:272:0x0726, B:273:0x0732, B:274:0x0735, B:276:0x0739, B:55:0x0127, B:57:0x012d, B:66:0x014f, B:68:0x0155, B:60:0x013c, B:63:0x0146, B:286:0x07a8, B:47:0x0105, B:278:0x0778, B:280:0x077c, B:281:0x077e, B:282:0x078e, B:283:0x0793, B:84:0x01ff, B:88:0x0220, B:93:0x022d, B:92:0x022a), top: B:319:0x005c, outer: #0, inners: #5, #6, #8, #16 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                final C117965gi c117965gi;
                AtomicBoolean atomicBoolean;
                C80563oY c80563oYCky;
                long length;
                C80403oH c80403oH;
                long jCeil;
                String str;
                String message;
                int i2;
                EventBuilder eventBuilderA00;
                String str2;
                BufferedReader bufferedReader;
                File fileA0G;
                long jUptimeMillis;
                String str3;
                CharSequence charSequence;
                int i3;
                int i4;
                String string;
                int i5;
                long jUptimeMillis2;
                String str4;
                CharSequence charSequence2;
                C80413oI c80413oI;
                CharSequence charSequence3;
                CharSequence charSequence4;
                CharSequence charSequence5;
                C117915gd c117915gd = this;
                int i6 = i;
                C117925ge c117925ge2 = c117925ge;
                InterfaceC50450OTf interfaceC50450OTf2 = interfaceC50450OTf;
                c117915gd.A00.run();
                C80473oP c80473oPA00 = C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00();
                synchronized (c80473oPA00) {
                    C80413oI c80413oI2 = c80473oPA00.A0F;
                }
                try {
                    c117925ge2.A01 = true;
                    synchronized (c80473oPA00) {
                        try {
                            if (c80473oPA00.A02 == null) {
                                AbstractC11170Te.A02("MemoryManager.getMemoryUploader", 929584891);
                                c80473oPA00.A02 = (C117965gi) c80473oPA00.A0N.get();
                                AbstractC11170Te.A00(-1053800489);
                            }
                            c117965gi = c80473oPA00.A02;
                        } finally {
                        }
                    }
                    atomicBoolean = c117965gi.A0A;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        try {
                            C4ZS c4zsA04 = (C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00()).A04();
                            c80563oYCky = c4zsA04.Cky();
                            if (c80563oYCky != null) {
                                boolean z = false;
                                int i7 = 0;
                                CharSequence charSequence6 = c80563oYCky.A09;
                                if (TextUtils.isEmpty(charSequence6)) {
                                    c4zsA04.ANb();
                                } else {
                                    File fileA0G2 = AnonymousClass001.A0G(charSequence6.toString());
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append((Object) charSequence6);
                                    String str5 = ".gz";
                                    File fileA0G3 = AnonymousClass001.A0G(AnonymousClass001.A0e(".gz", sbA0k));
                                    if (!fileA0G3.exists()) {
                                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                        sbA0k2.append((Object) charSequence6);
                                        File fileA0G4 = AnonymousClass001.A0G(AnonymousClass001.A0e(".zst", sbA0k2));
                                        if (!fileA0G4.exists()) {
                                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                            sbA0k3.append((Object) charSequence6);
                                            fileA0G4 = AnonymousClass001.A0G(AnonymousClass001.A0e(".xz", sbA0k3));
                                            if (!fileA0G4.exists()) {
                                                fileA0G4 = fileA0G3;
                                            }
                                        }
                                        if (fileA0G2.exists()) {
                                            if (fileA0G4.exists()) {
                                                fileA0G4.delete();
                                                String str6 = c80563oYCky.A0C;
                                                if (str6 != null && (charSequence5 = c80563oYCky.A07) != null) {
                                                    int i8 = c80563oYCky.A00;
                                                    long length2 = fileA0G2.length();
                                                    int i9 = c117965gi.A01;
                                                    int i10 = c117965gi.A00;
                                                    C80403oH c80403oH2 = c117965gi.A06;
                                                    if (c80403oH2 != null) {
                                                        c80403oH2.A02(charSequence5, str6, "partial_compressed_file", i8, i9, i10, 0, length2);
                                                    }
                                                }
                                            }
                                            if (fileA0G2.canRead()) {
                                            }
                                            fileA0G2.delete();
                                            c4zsA04.ANb();
                                        } else {
                                            if (fileA0G4.exists()) {
                                                fileA0G2 = fileA0G4;
                                                z = true;
                                                String name = fileA0G4.getName();
                                                if (name.endsWith(".gz")) {
                                                    i7 = 1;
                                                } else if (name.endsWith(".zst")) {
                                                    i7 = 2;
                                                } else {
                                                    if (!name.endsWith(".xz")) {
                                                        throw AbstractC10760Rg.A04("Unknown compressed extension ", name);
                                                    }
                                                    i7 = 3;
                                                }
                                                if (!fileA0G4.canRead()) {
                                                    fileA0G4.delete();
                                                }
                                            }
                                            c4zsA04.ANb();
                                        }
                                        length = fileA0G2.length();
                                        C0OO.A00(c80563oYCky.A0C);
                                        C0OO.A00(c80563oYCky.A07);
                                        String str7 = c80563oYCky.A0C;
                                        CharSequence charSequence7 = c80563oYCky.A07;
                                        int i11 = c80563oYCky.A00;
                                        int i12 = c80563oYCky.A02;
                                        int i13 = c80563oYCky.A01;
                                        c80403oH = c117965gi.A06;
                                        if (c80403oH != null) {
                                            EventBuilder eventBuilderA002 = C80403oH.A00(c80403oH, charSequence7, str7, AbstractC76793hO.A00(687), i11);
                                            eventBuilderA002.annotate("file_size", length);
                                            eventBuilderA002.annotate(AbstractC76793hO.A00(528), z);
                                            eventBuilderA002.annotate("number_of_chunks", i12);
                                            eventBuilderA002.annotate("current_chunk_index", i13);
                                            eventBuilderA002.report();
                                        }
                                        int i14 = c80563oYCky.A00;
                                        if (i14 > c117965gi.A02) {
                                            String str8 = c80563oYCky.A0C;
                                            CharSequence charSequence8 = c80563oYCky.A07;
                                            int i15 = c80563oYCky.A02;
                                            int i16 = c80563oYCky.A01;
                                            if (c80403oH != null) {
                                                EventBuilder eventBuilderA003 = C80403oH.A00(c80403oH, charSequence8, str8, "upload_abandoned", i14);
                                                eventBuilderA003.annotate("file_size", length);
                                                if (i15 > 0) {
                                                    eventBuilderA003.annotate("number_of_chunks", i15);
                                                    eventBuilderA003.annotate("current_chunk_index", i16);
                                                }
                                                eventBuilderA003.report();
                                            }
                                        } else {
                                            c80563oYCky.A00 = i14 + 1;
                                            C80473oP.A00().A04().DDY(c80563oYCky);
                                            C0OO.A00(c80563oYCky.A0C);
                                            C0OO.A00(c80563oYCky.A07);
                                            int i17 = c117965gi.A01;
                                            if (z) {
                                                jCeil = (long) Math.ceil(length / c80563oYCky.A02);
                                                if (jCeil > 104857600) {
                                                }
                                            } else {
                                                String str9 = "hprof_upload_failed_compression";
                                                File fileA01 = AbstractC10760Rg.A01(c80563oYCky.A0A, ".txt", fileA0G2.getParentFile());
                                                if (fileA01.exists()) {
                                                    try {
                                                        try {
                                                            bufferedReader = new BufferedReader(new FileReader(fileA01));
                                                        } catch (IOException | NumberFormatException unused) {
                                                        }
                                                        try {
                                                            String line = bufferedReader.readLine();
                                                            if (line != null) {
                                                                c80563oYCky.A06 = Long.parseLong(line);
                                                                C80473oP.A00().A04().DDY(c80563oYCky);
                                                            }
                                                            bufferedReader.close();
                                                            fileA01.delete();
                                                        } catch (Throwable th) {
                                                            try {
                                                                bufferedReader.close();
                                                            } catch (Throwable th2) {
                                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th3) {
                                                        fileA01.delete();
                                                        throw th3;
                                                    }
                                                }
                                                if (c117965gi.A0B) {
                                                    String path = fileA0G2.getPath();
                                                    if (i17 != 1) {
                                                    }
                                                    fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(path, str5));
                                                    jUptimeMillis = SystemClock.uptimeMillis();
                                                    int i18 = c117965gi.A00;
                                                    long jA00 = A00(fileA0G2, fileA0G, i17, i18);
                                                    jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                                                    if (jUptimeMillis2 > 2147483647L) {
                                                    }
                                                    fileA0G2.delete();
                                                    str4 = c80563oYCky.A0C;
                                                    if (str4 != null) {
                                                        int i19 = c80563oYCky.A00;
                                                        long length3 = fileA0G.length();
                                                        int i20 = (int) jUptimeMillis2;
                                                        if (c80403oH != null) {
                                                        }
                                                    }
                                                    fileA0G2 = fileA0G;
                                                    length = fileA0G.length();
                                                    i7 = i17;
                                                    jCeil = (long) Math.ceil(length / c80563oYCky.A02);
                                                    if (jCeil > 104857600) {
                                                    }
                                                } else {
                                                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                                                    try {
                                                        C80473oP c80473oPA002 = C80473oP.A00();
                                                        synchronized (c80473oPA002) {
                                                            try {
                                                                if (c80473oPA002.A03 == null) {
                                                                    AbstractC11170Te.A02("MemoryManager.getHprofFileSanitizer", -1032081470);
                                                                    InterfaceC12750aj interfaceC12750aj = c80473oPA002.A0J;
                                                                    AnonymousClass066.A00(interfaceC12750aj);
                                                                    c80473oPA002.A03 = (HeapSanitizer) interfaceC12750aj.get();
                                                                    AbstractC11170Te.A00(1919573225);
                                                                }
                                                            } catch (Throwable th4) {
                                                                throw th4;
                                                            }
                                                        }
                                                        String canonicalPath = fileA0G2.getCanonicalPath();
                                                        if (!HeapSanitizer.sInit) {
                                                            synchronized (HeapSanitizer.class) {
                                                                try {
                                                                    if (!HeapSanitizer.sInit) {
                                                                        C20050pB.loadLibrary("hprofsanitizer");
                                                                        HeapSanitizer.sInit = true;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    throw th5;
                                                                }
                                                            }
                                                        }
                                                        String strNativeSanitizeHprof = HeapSanitizer.nativeSanitizeHprof(canonicalPath);
                                                        if (strNativeSanitizeHprof.length() > 0) {
                                                            throw AnonymousClass001.A0H(AbstractC10760Rg.A0Z("hprofsanitizer: ", strNativeSanitizeHprof));
                                                        }
                                                        String str10 = c80563oYCky.A0C;
                                                        if (str10 != null && (charSequence4 = c80563oYCky.A07) != null) {
                                                            long jUptimeMillis4 = SystemClock.uptimeMillis() - jUptimeMillis3;
                                                            if (jUptimeMillis4 > 2147483647L) {
                                                                jUptimeMillis4 = 2147483647L;
                                                            }
                                                            int i21 = c80563oYCky.A00;
                                                            if (c80403oH != null) {
                                                                EventBuilder eventBuilderA004 = C80403oH.A00(c80403oH, charSequence4, str10, "sanitization_succeeded", i21);
                                                                eventBuilderA004.annotate("file_size", length);
                                                                eventBuilderA004.annotate("time_to_sanitize_ms", (int) jUptimeMillis4);
                                                                eventBuilderA004.report();
                                                            }
                                                        }
                                                        String path2 = fileA0G2.getPath();
                                                        if (i17 != 1) {
                                                            if (i17 == 2) {
                                                                str5 = ".zst";
                                                            } else {
                                                                if (i17 != 3) {
                                                                    throw AbstractC10760Rg.A03("Unknown compression type ", i17);
                                                                }
                                                                str5 = ".xz";
                                                            }
                                                        }
                                                        fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(path2, str5));
                                                        jUptimeMillis = SystemClock.uptimeMillis();
                                                        try {
                                                            int i182 = c117965gi.A00;
                                                            long jA002 = A00(fileA0G2, fileA0G, i17, i182);
                                                            jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                                                            if (jUptimeMillis2 > 2147483647L) {
                                                                jUptimeMillis2 = 2147483647L;
                                                            }
                                                            fileA0G2.delete();
                                                            str4 = c80563oYCky.A0C;
                                                            if (str4 != null && (charSequence2 = c80563oYCky.A07) != null) {
                                                                int i192 = c80563oYCky.A00;
                                                                long length32 = fileA0G.length();
                                                                int i202 = (int) jUptimeMillis2;
                                                                if (c80403oH != null) {
                                                                    EventBuilder eventBuilderA005 = C80403oH.A00(c80403oH, charSequence2, str4, AbstractC76793hO.A00(434), i192);
                                                                    eventBuilderA005.annotate(AbstractC76793hO.A00(203), length);
                                                                    eventBuilderA005.annotate(AbstractC76793hO.A00(433), length32);
                                                                    eventBuilderA005.annotate(AbstractC76793hO.A00(680), i202);
                                                                    eventBuilderA005.annotate(AbstractC76793hO.A00(435), i17);
                                                                    eventBuilderA005.annotate(AbstractC76793hO.A00(145), i182);
                                                                    eventBuilderA005.annotate(AbstractC76793hO.A00(536), jA002);
                                                                    eventBuilderA005.report();
                                                                }
                                                            }
                                                            fileA0G2 = fileA0G;
                                                            length = fileA0G.length();
                                                            i7 = i17;
                                                            jCeil = (long) Math.ceil(length / c80563oYCky.A02);
                                                            if (jCeil > 104857600) {
                                                                fileA0G2.getPath();
                                                                int i22 = c80563oYCky.A02;
                                                                String str11 = c80563oYCky.A0C;
                                                                CharSequence charSequence9 = c80563oYCky.A07;
                                                                int i23 = c80563oYCky.A00;
                                                                i2 = c80563oYCky.A01;
                                                                if (c80403oH != null) {
                                                                    eventBuilderA00 = C80403oH.A00(c80403oH, charSequence9, str11, "upload_abandoned", i23);
                                                                    eventBuilderA00.annotate("file_size", length);
                                                                    if (i22 > 0) {
                                                                        eventBuilderA00.annotate("number_of_chunks", i22);
                                                                        str2 = "current_chunk_index";
                                                                        eventBuilderA00.annotate(str2, i2);
                                                                    }
                                                                    eventBuilderA00.report();
                                                                }
                                                            } else {
                                                                while (true) {
                                                                    try {
                                                                        long j = jCeil * c80563oYCky.A01;
                                                                        if (jCeil + j > length) {
                                                                            jCeil = length - j;
                                                                        }
                                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                        if (i7 == 1) {
                                                                            str = "5";
                                                                        } else if (i7 == 2) {
                                                                            str = "14";
                                                                        } else {
                                                                            if (i7 != 3) {
                                                                                throw AbstractC10760Rg.A03("Unknown compression type ", i7);
                                                                            }
                                                                            str = "15";
                                                                        }
                                                                        arrayListA0t.add(new Pair("filetype", str));
                                                                        arrayListA0t.add(new Pair("crash_id", c80563oYCky.A07));
                                                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                        JSONObject jSONObjectPut = jSONObjectA15.put("dump_id", c80563oYCky.A07).put("dump_cause", c80563oYCky.A0C).put("maximum_heap_size", Runtime.getRuntime().maxMemory()).put("is_backgrounded", c80563oYCky.A0H).put("was_ever_foregrounded", c80563oYCky.A0I).put("file_name", c80563oYCky.A09).put("uid", c80563oYCky.A0G).put("filetype", "5");
                                                                        Object obj = c80563oYCky.A08;
                                                                        if (obj == null) {
                                                                            obj = "";
                                                                        }
                                                                        jSONObjectPut.put("endpoint_history", obj).put("hprof_new_architecture", true).put("build_id", c80563oYCky.A0J).put("app_version_name", c80563oYCky.A0K).put("number_of_chunks", c80563oYCky.A02).put("current_chunk_index", c80563oYCky.A01).put("dump_time_millis", c80563oYCky.A03).put("dump_uptime_millis", c80563oYCky.A04).put("oom_time_millis", c80563oYCky.A06);
                                                                        String str12 = c80563oYCky.A0D;
                                                                        if (str12 != null) {
                                                                            jSONObjectA15.put("endpoint", str12);
                                                                        }
                                                                        String str13 = c80563oYCky.A0A;
                                                                        if (str13 != null) {
                                                                            jSONObjectA15.put("asl_session_id", str13);
                                                                        }
                                                                        String str14 = c80563oYCky.A0M;
                                                                        if (str14 != null) {
                                                                            jSONObjectA15.put("report_source_ref", str14);
                                                                        }
                                                                        String str15 = c80563oYCky.A0B;
                                                                        if (str15 != null && !str15.isEmpty()) {
                                                                            jSONObjectA15.put("dump_cause_details", str15);
                                                                        }
                                                                        String str16 = c80563oYCky.A0F;
                                                                        if (str16 != null) {
                                                                            jSONObjectA15.put("trace_id", str16);
                                                                        }
                                                                        String str17 = c80563oYCky.A0L;
                                                                        if (str17 != null) {
                                                                            jSONObjectA15.put("report_source", str17);
                                                                        }
                                                                        C117955gh c117955gh = c117965gi.A04;
                                                                        arrayListA0t.add(new Pair(Location.EXTRAS, jSONObjectA15.put("app", c117955gh.A01).put("app_id", c117955gh.A00).put(AnonymousClass000.A00(78), c117955gh.A03).put("brand", Build.BRAND).put("model", Build.MODEL).put(AnonymousClass000.A00(202), Build.VERSION.RELEASE).put("memclass", c117955gh.A02).put("file_offset", j).put("chunk_size", jCeil).toString()));
                                                                        C117945gg c117945gg = c117965gi.A08;
                                                                        int i24 = c80563oYCky.A02;
                                                                        FTr fTr = new FTr();
                                                                        fTr.A01 = arrayListA0t;
                                                                        fTr.A00 = fileA0G2;
                                                                        boolean z2 = i24 > 1;
                                                                        C34890Gh5 c34890Gh5 = new C34890Gh5();
                                                                        c34890Gh5.A02 = z2;
                                                                        c34890Gh5.A01 = j;
                                                                        c34890Gh5.A00 = jCeil;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        message = "";
                                                                        try {
                                                                            if (!AnonymousClass001.A1U(((C1UK) c117945gg.A00.get()).A06(C117945gg.A01, c34890Gh5, fTr))) {
                                                                                break;
                                                                            }
                                                                            fileA0G2.getPath();
                                                                            int i25 = c80563oYCky.A01 + 1;
                                                                            c80563oYCky.A01 = i25;
                                                                            int i26 = c80563oYCky.A02;
                                                                            if (i25 == i26) {
                                                                                String str18 = c80563oYCky.A0C;
                                                                                CharSequence charSequence10 = c80563oYCky.A07;
                                                                                int i27 = c80563oYCky.A00;
                                                                                if (c80403oH != null) {
                                                                                    i2 = i26 - 1;
                                                                                    eventBuilderA00 = C80403oH.A00(c80403oH, charSequence10, str18, AbstractC76793hO.A00(689), i27);
                                                                                    eventBuilderA00.annotate("file_size", length);
                                                                                    if (i26 > 0) {
                                                                                        eventBuilderA00.annotate("number_of_chunks", i26);
                                                                                        str2 = "current_chunk_index";
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                C80473oP.A00().A04().DDY(c80563oYCky);
                                                                            }
                                                                        } catch (Exception e) {
                                                                            message = e.getMessage();
                                                                        }
                                                                    } catch (IOException | JSONException e2) {
                                                                        C0OO.A00(c80563oYCky.A0C);
                                                                        C0OO.A00(c80563oYCky.A07);
                                                                        if (c80403oH != null) {
                                                                            String str19 = c80563oYCky.A0C;
                                                                            CharSequence charSequence11 = c80563oYCky.A07;
                                                                            int i28 = c80563oYCky.A00;
                                                                            String message2 = e2.getMessage();
                                                                            int i29 = c80563oYCky.A02;
                                                                            int i30 = c80563oYCky.A01;
                                                                            EventBuilder eventBuilderA006 = C80403oH.A00(c80403oH, charSequence11, str19, AbstractC50862Ofx.A00(21), i28);
                                                                            eventBuilderA006.annotate("file_size", length);
                                                                            if (message2 != null) {
                                                                                eventBuilderA006.annotate("reason", message2);
                                                                            }
                                                                            if (i29 > 0) {
                                                                                eventBuilderA006.annotate("number_of_chunks", i29);
                                                                                eventBuilderA006.annotate("current_chunk_index", i30);
                                                                            }
                                                                            eventBuilderA006.report();
                                                                        }
                                                                        C80413oI c80413oI3 = c117965gi.A07;
                                                                        if (c80413oI3 != null) {
                                                                            c80413oI3.A00("hprof_upload_failed", e2, "dump_cause", c80563oYCky.A0C, "dump_cause_details", c80563oYCky.A0B, "hprof_id", c80563oYCky.A07.toString(), "file_size", String.valueOf(length), "number_of_chunks", String.valueOf(c80563oYCky.A02), "current_chunk_index", String.valueOf(c80563oYCky.A01));
                                                                        }
                                                                    }
                                                                }
                                                                eventBuilderA00.report();
                                                            }
                                                        } catch (IOException e3) {
                                                            str3 = c80563oYCky.A0C;
                                                            if (str3 != null && (charSequence = c80563oYCky.A07) != null) {
                                                                long jUptimeMillis5 = SystemClock.uptimeMillis() - jUptimeMillis;
                                                                long j2 = jUptimeMillis5 <= 2147483647L ? jUptimeMillis5 : 2147483647L;
                                                                i3 = c80563oYCky.A00;
                                                                i4 = c117965gi.A00;
                                                                string = e3.toString();
                                                                if (c80403oH != null) {
                                                                    i5 = (int) j2;
                                                                    c80403oH.A02(charSequence, str3, string, i3, i17, i4, i5, length);
                                                                }
                                                            }
                                                            c80413oI = c117965gi.A07;
                                                            if (c80413oI != null) {
                                                            }
                                                            if (c117965gi.A05 != null) {
                                                            }
                                                            atomicBoolean.set(false);
                                                        } catch (OutOfMemoryError e4) {
                                                            str3 = c80563oYCky.A0C;
                                                            if (str3 != null && (charSequence = c80563oYCky.A07) != null) {
                                                                i3 = c80563oYCky.A00;
                                                                i4 = c117965gi.A00;
                                                                string = e4.toString();
                                                                if (c80403oH != null) {
                                                                    i5 = 0;
                                                                    c80403oH.A02(charSequence, str3, string, i3, i17, i4, i5, length);
                                                                }
                                                            }
                                                            c80413oI = c117965gi.A07;
                                                            if (c80413oI != null) {
                                                            }
                                                            if (c117965gi.A05 != null) {
                                                            }
                                                            atomicBoolean.set(false);
                                                        }
                                                    } catch (IOException e5) {
                                                        String str20 = c80563oYCky.A0C;
                                                        if (str20 != null && (charSequence3 = c80563oYCky.A07) != null) {
                                                            long jUptimeMillis6 = SystemClock.uptimeMillis() - jUptimeMillis3;
                                                            if (jUptimeMillis6 > 2147483647L) {
                                                                jUptimeMillis6 = 2147483647L;
                                                            }
                                                            int i31 = c80563oYCky.A00;
                                                            String string2 = e5.toString();
                                                            if (c80403oH != null) {
                                                                EventBuilder eventBuilderA007 = C80403oH.A00(c80403oH, charSequence3, str20, "sanitization_failed", i31);
                                                                eventBuilderA007.annotate("file_size", length);
                                                                eventBuilderA007.annotate("time_to_sanitize_ms", (int) jUptimeMillis6);
                                                                eventBuilderA007.annotate("reason", string2);
                                                                eventBuilderA007.report();
                                                            }
                                                        }
                                                        str9 = "hprof_upload_failed_sanitization";
                                                        c80413oI = c117965gi.A07;
                                                        if (c80413oI != null) {
                                                            C0OO.A00(c80563oYCky.A07);
                                                            c80413oI.A01(str9, "dump_cause", c80563oYCky.A0C, "dump_cause_details", c80563oYCky.A0B, "hprof_id", c80563oYCky.A07.toString(), "attempts_to_upload", Integer.toString(c80563oYCky.A00));
                                                        }
                                                        if (c117965gi.A05 != null) {
                                                        }
                                                        atomicBoolean.set(false);
                                                    }
                                                }
                                            }
                                        }
                                        fileA0G2.delete();
                                        c4zsA04.ANb();
                                    }
                                }
                            } else {
                                A01(new InterfaceC161987i0() { // from class: X.5gk
                                    @Override // p000X.InterfaceC161987i0
                                    public final void DL0(File file) {
                                        int iIndexOf;
                                        C117965gi c117965gi2 = c117965gi;
                                        String name2 = file.getName();
                                        if (name2.endsWith("hprof") || name2.endsWith("hprof.gz") || name2.endsWith("hprof.zst") || name2.endsWith("hprof.xz")) {
                                            C80403oH c80403oH3 = c117965gi2.A06;
                                            if (c80403oH3 != null) {
                                                int iIndexOf2 = name2.indexOf(95);
                                                if (iIndexOf2 >= 0 && (iIndexOf = name2.indexOf(46, iIndexOf2)) >= 0) {
                                                    name2 = name2.substring(iIndexOf2 + 1, iIndexOf);
                                                }
                                                long length4 = file.length();
                                                EventBuilder eventBuilderA008 = C80403oH.A00(c80403oH3, name2, XplatRemoteAsset.UNKNOWN, "upload_abandoned", 0);
                                                eventBuilderA008.annotate("file_size", length4);
                                                eventBuilderA008.report();
                                            }
                                            file.delete();
                                        }
                                    }
                                }, (C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00()).A02().A0C);
                            }
                            if (c117965gi.A05 != null) {
                                A01(new InterfaceC161987i0() { // from class: X.5gl
                                    @Override // p000X.InterfaceC161987i0
                                    public final void DL0(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                        C117965gi c117965gi2 = c117965gi;
                                        Matcher matcher = AbstractC80583oa.A00.matcher(file.getName());
                                        if (matcher.matches()) {
                                            String strGroup = matcher.group(1);
                                            String strGroup2 = matcher.group(2);
                                            if (strGroup != null && strGroup2 != null) {
                                                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                                                try {
                                                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                                                    try {
                                                        for (String line2 = bufferedReader2.readLine(); line2 != null; line2 = bufferedReader2.readLine()) {
                                                            sbA0k4.append(line2);
                                                            sbA0k4.append('\n');
                                                        }
                                                        C80403oH c80403oH3 = c117965gi2.A05;
                                                        if (c80403oH3 != null) {
                                                            String string3 = sbA0k4.toString();
                                                            EventBuilder eventBuilderMarkEventBuilder = c80403oH3.A01.markEventBuilder(21373416, strGroup);
                                                            eventBuilderMarkEventBuilder.annotate("hprof_id", strGroup2);
                                                            eventBuilderMarkEventBuilder.annotate("contents", string3);
                                                            eventBuilderMarkEventBuilder.report();
                                                        }
                                                        bufferedReader2.close();
                                                    } finally {
                                                    }
                                                } catch (IOException e6) {
                                                    C80413oI c80413oI4 = c117965gi2.A07;
                                                    if (c80413oI4 != null) {
                                                        c80413oI4.A00("hprof_additional_data_upload_failed", e6, "hprof_id", strGroup2, "file_type", strGroup);
                                                    }
                                                }
                                            }
                                            file.delete();
                                        }
                                    }
                                }, (C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00()).A02().A0C);
                            }
                            atomicBoolean.set(false);
                        } catch (Throwable th6) {
                            atomicBoolean.set(false);
                            throw th6;
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
                C0OO.A00(c80563oYCky.A0C);
                C0OO.A00(c80563oYCky.A07);
                if (c80403oH != null) {
                    String str21 = c80563oYCky.A0C;
                    CharSequence charSequence12 = c80563oYCky.A07;
                    int i32 = c80563oYCky.A00;
                    int i33 = c80563oYCky.A02;
                    int i34 = c80563oYCky.A01;
                    EventBuilder eventBuilderA008 = C80403oH.A00(c80403oH, charSequence12, str21, AbstractC50862Ofx.A00(21), i32);
                    eventBuilderA008.annotate("file_size", length);
                    if (message != null) {
                        eventBuilderA008.annotate("reason", message);
                    }
                    if (i33 > 0) {
                        eventBuilderA008.annotate("number_of_chunks", i33);
                        eventBuilderA008.annotate("current_chunk_index", i34);
                    }
                    eventBuilderA008.report();
                }
                C80413oI c80413oI4 = c117965gi.A07;
                if (c80413oI4 != null) {
                    c80413oI4.A01("hprof_upload_failed_network_error", "dump_cause", c80563oYCky.A0C, "dump_cause_details", c80563oYCky.A0B, "hprof_id", c80563oYCky.A07.toString(), "file_size", String.valueOf(length), "number_of_chunks", String.valueOf(c80563oYCky.A02), "current_chunk_index", String.valueOf(c80563oYCky.A01), "error_message", message);
                }
                if (c117965gi.A05 != null) {
                }
                atomicBoolean.set(false);
            }
        }, null);
        c117925ge.A00 = futureTask;
        A02.append(i, c117925ge);
        this.A01.execute(futureTask);
        return true;
    }
}
