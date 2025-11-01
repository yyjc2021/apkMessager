package p000X;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.dynamite.zzp;
import com.google.android.gms.dynamite.zzq;
import com.google.android.gms.internal.common.zza;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.NPs */
/* loaded from: classes9.dex */
public final class C48737NPs {
    public static int A01 = -1;
    public static zzp A02;
    public static zzq A03;
    public static Boolean A04;
    public static Boolean A05;
    public static String A06;
    public static boolean A07;
    public Context A00;
    public static final ThreadLocal A0B = new ThreadLocal();
    public static final ThreadLocal A0D = new C50282OKd();
    public static final OXE A0C = new C49894O2v();
    public static final OVN A0A = new C49895O2w();
    public static final OVN A09 = new C49896O2x();
    public static final OVN A08 = new C49897O2y();

    public static int A00(Context context, String str) throws NoSuchFieldException, ClassNotFoundException {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass(AbstractC10760Rg.A0k("com.google.android.gms.dynamite.descriptors.", str, ".ModuleDescriptor"));
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (AbstractC94814cG.A01(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", AbstractC10760Rg.A12("Module descriptor id '", String.valueOf(declaredField.get(null)), "' didn't match expected id '", str, "'"));
            return 0;
        } catch (ClassNotFoundException unused) {
            AbstractC44811L6q.A1P("Local module descriptor class for ", str, " not found.", "DynamiteModule");
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:257:0x00c5, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x00c6, code lost:
    
        r1 = new p000X.OKS(r12, "GmsDynamite");
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x00cd, code lost:
    
        r1.setContextClassLoader(null);
        r1.start();
        r11 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x00d5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x00d6, code lost:
    
        r11 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x00d8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x00dc, code lost:
    
        p000X.AbstractC10760Rg.A1F("Failed to enumerate thread/threadgroup ", r0.getMessage(), "DynamiteLoaderV2CL");
     */
    /* JADX WARN: Removed duplicated region for block: B:270:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x00f0 A[Catch: all -> 0x013a, PHI: r11
      0x00f0: PHI (r11v1 java.lang.Thread) = (r11v0 java.lang.Thread), (r11v10 java.lang.Thread) binds: [B:240:0x0073, B:269:0x00ea] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #17 {, blocks: (B:237:0x006c, B:239:0x0070, B:241:0x0075, B:268:0x00e8, B:279:0x0105, B:245:0x0083, B:282:0x010a, B:274:0x00f0), top: B:398:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x010e A[Catch: MLh -> 0x013d, all -> 0x015a, TryCatch #18 {MLh -> 0x013d, blocks: (B:231:0x005b, B:233:0x0063, B:236:0x006b, B:283:0x010b, B:285:0x010e, B:287:0x0114, B:289:0x012b, B:288:0x0122, B:292:0x013c), top: B:399:0x005b, outer: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0148 A[Catch: all -> 0x015a, TRY_LEAVE, TryCatch #19 {, blocks: (B:214:0x002c, B:216:0x0038, B:217:0x003a, B:220:0x003f, B:222:0x0045, B:224:0x004b, B:226:0x004e, B:228:0x0052, B:231:0x005b, B:233:0x0063, B:236:0x006b, B:283:0x010b, B:285:0x010e, B:287:0x0114, B:289:0x012b, B:288:0x0122, B:297:0x0155, B:292:0x013c, B:299:0x0157, B:293:0x013d, B:294:0x0148, B:221:0x0042), top: B:400:0x002c, inners: #18 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(Context context, String str, boolean z) {
        Field declaredField;
        ClassLoader c38e;
        ThreadGroup threadGroup;
        C47866Mpb c47866Mpb;
        Cursor cursor;
        try {
            synchronized (C48737NPs.class) {
                try {
                    Boolean bool = A04;
                    Cursor cursor2 = null;
                    if (bool == null) {
                        try {
                            declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                            AbstractC10760Rg.A1F("Failed to load module via V2: ", e.toString(), "DynamiteModule");
                            bool = Boolean.FALSE;
                        }
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    A07(classLoader);
                                } catch (C46679MLh unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!A08(context)) {
                                    return 0;
                                }
                                if (!A07) {
                                    Boolean bool2 = Boolean.TRUE;
                                    if (bool2.equals(null)) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        try {
                                            int iA02 = A02(context, str, z, true);
                                            String str2 = A06;
                                            if (str2 != null && !str2.isEmpty()) {
                                                synchronized (MO5.class) {
                                                    c38e = MO5.A00;
                                                    if (c38e == null) {
                                                        Thread thread = MO5.A01;
                                                        c38e = null;
                                                        if (thread != null) {
                                                            synchronized (thread) {
                                                                try {
                                                                    try {
                                                                        c38e = MO5.A01.getContextClassLoader();
                                                                    } catch (SecurityException e2) {
                                                                        AbstractC10760Rg.A1F("Failed to get thread context classloader ", e2.getMessage(), "DynamiteLoaderV2CL");
                                                                    }
                                                                } catch (Throwable th) {
                                                                    throw th;
                                                                }
                                                            }
                                                            MO5.A00 = c38e;
                                                        } else {
                                                            ThreadGroup threadGroup2 = AbstractC36437HSs.A15().getThreadGroup();
                                                            if (threadGroup2 == null) {
                                                                thread = null;
                                                            } else {
                                                                synchronized (Void.class) {
                                                                    try {
                                                                        try {
                                                                            int iActiveGroupCount = threadGroup2.activeGroupCount();
                                                                            ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                                                            threadGroup2.enumerate(threadGroupArr);
                                                                            int i = 0;
                                                                            int i2 = 0;
                                                                            while (true) {
                                                                                if (i2 >= iActiveGroupCount) {
                                                                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                                                                    break;
                                                                                }
                                                                                threadGroup = threadGroupArr[i2];
                                                                                if ("dynamiteLoader".equals(threadGroup.getName())) {
                                                                                    break;
                                                                                }
                                                                                i2++;
                                                                            }
                                                                            int iActiveCount = threadGroup.activeCount();
                                                                            Thread[] threadArr = new Thread[iActiveCount];
                                                                            threadGroup.enumerate(threadArr);
                                                                            while (true) {
                                                                                if (i >= iActiveCount) {
                                                                                    break;
                                                                                }
                                                                                thread = threadArr[i];
                                                                                if ("GmsDynamite".equals(thread.getName())) {
                                                                                    break;
                                                                                }
                                                                                i++;
                                                                            }
                                                                        } finally {
                                                                        }
                                                                    } catch (SecurityException e3) {
                                                                        e = e3;
                                                                        thread = null;
                                                                    }
                                                                }
                                                            }
                                                            MO5.A01 = thread;
                                                            if (thread != null) {
                                                            }
                                                            MO5.A00 = c38e;
                                                        }
                                                    }
                                                }
                                                if (c38e == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        String str3 = A06;
                                                        C1ZW.A02(str3);
                                                        c38e = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    } else {
                                                        String str4 = A06;
                                                        C1ZW.A02(str4);
                                                        c38e = new C38E(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                A07(c38e);
                                                declaredField.set(null, c38e);
                                                A04 = bool2;
                                            }
                                            return iA02;
                                        } catch (C46679MLh unused2) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        }
                                    }
                                }
                            }
                            A04 = bool;
                        }
                    }
                    if (bool.booleanValue()) {
                        try {
                            return A02(context, str, z, false);
                        } catch (C46679MLh e4) {
                            AbstractC10760Rg.A1F("Failed to retrieve remote module version: ", e4.getMessage(), "DynamiteModule");
                            return 0;
                        }
                    }
                    zzp zzpVarA06 = A06(context);
                    if (zzpVarA06 != null) {
                        try {
                            int iA03 = C0DX.A03(1312648264);
                            Parcel parcelA01 = zzpVarA06.A01(zzpVarA06.A00(), 6);
                            int i3 = parcelA01.readInt();
                            parcelA01.recycle();
                            C0DX.A09(772962615, iA03);
                            if (i3 < 3) {
                                if (i3 == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                    ObjectWrapper objectWrapper = new ObjectWrapper(context);
                                    int iA032 = C0DX.A03(2098954954);
                                    Parcel parcelA012 = zzpVarA06.A01(A03(objectWrapper, zzpVarA06, str, z ? 1 : 0), 5);
                                    int i4 = parcelA012.readInt();
                                    parcelA012.recycle();
                                    C0DX.A09(840151886, iA032);
                                    return i4;
                                }
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                ObjectWrapper objectWrapper2 = new ObjectWrapper(context);
                                int iA033 = C0DX.A03(1434946691);
                                Parcel parcelA013 = zzpVarA06.A01(A03(objectWrapper2, zzpVarA06, str, z ? 1 : 0), 3);
                                int i5 = parcelA013.readInt();
                                parcelA013.recycle();
                                C0DX.A09(1983037249, iA033);
                                return i5;
                            }
                            ThreadLocal threadLocal = A0B;
                            C47866Mpb c47866Mpb2 = (C47866Mpb) threadLocal.get();
                            if (c47866Mpb2 != null && (cursor = c47866Mpb2.A00) != null) {
                                return cursor.getInt(0);
                            }
                            ObjectWrapper objectWrapper3 = new ObjectWrapper(context);
                            long jLongValue = ((Long) A0D.get()).longValue();
                            int iA034 = C0DX.A03(-1520078713);
                            Parcel parcelA03 = A03(objectWrapper3, zzpVarA06, str, z ? 1 : 0);
                            parcelA03.writeLong(jLongValue);
                            IObjectWrapper iObjectWrapperA04 = A04(parcelA03, zzpVarA06, 7);
                            C0DX.A09(-280598805, iA034);
                            Cursor cursor3 = (Cursor) ObjectWrapper.A00(iObjectWrapperA04);
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        int i6 = cursor3.getInt(0);
                                        if (i6 <= 0 || (c47866Mpb = (C47866Mpb) threadLocal.get()) == null || c47866Mpb.A00 != null) {
                                            cursor3.close();
                                            return i6;
                                        }
                                        c47866Mpb.A00 = cursor3;
                                        return i6;
                                    }
                                } catch (RemoteException e5) {
                                    e = e5;
                                    cursor2 = cursor3;
                                    AbstractC10760Rg.A1F("Failed to retrieve remote module version: ", e.getMessage(), "DynamiteModule");
                                    if (cursor2 != null) {
                                        cursor2.close();
                                        return 0;
                                    }
                                    return 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                        throw th;
                                    }
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 != null) {
                                cursor3.close();
                                return 0;
                            }
                        } catch (RemoteException e6) {
                            e = e6;
                        }
                    }
                    return 0;
                } finally {
                }
            }
        } catch (Throwable th3) {
            try {
                C1ZW.A02(context);
                throw th3;
            } catch (Exception e7) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e7);
                throw th3;
            }
        }
    }

    public static int A02(Context context, String str, boolean z, boolean z2) throws C46679MLh {
        try {
            Uri uriA0A = AbstractC22356AkH.A0A(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str), "requestStartUptime", String.valueOf(((Long) A0D.get()).longValue()));
            ContentProviderClient contentProviderClientA00 = C09J.A00(context.getContentResolver(), uriA0A, 954303518);
            boolean z3 = false;
            if (contentProviderClientA00 != null) {
                try {
                    Cursor cursorQuery = contentProviderClientA00.query(uriA0A, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            int count = cursorQuery.getCount();
                            int columnCount = cursorQuery.getColumnCount();
                            MatrixCursor matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                            for (int i = 0; i < count; i++) {
                                if (!cursorQuery.moveToPosition(i)) {
                                    throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                }
                                Object[] objArr = new Object[columnCount];
                                for (int i2 = 0; i2 < columnCount; i2++) {
                                    int type = cursorQuery.getType(i2);
                                    if (type == 0) {
                                        objArr[i2] = null;
                                    } else if (type == 1) {
                                        objArr[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                    } else if (type == 2) {
                                        objArr[i2] = Double.valueOf(cursorQuery.getDouble(i2));
                                    } else if (type == 3) {
                                        objArr[i2] = cursorQuery.getString(i2);
                                    } else {
                                        if (type != 4) {
                                            throw new RemoteException("Unknown column type");
                                        }
                                        objArr[i2] = cursorQuery.getBlob(i2);
                                    }
                                }
                                matrixCursor.addRow(objArr);
                            }
                            cursorQuery.close();
                            contentProviderClientA00.release();
                            try {
                                try {
                                    if (matrixCursor.moveToFirst()) {
                                        int i3 = matrixCursor.getInt(0);
                                        if (i3 > 0) {
                                            synchronized (C48737NPs.class) {
                                                try {
                                                    A06 = matrixCursor.getString(2);
                                                    int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                                    if (columnIndex >= 0) {
                                                        A01 = matrixCursor.getInt(columnIndex);
                                                    }
                                                    int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                                    if (columnIndex2 >= 0) {
                                                        boolean z4 = matrixCursor.getInt(columnIndex2) != 0;
                                                        A07 = z4;
                                                        z3 = z4;
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            C47866Mpb c47866Mpb = (C47866Mpb) A0B.get();
                                            if (c47866Mpb != null && c47866Mpb.A00 == null) {
                                                c47866Mpb.A00 = matrixCursor;
                                                matrixCursor = null;
                                            }
                                        }
                                        if (z2 && z3) {
                                            throw new C46679MLh("forcing fallback to container DynamiteLoader impl");
                                        }
                                        return i3;
                                    }
                                } finally {
                                    if (matrixCursor != null) {
                                        matrixCursor.close();
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                if (e instanceof C46679MLh) {
                                    throw e;
                                }
                                throw new C46679MLh(AbstractC10760Rg.A0Z("V2 version check failed: ", e.getMessage()), e);
                            }
                        } finally {
                        }
                    }
                } catch (RemoteException unused) {
                } catch (Throwable th2) {
                    contentProviderClientA00.release();
                    throw th2;
                }
                contentProviderClientA00.release();
            }
            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
            throw new C46679MLh("Failed to connect to dynamite module ContentResolver.");
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static Parcel A03(IInterface iInterface, zza zzaVar, String str, int i) {
        Parcel parcelA00 = zzaVar.A00();
        parcelA00.writeStrongBinder(iInterface.asBinder());
        parcelA00.writeString(str);
        parcelA00.writeInt(i);
        return parcelA00;
    }

    public static IObjectWrapper A04(Parcel parcel, zza zzaVar, int i) {
        Parcel parcelA01 = zzaVar.A01(parcel, i);
        IObjectWrapper iObjectWrapperA01 = IObjectWrapper.Stub.A01(parcelA01.readStrongBinder());
        parcelA01.recycle();
        return iObjectWrapperA01;
    }

    public static C48737NPs A05(Context context, OVN ovn, String str) throws C46679MLh {
        C48737NPs c48737NPs;
        Boolean bool;
        int iA03;
        IObjectWrapper iObjectWrapperA04;
        int i;
        Context context2;
        zzq zzqVar;
        boolean zA1U;
        int iA032;
        IObjectWrapper iObjectWrapperA042;
        int i2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new C46679MLh("null application Context");
        }
        ThreadLocal threadLocal = A0B;
        Object obj = threadLocal.get();
        C47866Mpb c47866Mpb = new C47866Mpb();
        threadLocal.set(c47866Mpb);
        ThreadLocal threadLocal2 = A0D;
        Number number = (Number) threadLocal2.get();
        long jLongValue = number.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            C48067Mt1 c48067Mt1Cui = ovn.Cui(context, A0C, str);
            int i3 = c48067Mt1Cui.A00;
            int i4 = c48067Mt1Cui.A01;
            int i5 = c48067Mt1Cui.A02;
            if (i5 != 0) {
                if (i5 != -1) {
                    try {
                        if (i4 != 0) {
                            try {
                                synchronized (C48737NPs.class) {
                                    try {
                                        if (!A08(context)) {
                                            throw new C46679MLh("Remote loading disabled");
                                        }
                                        bool = A04;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (bool == null) {
                                    throw new C46679MLh("Failed to determine which loading route to use.");
                                }
                                if (bool.booleanValue()) {
                                    synchronized (C48737NPs.class) {
                                        try {
                                            zzqVar = A03;
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    if (zzqVar == null) {
                                        throw new C46679MLh("DynamiteLoaderV2 was not cached.");
                                    }
                                    C47866Mpb c47866Mpb2 = (C47866Mpb) threadLocal.get();
                                    if (c47866Mpb2 == null || c47866Mpb2.A00 == null) {
                                        throw new C46679MLh("No result cursor");
                                    }
                                    Context applicationContext2 = context.getApplicationContext();
                                    Cursor cursor = c47866Mpb2.A00;
                                    new ObjectWrapper(null);
                                    synchronized (C48737NPs.class) {
                                        try {
                                            zA1U = C18O.A1U(A01, 2);
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    if (zA1U) {
                                        ObjectWrapper objectWrapper = new ObjectWrapper(applicationContext2);
                                        ObjectWrapper objectWrapper2 = new ObjectWrapper(cursor);
                                        iA032 = C0DX.A03(1884697930);
                                        Parcel parcelA03 = A03(objectWrapper, zzqVar, str, i4);
                                        AbstractC44810L6p.A18(objectWrapper2, parcelA03);
                                        iObjectWrapperA042 = A04(parcelA03, zzqVar, 3);
                                        i2 = -568143024;
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                        ObjectWrapper objectWrapper3 = new ObjectWrapper(applicationContext2);
                                        ObjectWrapper objectWrapper4 = new ObjectWrapper(cursor);
                                        iA032 = C0DX.A03(-365754484);
                                        Parcel parcelA032 = A03(objectWrapper3, zzqVar, str, i4);
                                        AbstractC44810L6p.A18(objectWrapper4, parcelA032);
                                        iObjectWrapperA042 = A04(parcelA032, zzqVar, 2);
                                        i2 = -1367371959;
                                    }
                                    C0DX.A09(i2, iA032);
                                    context2 = (Context) ObjectWrapper.A00(iObjectWrapperA042);
                                    if (context2 == null) {
                                        throw new C46679MLh("Failed to get module context");
                                    }
                                    c48737NPs = new C48737NPs();
                                } else {
                                    zzp zzpVarA06 = A06(context);
                                    if (zzpVarA06 == null) {
                                        throw new C46679MLh("Failed to create IDynamiteLoader.");
                                    }
                                    int iA033 = C0DX.A03(1312648264);
                                    Parcel parcelA01 = zzpVarA06.A01(zzpVarA06.A00(), 6);
                                    int i6 = parcelA01.readInt();
                                    parcelA01.recycle();
                                    C0DX.A09(772962615, iA033);
                                    if (i6 >= 3) {
                                        C47866Mpb c47866Mpb3 = (C47866Mpb) threadLocal.get();
                                        if (c47866Mpb3 == null) {
                                            throw new C46679MLh("No cached result cursor holder");
                                        }
                                        ObjectWrapper objectWrapper5 = new ObjectWrapper(context);
                                        ObjectWrapper objectWrapper6 = new ObjectWrapper(c47866Mpb3.A00);
                                        iA03 = C0DX.A03(-1648549116);
                                        Parcel parcelA033 = A03(objectWrapper5, zzpVarA06, str, i4);
                                        AbstractC44810L6p.A18(objectWrapper6, parcelA033);
                                        iObjectWrapperA04 = A04(parcelA033, zzpVarA06, 8);
                                        i = -1383104596;
                                    } else if (i6 == 2) {
                                        Log.w("DynamiteModule", "IDynamite loader version = 2");
                                        ObjectWrapper objectWrapper7 = new ObjectWrapper(context);
                                        iA03 = C0DX.A03(1739755556);
                                        iObjectWrapperA04 = A04(A03(objectWrapper7, zzpVarA06, str, i4), zzpVarA06, 4);
                                        i = 1119714314;
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                        ObjectWrapper objectWrapper8 = new ObjectWrapper(context);
                                        iA03 = C0DX.A03(-114312800);
                                        iObjectWrapperA04 = A04(A03(objectWrapper8, zzpVarA06, str, i4), zzpVarA06, 2);
                                        i = -2081026664;
                                    }
                                    C0DX.A09(i, iA03);
                                    Object objA00 = ObjectWrapper.A00(iObjectWrapperA04);
                                    if (objA00 == null) {
                                        throw new C46679MLh("Failed to load remote module.");
                                    }
                                    context2 = (Context) objA00;
                                    c48737NPs = new C48737NPs();
                                    C1ZW.A02(context2);
                                }
                                c48737NPs.A00 = context2;
                            } catch (C46679MLh e) {
                                throw e;
                            } catch (RemoteException e2) {
                                throw new C46679MLh("Failed to load remote module.", e2);
                            } catch (Throwable th4) {
                                throw new C46679MLh("Failed to load remote module.", th4);
                            }
                        }
                    } catch (C46679MLh e3) {
                        AbstractC10760Rg.A1F("Failed to load remote module: ", e3.getMessage(), "DynamiteModule");
                        int i7 = c48067Mt1Cui.A00;
                        if (i7 != 0) {
                            C49893O2u c49893O2u = new C49893O2u();
                            c49893O2u.A00 = i7;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (ovn.Cui(context, c49893O2u, str).A02 == -1) {
                                String.valueOf(str);
                                c48737NPs = new C48737NPs();
                            }
                        }
                        throw new C46679MLh("Remote load failed. No local fallback found.", e3);
                    }
                } else if (i3 != 0) {
                    String.valueOf(str);
                    c48737NPs = new C48737NPs();
                    c48737NPs.A00 = applicationContext;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c48737NPs;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("No acceptable module ");
            sbA0k.append(str);
            sbA0k.append(" found. Local version is ");
            sbA0k.append(i3);
            sbA0k.append(" and remote version is ");
            sbA0k.append(i4);
            throw new C46679MLh(AnonymousClass001.A0e(".", sbA0k));
        } finally {
            if (jLongValue == 0) {
                threadLocal2.remove();
            } else {
                threadLocal2.set(number);
            }
            Cursor cursor2 = c47866Mpb.A00;
            if (cursor2 != null) {
                cursor2.close();
            }
            threadLocal.set(obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x002d, code lost:
    
        if (r2 != null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzp A06(Context context) {
        zzp zzpVar;
        synchronized (C48737NPs.class) {
            zzp zzpVar2 = A02;
            if (zzpVar2 == null) {
                zzpVar2 = null;
                try {
                    IBinder iBinder = (IBinder) context.createPackageContext(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                    if (iBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                        if (iInterfaceQueryLocalInterface instanceof zzp) {
                            zzpVar = (zzp) iInterfaceQueryLocalInterface;
                        } else {
                            zzpVar = new zzp("com.google.android.gms.dynamite.IDynamiteLoader", iBinder);
                            C0DX.A09(441337658, C0DX.A03(180477755));
                        }
                        A02 = zzpVar;
                        return zzpVar;
                    }
                } catch (Exception e) {
                    Log.e("DynamiteModule", AbstractC10760Rg.A0Z("Failed to load IDynamiteLoader from GmsCore: ", e.getMessage()));
                }
            }
            return zzpVar2;
        }
    }

    public static void A07(ClassLoader classLoader) throws C46679MLh {
        zzq zzqVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (iInterfaceQueryLocalInterface instanceof zzq) {
                    zzqVar = (zzq) iInterfaceQueryLocalInterface;
                } else {
                    zzqVar = new zzq("com.google.android.gms.dynamite.IDynamiteLoaderV2", iBinder);
                    C0DX.A09(-1627239747, C0DX.A03(52582149));
                }
            }
            A03 = zzqVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new C46679MLh("Failed to instantiate dynamite loader", e);
        }
    }

    public static boolean A08(Context context) {
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(null)) {
            Boolean bool2 = A05;
            if (!bool.equals(bool2)) {
                boolean z = false;
                if (bool2 == null) {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != C4K4.A00() ? 0 : 268435456);
                    if (L7F.A00.A05(context, 10000000) == 0 && providerInfoResolveContentProvider != null && SignInWithGoogleFetchHelper.PROVIDER_PACKAGE.equals(((PackageItemInfo) providerInfoResolveContentProvider).packageName)) {
                        z = true;
                    }
                    A05 = Boolean.valueOf(z);
                    if (z) {
                        ApplicationInfo applicationInfo = ((ComponentInfo) providerInfoResolveContentProvider).applicationInfo;
                        if (applicationInfo != null && (applicationInfo.flags & 129) == 0) {
                            A07 = true;
                        }
                        return z;
                    }
                }
                Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
                return z;
            }
        }
        return true;
    }

    public IBinder A09(String str) throws C46679MLh {
        try {
            return (IBinder) this.A00.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new C46679MLh("Failed to instantiate module class: ".concat(String.valueOf(str)), e);
        }
    }
}
