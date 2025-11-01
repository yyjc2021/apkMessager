package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import com.facebook.common.dextricks.DexStoreUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09860Na {
    public static C09880Nc A00;
    public static final C0I5 A01 = new C0I5();
    public static final Object A02 = new Object();

    /* JADX WARN: Can't wrap try/catch for region: R(11:(4:115|9|(1:11)|28)|12|116|13|117|14|(1:16)|17|25|(1:27)(14:30|(13:32|(0)|35|(15:37|(0)|113|40|(1:42)(1:44)|43|45|(5:112|47|101|48|49)(1:56)|57|(1:(1:65)(1:(1:67)(1:(1:69))))(2:63|70)|(1:74)|(1:81)|82|(5:111|86|105|87|88)|94)|39|113|40|(0)(0)|43|45|(0)(0)|57|(6:59|(0)(0)|(1:74)|(3:76|79|81)|82|(7:84|111|86|105|87|88|94)(0))(0))|34|35|(0)|39|113|40|(0)(0)|43|45|(0)(0)|57|(0)(0))|28) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f A[Catch: NameNotFoundException -> 0x017e, all -> 0x018d, TryCatch #7 {NameNotFoundException -> 0x017e, blocks: (B:40:0x0093, B:42:0x009f, B:43:0x00a3, B:44:0x00a6), top: B:113:0x0093, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6 A[Catch: NameNotFoundException -> 0x017e, all -> 0x018d, TRY_LEAVE, TryCatch #7 {NameNotFoundException -> 0x017e, blocks: (B:40:0x0093, B:42:0x009f, B:43:0x00a3, B:44:0x00a6), top: B:113:0x0093, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff A[Catch: all -> 0x018d, TryCatch #8 {, blocks: (B:9:0x000c, B:28:0x004e, B:13:0x0015, B:17:0x002b, B:25:0x003c, B:27:0x0042, B:30:0x0051, B:35:0x0073, B:40:0x0093, B:42:0x009f, B:43:0x00a3, B:45:0x00af, B:47:0x00c0, B:49:0x00df, B:59:0x00ff, B:61:0x0105, B:76:0x0121, B:79:0x0127, B:82:0x012e, B:84:0x013d, B:94:0x0170, B:86:0x0143, B:88:0x0162, B:93:0x016f, B:92:0x016c, B:54:0x00ec, B:53:0x00e9, B:55:0x00ed, B:44:0x00a6, B:95:0x017e, B:23:0x003a, B:22:0x0037), top: B:115:0x000c, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, boolean z) {
        int i;
        boolean z2;
        File file;
        boolean z3;
        File file2;
        C09870Nb c09870Nb;
        C09870Nb c09870Nb2;
        DataOutputStream dataOutputStream;
        int i2;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z || A00 == null) {
            synchronized (A02) {
                try {
                    if (!z) {
                        if (A00 != null) {
                        }
                    }
                    boolean z4 = assetFileDescriptorOpenFd.getLength() > 0;
                    assetFileDescriptorOpenFd.close();
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 == 30) {
                        C09880Nc c09880Nc = new C09880Nc();
                        A00 = c09880Nc;
                        A01.A06(c09880Nc);
                    } else {
                        File file3 = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), DexStoreUtils.BASELINE_PROFILE_NAME);
                        long length = file3.length();
                        try {
                            if (file3.exists()) {
                                z2 = true;
                                if (length <= 0) {
                                }
                                file = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), DexStoreUtils.BASELINE_PROFILE_NAME);
                                long length2 = file.length();
                                if (file.exists()) {
                                    z3 = true;
                                    if (length2 <= 0) {
                                    }
                                    PackageManager packageManager = context.getApplicationContext().getPackageManager();
                                    long j = (i3 >= 33 ? C0P7.A00(context, packageManager) : packageManager.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
                                    file2 = new File(context.getFilesDir(), "profileInstalled");
                                    if (file2.exists()) {
                                        try {
                                            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
                                            try {
                                                c09870Nb = new C09870Nb(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                                                dataInputStream.close();
                                            } catch (Throwable th) {
                                                try {
                                                    dataInputStream.close();
                                                } catch (Throwable th2) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                }
                                                throw th;
                                            }
                                        } catch (IOException unused) {
                                            C09880Nc c09880Nc2 = new C09880Nc();
                                            A00 = c09880Nc2;
                                            A01.A06(c09880Nc2);
                                        }
                                    } else {
                                        c09870Nb = null;
                                    }
                                    if (c09870Nb != null && c09870Nb.A03 == j && (i2 = c09870Nb.A00) != 2) {
                                        i = i2;
                                    } else if (z4) {
                                        i = 327680;
                                    } else if (z2) {
                                        i = 1;
                                    } else if (z3) {
                                        i = 2;
                                    }
                                    if (z && z3 && i != 1) {
                                        i = 2;
                                    }
                                    if (c09870Nb != null && c09870Nb.A00 == 2 && i == 1 && length < c09870Nb.A02) {
                                        i = 3;
                                    }
                                    c09870Nb2 = new C09870Nb(1, i, j, length2);
                                    if (c09870Nb != null || !c09870Nb.equals(c09870Nb2)) {
                                        try {
                                            file2.delete();
                                            dataOutputStream = new DataOutputStream(new FileOutputStream(file2));
                                            try {
                                                dataOutputStream.writeInt(1);
                                                dataOutputStream.writeInt(c09870Nb2.A00);
                                                dataOutputStream.writeLong(c09870Nb2.A03);
                                                dataOutputStream.writeLong(c09870Nb2.A02);
                                                dataOutputStream.close();
                                            } catch (Throwable th3) {
                                                try {
                                                    dataOutputStream.close();
                                                } catch (Throwable th4) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                                }
                                                throw th3;
                                            }
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    C09880Nc c09880Nc3 = new C09880Nc();
                                    A00 = c09880Nc3;
                                    A01.A06(c09880Nc3);
                                }
                                z3 = false;
                                PackageManager packageManager2 = context.getApplicationContext().getPackageManager();
                                long j2 = (i3 >= 33 ? C0P7.A00(context, packageManager2) : packageManager2.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
                                file2 = new File(context.getFilesDir(), "profileInstalled");
                                if (file2.exists()) {
                                }
                                if (c09870Nb != null) {
                                    if (z4) {
                                    }
                                    if (z) {
                                        i = 2;
                                    }
                                    if (c09870Nb != null) {
                                        i = 3;
                                    }
                                    c09870Nb2 = new C09870Nb(1, i, j2, length2);
                                    if (c09870Nb != null) {
                                        file2.delete();
                                        dataOutputStream = new DataOutputStream(new FileOutputStream(file2));
                                        dataOutputStream.writeInt(1);
                                        dataOutputStream.writeInt(c09870Nb2.A00);
                                        dataOutputStream.writeLong(c09870Nb2.A03);
                                        dataOutputStream.writeLong(c09870Nb2.A02);
                                        dataOutputStream.close();
                                        C09880Nc c09880Nc32 = new C09880Nc();
                                        A00 = c09880Nc32;
                                        A01.A06(c09880Nc32);
                                    }
                                }
                            }
                            PackageManager packageManager22 = context.getApplicationContext().getPackageManager();
                            long j22 = (i3 >= 33 ? C0P7.A00(context, packageManager22) : packageManager22.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
                            file2 = new File(context.getFilesDir(), "profileInstalled");
                            if (file2.exists()) {
                            }
                            if (c09870Nb != null) {
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            C09880Nc c09880Nc4 = new C09880Nc();
                            A00 = c09880Nc4;
                            A01.A06(c09880Nc4);
                        }
                        z2 = false;
                        file = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), DexStoreUtils.BASELINE_PROFILE_NAME);
                        long length22 = file.length();
                        if (file.exists()) {
                        }
                        z3 = false;
                    }
                } catch (Throwable th5) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (Throwable th6) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                        }
                    }
                    throw th5;
                }
                i = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
            }
        }
    }
}
