package p000X;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Stack;

/* renamed from: X.12w */
/* loaded from: classes.dex */
public abstract class AbstractC258612w extends AnonymousClass144 {
    public String[] A00;
    public final Context A01;

    public abstract AbstractC263114q A0A();

    public static void A00(File file, byte b, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } finally {
            }
        } catch (SyncFailedException e) {
            Log.w("fb-UnpackingSoSource", "state file sync failed", e);
        }
    }

    @Override // p000X.C15G
    public String[] A03() {
        String[] strArr = this.A00;
        return strArr == null ? AbstractC19500oA.A03() : strArr;
    }

    @Override // p000X.C15G
    public void A08(int i) throws IOException {
        File file = super.A01;
        if (!file.mkdirs() && !file.isDirectory()) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "cannot mkdir: ", AnonymousClass001.A0k()));
        }
        if (!file.canWrite() && !file.setWritable(true)) {
            throw AbstractC10760Rg.A02("error adding ", file.getCanonicalPath(), " write permission");
        }
        try {
            try {
                C23720vn c23720vnA00 = AbstractC19130nY.A00(file, AnonymousClass001.A0F(file, "dso_lock"));
                try {
                    if (!file.canWrite() && !file.setWritable(true)) {
                        throw AbstractC10760Rg.A02("error adding ", file.getCanonicalPath(), " write permission");
                    }
                    if (!A0B(c23720vnA00, i)) {
                        c23720vnA00.close();
                    }
                    if (file.canWrite() && !file.setWritable(false)) {
                        throw AbstractC10760Rg.A02("error removing ", file.getCanonicalPath(), " write permission");
                    }
                } catch (Throwable th) {
                    c23720vnA00.close();
                    throw th;
                }
            } catch (Throwable th2) {
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x006d A[Catch: IOException -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x007b, blocks: (B:80:0x0020, B:86:0x0042, B:103:0x006d, B:108:0x007a, B:107:0x0077, B:81:0x0025, B:83:0x002f, B:85:0x003c, B:105:0x0072), top: B:148:0x0020, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0061  */
    /* JADX WARN: Type inference failed for: r1v12, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.RandomAccessFile] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0B(final C23720vn c23720vn, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ?? r1;
        byte b;
        File file = super.A01;
        final File fileA0F = AnonymousClass001.A0F(file, "dso_state");
        byte[] bArrA0C = A0C();
        if (!AnonymousClass001.A1N(i & 2)) {
            try {
                ?? randomAccessFile = new RandomAccessFile(AnonymousClass001.A0F(file, "dso_deps"), "rw");
                try {
                    if (randomAccessFile.length() != 0) {
                        int length = (int) randomAccessFile.length();
                        r1 = new byte[length];
                        if (randomAccessFile.read(r1) != length) {
                            randomAccessFile.close();
                        } else if (!(!Arrays.equals((byte[]) r1, bArrA0C))) {
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(fileA0F, "rw");
                            try {
                                try {
                                    if (randomAccessFile2.length() == 1) {
                                        try {
                                            b = randomAccessFile2.readByte();
                                        } catch (IOException e) {
                                            e.getMessage();
                                        }
                                        if (b != 1) {
                                            b = 0;
                                        }
                                        if (b == 1) {
                                            return false;
                                        }
                                    }
                                } catch (Throwable th) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(r1, th);
                                    throw r1;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } finally {
                }
            } catch (IOException e2) {
                Log.w("fb-UnpackingSoSource", "failed to compare whether deps changed", e2);
            }
        }
        final boolean zA1O = AnonymousClass001.A1O(i & 4);
        A00(fileA0F, (byte) 0, zA1O);
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0mo
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                return (str.equals("dso_state") || str.equals("dso_lock") || str.equals("dso_deps")) ? false : true;
            }
        });
        if (fileArrListFiles == null) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "unable to list directory ", AnonymousClass001.A0k()));
        }
        int length2 = fileArrListFiles.length;
        r1 = 0;
        while (r1 < length2) {
            AbstractC19130nY.A03(fileArrListFiles[r1]);
            r1++;
        }
        AbstractC263114q abstractC263114qA0A = A0A();
        try {
            abstractC263114qA0A.A00(file);
            abstractC263114qA0A.close();
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(AnonymousClass001.A0F(file, "dso_deps"), "rw");
            try {
                randomAccessFile3.write(bArrA0C);
                randomAccessFile3.setLength(randomAccessFile3.getFilePointer());
                randomAccessFile3.close();
                Runnable runnable = new Runnable() { // from class: X.0mh
                    public static final String __redex_internal_original_name = "UnpackingSoSource$2";

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            try {
                                boolean z = zA1O;
                                if (z) {
                                    File file2 = ((AnonymousClass144) this).A01;
                                    Stack stack = new Stack();
                                    stack.push(file2);
                                    while (!stack.isEmpty()) {
                                        File file3 = (File) stack.pop();
                                        if (file3.isDirectory()) {
                                            File[] fileArrListFiles2 = file3.listFiles();
                                            if (fileArrListFiles2 == null) {
                                                throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file3, "cannot list directory ", AnonymousClass001.A0k()));
                                            }
                                            for (File file4 : fileArrListFiles2) {
                                                stack.push(file4);
                                            }
                                        } else if (file3.getPath().endsWith("_lock")) {
                                            continue;
                                        } else {
                                            try {
                                                RandomAccessFile randomAccessFile4 = new RandomAccessFile(file3, "r");
                                                try {
                                                    randomAccessFile4.getFD().sync();
                                                    randomAccessFile4.close();
                                                } catch (Throwable th3) {
                                                    try {
                                                        randomAccessFile4.close();
                                                    } catch (Throwable th4) {
                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                                    }
                                                    throw th3;
                                                }
                                            } catch (IOException e3) {
                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                sbA0k.append("Syncing failed for ");
                                                sbA0k.append(file3);
                                                sbA0k.append(": ");
                                                Log.e("SysUtil", AnonymousClass001.A0e(e3.getMessage(), sbA0k));
                                            }
                                        }
                                    }
                                }
                                AbstractC258612w.A00(fileA0F, (byte) 1, z);
                            } finally {
                                c23720vn.close();
                            }
                        } catch (IOException e4) {
                            throw AnonymousClass001.A0U(e4);
                        }
                    }
                };
                if ((i & 1) != 0) {
                    new Thread(runnable, AbstractC10760Rg.A0Z("SoSync:", file.getName())).start();
                    return true;
                }
                runnable.run();
                return true;
            } finally {
                randomAccessFile3.close();
            }
        } catch (Throwable th3) {
            abstractC263114qA0A.close();
            throw th3;
        }
    }

    public AbstractC258612w(Context context, String str, boolean z) {
        super(AnonymousClass001.A0G(AbstractC10760Rg.A0k(context.getApplicationInfo().dataDir, "/", str)), z ? 1 : 0);
        this.A01 = context;
    }

    public byte[] A0C() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Parcel parcelObtain = Parcel.obtain();
        AbstractC263114q abstractC263114qA0A = A0A();
        try {
            C24190xA[] c24190xAArrA01 = abstractC263114qA0A.A01();
            parcelObtain.writeInt(c24190xAArrA01.length);
            for (C24190xA c24190xA : c24190xAArrA01) {
                parcelObtain.writeString(c24190xA.A01);
                parcelObtain.writeString(c24190xA.A00);
            }
            abstractC263114qA0A.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            try {
                abstractC263114qA0A.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public C24190xA[] A0D() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC263114q abstractC263114qA0A = A0A();
        try {
            C24190xA[] c24190xAArrA01 = abstractC263114qA0A.A01();
            abstractC263114qA0A.close();
            return c24190xAArrA01;
        } catch (Throwable th) {
            try {
                abstractC263114qA0A.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public AbstractC258612w(Context context, File file, boolean z) {
        super(file, z ? 1 : 0);
        this.A01 = context;
    }
}
