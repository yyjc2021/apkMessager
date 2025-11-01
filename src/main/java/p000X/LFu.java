package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import android.os.UserManager;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LFu {
    public static volatile MN3 A08;
    public MX5 A00;
    public Object A01;
    public String A02;
    public volatile int A03;
    public volatile boolean A04;
    public volatile Object A05;
    public static final Object A07 = AnonymousClass001.A0S();
    public static final AtomicInteger A06 = new AtomicInteger();

    private final Object A00() {
        if (this.A04) {
            synchronized (this) {
                if (this.A04) {
                    Object objA03 = A03(this.A01);
                    if (objA03 == null) {
                        throw null;
                    }
                    this.A01 = objA03;
                    this.A04 = false;
                }
            }
        }
        return this.A01;
    }

    public static void A01(final Context context) {
        Context context2;
        if (A08 != null || context == null) {
            return;
        }
        synchronized (A07) {
            if (A08 == null) {
                MN3 mn3 = A08;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (mn3 == null) {
                    A08 = new MBG(context, new O33(new OVP() { // from class: X.O31
                        @Override // p000X.OVP
                        public final Object DNX() {
                            O69 o69;
                            Object obj;
                            O69 o692;
                            O69 o693;
                            Context contextCreateDeviceProtectedStorageContext = context;
                            O69 o694 = C47531Mju.A00;
                            if (o694 != null) {
                                return o694;
                            }
                            synchronized (C47531Mju.class) {
                                O69 o695 = C47531Mju.A00;
                                o69 = o695;
                                if (o695 == null) {
                                    String str = Build.TYPE;
                                    String str2 = Build.TAGS;
                                    if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                                        if (!contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                                        }
                                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                        try {
                                            StrictMode.allowThreadDiskWrites();
                                            try {
                                                File fileA0F = AnonymousClass001.A0F(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                                if (fileA0F.exists()) {
                                                    MBI mbi = new MBI();
                                                    mbi.zza = fileA0F;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    obj = mbi;
                                                } else {
                                                    obj = MBJ.A00;
                                                }
                                            } catch (RuntimeException e) {
                                                Log.e("HermeticFileOverrides", "no data dir", e);
                                                obj = MBJ.A00;
                                            }
                                            if (obj instanceof MBJ) {
                                                o692 = MBJ.A00;
                                            } else {
                                                if (!(obj instanceof MBI)) {
                                                    throw AnonymousClass001.A0P(AnonymousClass000.A00(35));
                                                }
                                                File file = (File) ((MBI) obj).zza;
                                                try {
                                                    BufferedReader bufferedReaderA0y = AbstractC44812L6r.A0y(new FileInputStream(file));
                                                    try {
                                                        C0SJ c0sj = new C0SJ(0);
                                                        HashMap mapA0w = AnonymousClass001.A0w();
                                                        while (true) {
                                                            String line = bufferedReaderA0y.readLine();
                                                            if (line == null) {
                                                                break;
                                                            }
                                                            String[] strArrSplit = line.split(" ", 3);
                                                            if (strArrSplit.length != 3) {
                                                                Log.e("HermeticFileOverrides", AbstractC10760Rg.A0Z("Invalid: ", line));
                                                            } else {
                                                                String str3 = new String(strArrSplit[0]);
                                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                                String strA17 = AbstractC93734aB.A17(strArrSplit[2], mapA0w);
                                                                if (strA17 == null) {
                                                                    String str4 = new String(strArrSplit[2]);
                                                                    strA17 = Uri.decode(str4);
                                                                    if (strA17.length() < 1024 || strA17 == str4) {
                                                                        mapA0w.put(str4, strA17);
                                                                    }
                                                                }
                                                                C0SJ c0sj2 = (C0SJ) c0sj.get(str3);
                                                                if (c0sj2 == null) {
                                                                    c0sj2 = new C0SJ(0);
                                                                    c0sj.put(str3, c0sj2);
                                                                }
                                                                c0sj2.put(strDecode, strA17);
                                                            }
                                                        }
                                                        Log.w("HermeticFileOverrides", AbstractC10760Rg.A0x("Parsed ", file.toString(), " for Android package ", contextCreateDeviceProtectedStorageContext.getPackageName()));
                                                        C46771MPd c46771MPd = new C46771MPd();
                                                        c46771MPd.A00 = c0sj;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        bufferedReaderA0y.close();
                                                        MBI mbi2 = new MBI();
                                                        mbi2.zza = c46771MPd;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        o692 = mbi2;
                                                    } catch (Throwable th) {
                                                        try {
                                                            bufferedReaderA0y.close();
                                                        } catch (Throwable th2) {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                        }
                                                        throw th;
                                                    }
                                                } catch (IOException e2) {
                                                    throw AnonymousClass001.A0U(e2);
                                                }
                                            }
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                            o693 = o692;
                                        } catch (Throwable th3) {
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                            throw th3;
                                        }
                                    } else {
                                        o693 = MBJ.A00;
                                    }
                                    C47531Mju.A00 = o693;
                                    o69 = o693;
                                }
                            }
                            return o69;
                        }
                    }));
                    A06.incrementAndGet();
                } else if (((MBG) mn3).A00 != context) {
                    synchronized (C48692NKt.class) {
                        try {
                            Map map = C48692NKt.A06;
                            Iterator itA0u = C18O.A0u(map);
                            while (itA0u.hasNext()) {
                                C48692NKt c48692NKt = (C48692NKt) itA0u.next();
                                c48692NKt.A00.unregisterContentObserver(c48692NKt.A01);
                            }
                            map.clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    synchronized (AbstractC47533Mjw.class) {
                        try {
                            Map map2 = AbstractC47533Mjw.A00;
                            Iterator itA0u2 = C18O.A0u(map2);
                            if (itA0u2.hasNext()) {
                                itA0u2.next();
                                throw AnonymousClass001.A0R("zzb");
                            }
                            map2.clear();
                        } finally {
                        }
                    }
                    synchronized (NKl.class) {
                        try {
                            NKl nKl = NKl.A02;
                            if (nKl != null && (context2 = nKl.A00) != null && nKl.A01 != null) {
                                context2.getContentResolver().unregisterContentObserver(NKl.A02.A01);
                            }
                            NKl.A02 = null;
                        } finally {
                        }
                    }
                    A08 = new MBG(context, new O33(new OVP() { // from class: X.O31
                        @Override // p000X.OVP
                        public final Object DNX() {
                            O69 o69;
                            Object obj;
                            O69 o692;
                            O69 o693;
                            Context contextCreateDeviceProtectedStorageContext = context;
                            O69 o694 = C47531Mju.A00;
                            if (o694 != null) {
                                return o694;
                            }
                            synchronized (C47531Mju.class) {
                                O69 o695 = C47531Mju.A00;
                                o69 = o695;
                                if (o695 == null) {
                                    String str = Build.TYPE;
                                    String str2 = Build.TAGS;
                                    if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                                        if (!contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                                        }
                                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                        try {
                                            StrictMode.allowThreadDiskWrites();
                                            try {
                                                File fileA0F = AnonymousClass001.A0F(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                                if (fileA0F.exists()) {
                                                    MBI mbi = new MBI();
                                                    mbi.zza = fileA0F;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    obj = mbi;
                                                } else {
                                                    obj = MBJ.A00;
                                                }
                                            } catch (RuntimeException e) {
                                                Log.e("HermeticFileOverrides", "no data dir", e);
                                                obj = MBJ.A00;
                                            }
                                            if (obj instanceof MBJ) {
                                                o692 = MBJ.A00;
                                            } else {
                                                if (!(obj instanceof MBI)) {
                                                    throw AnonymousClass001.A0P(AnonymousClass000.A00(35));
                                                }
                                                File file = (File) ((MBI) obj).zza;
                                                try {
                                                    BufferedReader bufferedReaderA0y = AbstractC44812L6r.A0y(new FileInputStream(file));
                                                    try {
                                                        C0SJ c0sj = new C0SJ(0);
                                                        HashMap mapA0w = AnonymousClass001.A0w();
                                                        while (true) {
                                                            String line = bufferedReaderA0y.readLine();
                                                            if (line == null) {
                                                                break;
                                                            }
                                                            String[] strArrSplit = line.split(" ", 3);
                                                            if (strArrSplit.length != 3) {
                                                                Log.e("HermeticFileOverrides", AbstractC10760Rg.A0Z("Invalid: ", line));
                                                            } else {
                                                                String str3 = new String(strArrSplit[0]);
                                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                                String strA17 = AbstractC93734aB.A17(strArrSplit[2], mapA0w);
                                                                if (strA17 == null) {
                                                                    String str4 = new String(strArrSplit[2]);
                                                                    strA17 = Uri.decode(str4);
                                                                    if (strA17.length() < 1024 || strA17 == str4) {
                                                                        mapA0w.put(str4, strA17);
                                                                    }
                                                                }
                                                                C0SJ c0sj2 = (C0SJ) c0sj.get(str3);
                                                                if (c0sj2 == null) {
                                                                    c0sj2 = new C0SJ(0);
                                                                    c0sj.put(str3, c0sj2);
                                                                }
                                                                c0sj2.put(strDecode, strA17);
                                                            }
                                                        }
                                                        Log.w("HermeticFileOverrides", AbstractC10760Rg.A0x("Parsed ", file.toString(), " for Android package ", contextCreateDeviceProtectedStorageContext.getPackageName()));
                                                        C46771MPd c46771MPd = new C46771MPd();
                                                        c46771MPd.A00 = c0sj;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        bufferedReaderA0y.close();
                                                        MBI mbi2 = new MBI();
                                                        mbi2.zza = c46771MPd;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        o692 = mbi2;
                                                    } catch (Throwable th2) {
                                                        try {
                                                            bufferedReaderA0y.close();
                                                        } catch (Throwable th22) {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th22);
                                                        }
                                                        throw th2;
                                                    }
                                                } catch (IOException e2) {
                                                    throw AnonymousClass001.A0U(e2);
                                                }
                                            }
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                            o693 = o692;
                                        } catch (Throwable th3) {
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                            throw th3;
                                        }
                                    } else {
                                        o693 = MBJ.A00;
                                    }
                                    C47531Mju.A00 = o693;
                                    o69 = o693;
                                }
                            }
                            return o69;
                        }
                    }));
                    A06.incrementAndGet();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:284:0x013a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x013e, code lost:
    
        p000X.C47596Ml0.A00 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0140, code lost:
    
        p000X.C47596Ml0.A01 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:197:0x002b A[PHI: r6
      0x002b: PHI (r6v1 X.O69) = (r6v0 X.O69), (r6v4 X.O69) binds: [B:190:0x0014, B:195:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0176 A[Catch: all -> 0x01af, TryCatch #6 {, blocks: (B:187:0x000b, B:189:0x000f, B:191:0x0016, B:198:0x002d, B:200:0x0031, B:202:0x0041, B:204:0x004f, B:207:0x005f, B:209:0x0065, B:211:0x006f, B:212:0x0075, B:225:0x0092, B:227:0x0098, B:228:0x009a, B:324:0x01a4, B:251:0x00d8, B:252:0x00dc, B:254:0x00e2, B:257:0x00ea, B:259:0x00ee, B:261:0x00f8, B:264:0x00fe, B:297:0x014d, B:308:0x0176, B:298:0x0152, B:300:0x015a, B:302:0x015f, B:303:0x0162, B:305:0x0164, B:312:0x017f, B:313:0x0183, B:325:0x01a5, B:320:0x018f, B:326:0x01a9, B:321:0x0194, B:323:0x01a0, B:322:0x0195, B:327:0x01ad), top: B:344:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x011c A[EXC_TOP_SPLITTER, PHI: r1
      0x011c: PHI (r1v13 android.os.UserManager) = (r1v12 android.os.UserManager), (r1v18 android.os.UserManager) binds: [B:273:0x010c, B:275:0x0118] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02() {
        String str;
        C48692NKt c48692NKt;
        String strA01;
        boolean z;
        long jClearCallingIdentity;
        boolean z2;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads;
        C0SJ c0sj;
        int i = A06.get();
        if (this.A03 < i) {
            synchronized (this) {
                if (this.A03 < i) {
                    MN3 mn3 = A08;
                    O69 o69 = MBJ.A00;
                    Object objA03 = null;
                    if (mn3 != null) {
                        o69 = (O69) ((MBG) mn3).A01.DNX();
                        if (!(!(o69 instanceof MBJ))) {
                            str = null;
                        } else {
                            if (!(o69 instanceof MBI)) {
                                throw AnonymousClass001.A0P(AnonymousClass000.A00(35));
                            }
                            C46771MPd c46771MPd = (C46771MPd) ((MBI) o69).zza;
                            Uri uri = this.A00.A00;
                            String str2 = this.A02;
                            str = null;
                            if (uri != null && (c0sj = (C0SJ) c46771MPd.A00.get(uri.toString())) != null) {
                                str = (String) c0sj.get("".concat(str2));
                            }
                        }
                        if (mn3 == null) {
                            throw AnonymousClass001.A0P("Must call PhenotypeFlagInitializer.maybeInit() first");
                        }
                        MX5 mx5 = this.A00;
                        Uri uri2 = mx5.A00;
                        if (uri2 == null) {
                            throw null;
                        }
                        Context context = ((MBG) mn3).A00;
                        if (AbstractC48595NBl.A00(context, uri2)) {
                            ContentResolver contentResolver = context.getContentResolver();
                            synchronized (C48692NKt.class) {
                                try {
                                    Map map = C48692NKt.A06;
                                    c48692NKt = (C48692NKt) map.get(uri2);
                                    if (c48692NKt == null) {
                                        try {
                                            C48692NKt c48692NKt2 = new C48692NKt(contentResolver, uri2);
                                            try {
                                                map.put(uri2, c48692NKt2);
                                            } catch (SecurityException unused) {
                                            }
                                            c48692NKt = c48692NKt2;
                                        } catch (SecurityException unused2) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else {
                            c48692NKt = null;
                        }
                        if (c48692NKt != null) {
                            String str3 = this.A02;
                            Map mapEmptyMap = c48692NKt.A05;
                            if (mapEmptyMap == null) {
                                synchronized (c48692NKt.A02) {
                                    try {
                                        mapEmptyMap = c48692NKt.A05;
                                        if (mapEmptyMap == null) {
                                            try {
                                                threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                            } catch (SQLiteException | IllegalStateException | SecurityException e) {
                                                Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e);
                                                mapEmptyMap = Collections.emptyMap();
                                            }
                                            try {
                                                try {
                                                    mapEmptyMap = C48692NKt.A00(c48692NKt);
                                                } catch (SecurityException unused3) {
                                                    jClearCallingIdentity = Binder.clearCallingIdentity();
                                                    try {
                                                        mapEmptyMap = C48692NKt.A00(c48692NKt);
                                                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                                                    } finally {
                                                    }
                                                }
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                                c48692NKt.A05 = mapEmptyMap;
                                            } catch (Throwable th2) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            if (mapEmptyMap == null) {
                                mapEmptyMap = Collections.emptyMap();
                            }
                            String strA0c = AnonymousClass001.A0c(str3, mapEmptyMap);
                            Object objA032 = strA0c != null ? A03(strA0c) : null;
                            if (objA032 == null) {
                                if (!mx5.A01) {
                                    NKl nKlA00 = NKl.A00(context);
                                    String str4 = this.A02;
                                    Context context2 = nKlA00.A00;
                                    if (context2 == null) {
                                        strA01 = null;
                                        if (strA01 != null) {
                                            objA03 = A03(strA01);
                                        }
                                    } else if (C47596Ml0.A01) {
                                        z = false;
                                        if (!z) {
                                        }
                                    } else {
                                        synchronized (C47596Ml0.class) {
                                            try {
                                                if (!C47596Ml0.A01) {
                                                    int i2 = 1;
                                                    while (true) {
                                                        if (i2 > 2) {
                                                            break;
                                                        }
                                                        UserManager userManager = C47596Ml0.A00;
                                                        if (userManager == null) {
                                                            userManager = (UserManager) context2.getSystemService(UserManager.class);
                                                            C47596Ml0.A00 = userManager;
                                                            if (userManager == null) {
                                                                z2 = true;
                                                                break;
                                                            }
                                                            try {
                                                                if (userManager.isUserUnlocked()) {
                                                                    break;
                                                                }
                                                                if (!userManager.isUserRunning(Process.myUserHandle())) {
                                                                }
                                                            } catch (NullPointerException e2) {
                                                                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e2);
                                                                C47596Ml0.A00 = null;
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                    z2 = false;
                                                    z = true;
                                                    if (z2) {
                                                    }
                                                    if (!z) {
                                                        try {
                                                            try {
                                                                strA01 = NKl.A01(nKlA00, str4);
                                                            } catch (IllegalStateException | NullPointerException | SecurityException e3) {
                                                                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str4)), e3);
                                                            }
                                                        } catch (SecurityException unused4) {
                                                            jClearCallingIdentity = Binder.clearCallingIdentity();
                                                            try {
                                                                strA01 = NKl.A01(nKlA00, str4);
                                                                Binder.restoreCallingIdentity(jClearCallingIdentity);
                                                            } finally {
                                                            }
                                                        }
                                                        if (strA01 != null) {
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        z = false;
                                        if (!z) {
                                        }
                                    }
                                }
                                objA032 = objA03 == null ? A00() : objA03;
                            }
                            if (!(o69 instanceof MBJ)) {
                                objA032 = str == null ? A00() : A03(str);
                            }
                            this.A05 = objA032;
                            this.A03 = i;
                        }
                    }
                }
            }
        }
        return this.A05;
    }

    public Object A03(Object obj) {
        boolean z;
        if (obj instanceof Boolean) {
            return obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!C18O.A1V(str, AbstractC47620MlP.A02)) {
                z = C18O.A1V(str, AbstractC47620MlP.A03) ? false : true;
            }
            return Boolean.valueOf(z);
        }
        Log.e("PhenotypeFlag", AbstractC10760Rg.A0x("Invalid boolean value for ", this.A02, ": ", String.valueOf(obj)));
        return null;
    }
}
