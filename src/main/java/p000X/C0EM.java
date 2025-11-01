package p000X;

import android.content.Context;
import com.facebook.common.dextricks.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.0EM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EM {
    public C08230Ef A00 = null;
    public final Context A01;
    public final File A02;
    public final String A03;
    public final Executor A04;
    public final AbstractC16240gi[] A05;
    public static final Executor A07 = new Executor() { // from class: X.0EN
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    };
    public static final C0EO A06 = new C0EO();

    public C0EM(Context context, File file, String str, ArrayList arrayList, Executor executor) {
        this.A01 = context;
        this.A02 = file;
        this.A05 = (AbstractC16240gi[]) arrayList.toArray(new AbstractC16240gi[arrayList.size()]);
        this.A04 = executor;
        this.A03 = str;
    }

    public static void A00(C0EM c0em) throws IOException {
        C08230Ef c08230Ef = c0em.A00;
        if (c08230Ef == null) {
            C0OO.A00(c08230Ef);
            throw C0RU.createAndThrow();
        }
        c08230Ef.close();
        c0em.A00 = null;
        A06.A01(c0em.A03);
    }

    public static byte[] A02(InputStream inputStream, byte[] bArr, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, 0, Math.min(i - i2, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET));
            if (i3 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i3);
            i2 += i3;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:?, code lost:
    
        throw new java.io.FileNotFoundException(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:?, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:?, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
    
        A01(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        if (r0.mkdirs() != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c5, code lost:
    
        if (r0.isDirectory() != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cd, code lost:
    
        throw p000X.AnonymousClass001.A0H("Could not create the destination directory");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d2, code lost:
    
        if (r10 >= r12) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d4, code lost:
    
        r11 = r13[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d6, code lost:
    
        r9 = r11.A00(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dc, code lost:
    
        r0 = r11.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00de, code lost:
    
        if (r0 == null) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e0, code lost:
    
        r6 = new java.io.FileOutputStream(r0);
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00eb, code lost:
    
        r15 = r9.read(r8, 0, java.lang.Math.min(Integer.MAX_VALUE - r3, com.facebook.common.dextricks.Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f6, code lost:
    
        if (r15 == (-1)) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f8, code lost:
    
        r6.write(r8, 0, r15);
        r3 = r3 + r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fc, code lost:
    
        if (r3 >= Integer.MAX_VALUE) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ff, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0102, code lost:
    
        r9.close();
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0108, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0109, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010f, code lost:
    
        p000X.C0OO.A00(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0117, code lost:
    
        java.lang.Throwable.class.getDeclaredMethod("addSuppressed", java.lang.Throwable.class).invoke(r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011a, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011b, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x011c, code lost:
    
        r10 = r13.getMessage();
        p000X.C0OO.A00(r10);
        r8 = p000X.AbstractC10760Rg.A0Z(", ", p000X.C03T.A00(r11.getClass()));
        r6 = p000X.AbstractC10760Rg.A0x(", unpacker failed to unpack ", r11.A02, " to ", r11.A01);
        r0 = r11.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013f, code lost:
    
        if (r0 != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0141, code lost:
    
        r0 = p000X.AbstractC10760Rg.A0Z(" at ", r0.getCanonicalPath());
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014b, code lost:
    
        r8 = p000X.AbstractC10760Rg.A0x(r10, r8, r6, r0);
        p000X.C18960nH.A0E("AppUnpacker", p000X.AbstractC10760Rg.A0x(r8, ", stack: ", android.util.Log.getStackTraceString(r13), " end of stack.\n"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0163, code lost:
    
        throw new java.io.FileNotFoundException(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0164, code lost:
    
        r0 = " with no destination file";
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0167, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0168, code lost:
    
        if (r9 != null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016a, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016f, code lost:
    
        java.lang.Throwable.class.getDeclaredMethod("addSuppressed", java.lang.Throwable.class).invoke(r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0172, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0173, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0174, code lost:
    
        r0 = r10.getMessage();
        p000X.C0OO.A00(r0);
        r9 = p000X.AnonymousClass001.A0o(r0);
        r3 = p000X.AnonymousClass001.A0k();
        r3.append(", directory path: ");
        r3.append(r0.getCanonicalPath());
        r3.append(" exists: ");
        r3.append(r0.exists());
        r3.append(", retry count: ");
        r3.append(0);
        p000X.AnonymousClass001.A1H(r9, r3);
        r6 = r0.getParentFile();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01aa, code lost:
    
        if (r6 != null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ac, code lost:
    
        r5 = r6.exists();
        r3 = p000X.AnonymousClass001.A0k();
        r3.append(", parent directory path: ");
        r3.append(r6.getCanonicalPath());
        r3.append(" exists: ");
        r3.append(r5);
        p000X.AnonymousClass001.A1H(r9, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01cb, code lost:
    
        if (r5 != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ce, code lost:
    
        r6 = r6.getParentFile();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d3, code lost:
    
        r8 = r6.listFiles();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d7, code lost:
    
        if (r8 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d9, code lost:
    
        r6 = r8.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01dd, code lost:
    
        p000X.C18960nH.A0O("AppUnpacker", "File in parent directory after: %s", r8[r5].getName());
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ef, code lost:
    
        p000X.C18960nH.A0F("AppUnpacker", "The folder is empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f4, code lost:
    
        r6 = r9.toString();
        p000X.C18960nH.A0E("AppUnpacker", p000X.AbstractC10760Rg.A0x(r6, ", stack: ", android.util.Log.getStackTraceString(r10), " end of stack.\n"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x020e, code lost:
    
        r20.A04.execute(new p000X.RunnableC16230gh(r20));
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0226, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0227, code lost:
    
        A01(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03() throws FileNotFoundException {
        boolean zA02;
        char c;
        try {
            C0CT.A01(2147483648L, "AppUnpacker.lock", -1244634176);
            try {
                C0EO c0eo = A06;
                String str = this.A03;
                synchronized (c0eo) {
                    try {
                        Map map = c0eo.A00;
                        C0ER c0er = (C0ER) map.get(str);
                        if (c0er == null) {
                            C0ER c0er2 = new C0ER();
                            c0er2.A01.acquire();
                            map.put(str, c0er2);
                        } else {
                            c0er.A00++;
                            try {
                                c0er.A01.acquire();
                            } catch (InterruptedException | RuntimeException e) {
                                C0EO.A00(c0eo, str);
                                throw e;
                            }
                        }
                    } finally {
                    }
                }
                try {
                    if (this.A00 != null) {
                        throw new AssertionError();
                    }
                    Context context = this.A01;
                    File filesDir = context.getFilesDir();
                    if (filesDir == null || !filesDir.exists()) {
                        filesDir = AnonymousClass001.A0G("/data/local/tmp");
                    }
                    File file = new File(filesDir, AbstractC10760Rg.A0Z(str, ".lock"));
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    this.A00 = new C08230Ef(file);
                    C0CT.A00(2147483648L, -1211033660);
                    C0CT.A01(2147483648L, "AppUnpacker.unpack()", 1834813825);
                    try {
                        byte[] bArr = new byte[Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET];
                        File file2 = this.A02;
                        File file3 = new File(file2, ".unpacked");
                        int i = 0;
                        if (file2.exists()) {
                            zA02 = file3.exists() ? false : true;
                        }
                        while (true) {
                            AbstractC16240gi[] abstractC16240giArr = this.A05;
                            int length = abstractC16240giArr.length;
                            if (i >= length) {
                                c = zA02 ? (char) 1 : (char) 4;
                            } else if (!zA02) {
                                zA02 = abstractC16240giArr[i].A02(context, bArr);
                                i++;
                            }
                        }
                        C0CT.A00(2147483648L, 1137680634);
                        if ((c & 1) == 0) {
                            A00(this);
                        }
                    } catch (Throwable th) {
                        C0CT.A00(2147483648L, 506857262);
                        A00(this);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c0eo.A01(str);
                    throw th2;
                }
            } catch (Throwable th3) {
                C0CT.A00(2147483648L, -702398667);
                throw th3;
            }
        } catch (IOException | InterruptedException e2) {
            throw AnonymousClass001.A0U(e2);
        }
    }

    public static void A01(File file) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                A01(file2);
            }
        }
        if (!file.delete() && file.exists()) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "could not delete: ", AnonymousClass001.A0k()));
        }
    }
}
