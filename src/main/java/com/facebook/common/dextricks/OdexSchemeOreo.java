package com.facebook.common.dextricks;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.OdexScheme;
import com.facebook.common.dextricks.achilles.Achilles;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.dextricks.storer.Storer;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.VMRuntime;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19450o5;
import p000X.AbstractC19630oQ;
import p000X.AnonymousClass001;
import p000X.C0CT;
import p000X.C10340Pf;
import p000X.C18440mF;
import p000X.C18450mG;
import p000X.C21630ry;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC16460iL;

/* loaded from: classes.dex */
public class OdexSchemeOreo extends OdexScheme {
    public static final Set sForceUnpackSet = AnonymousClass001.A0x();
    public static final Map sOurAddedDexElements = AnonymousClass001.A0w();
    public static final Object sPathListLock = AnonymousClass001.A0S();
    public static InterfaceC16460iL sRegisteredClassLoaderCallback;
    public Context mContext;
    public HashMap mDexNameMap;
    public int mNumDexes;
    public LightweightQuickPerformanceLogger mQplCollector;
    public long mStorer;
    public IOException[] mSuppressedExceptions;
    public File mZipFile;

    /* renamed from: com.facebook.common.dextricks.OdexSchemeOreo$1 */
    public class C01001 implements InterfaceC12750aj {
        /* JADX WARN: Removed duplicated region for block: B:32:0x000f  */
        @Override // p000X.InterfaceC12750aj
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String get() {
            Object obj;
            boolean z;
            C18450mG c18450mG = C18450mG.A07;
            if (c18450mG != null) {
                synchronized (c18450mG) {
                    z = c18450mG.A01;
                    obj = c18450mG;
                }
                if (!z) {
                    Object classLoader = OdexSchemeOreo.class.getClassLoader();
                    obj = classLoader;
                    if (classLoader == null) {
                        return "";
                    }
                }
            }
            return obj.toString();
        }
    }

    public final class OreoCompiler extends OdexScheme.Compiler {
        public HashMap mDexNameMap;
        public long mStorer;

        @Override // com.facebook.common.dextricks.OdexScheme.Compiler
        public void compile(InputDex inputDex) {
            C0CT.A01(32L, "OdexSchemeOreo.compile", 180903662);
            try {
                String str = (String) this.mDexNameMap.get(inputDex.dex.hash);
                if (str == null) {
                    throw AnonymousClass001.A0T("Unexpected input dex!");
                }
                Storer.start(this.mStorer, str, 4);
                long j = this.mStorer;
                InputStream dexContents = inputDex.getDexContents();
                byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
                while (true) {
                    int i = dexContents.read(bArr);
                    if (i < 0) {
                        Storer.finish(this.mStorer);
                        C0CT.A00(32L, 54074668);
                        return;
                    }
                    Storer.write(j, bArr, i);
                }
            } catch (Throwable th) {
                C0CT.A00(32L, -2078960940);
                throw th;
            }
        }

        public OreoCompiler(long j, HashMap map) {
            this.mStorer = j;
            this.mDexNameMap = map;
        }
    }

    public OdexSchemeOreo(DexManifest.Dex[] dexArr, File file, Context context, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        super(1, new String[]{file.getName()});
        this.mContext = context;
        this.mZipFile = file;
        this.mQplCollector = lightweightQuickPerformanceLogger;
        this.mDexNameMap = makeNameMap(dexArr);
        this.mNumDexes = dexArr.length;
    }

    public static HashMap makeNameMap(DexManifest.Dex[] dexArr) {
        int length = dexArr.length;
        HashMap map = new HashMap(length);
        int i = 0;
        while (i < length) {
            map.put(dexArr[i].hash, i != 0 ? AbstractC10760Rg.A0i("classes", DexManifest.DEX_EXT, i + 1) : "classes.dex");
            i++;
        }
        return map;
    }

    public void serializeDex2ChecksumMap(File file) throws IOException {
        Object[] objArr;
        String str;
        HashMap mapA0w;
        try {
            ZipFile zipFile = new ZipFile(this.mZipFile);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            mapA0w = AnonymousClass001.A0w();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement != null) {
                    AnonymousClass001.A1E(zipEntryNextElement.getName(), mapA0w, (int) zipEntryNextElement.getCrc());
                }
            }
            zipFile.close();
        } catch (ZipException e) {
            objArr = new Object[]{e};
            str = "Megazip file cannot be opened as a ZipFile, exception %s";
        } catch (IOException e2) {
            objArr = new Object[]{e2};
            str = "Megazip file io failed in serializeDex2ChecksumMap %s";
        }
        if (mapA0w.isEmpty()) {
            str = "dexname2ChecksumMap has nothing";
            objArr = new Object[0];
            Mlog.m61w(str, objArr);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(AbstractC10760Rg.A01(this.mZipFile.getName(), ".checksum", file.getParentFile()));
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(mapA0w);
            objectOutputStream.close();
            fileOutputStream.close();
        } catch (IOException unused) {
            Mlog.m61w("fail to write checksum file ", new Object[0]);
        }
    }

    private String buildPrimaryDexDecoyFilename() {
        return AbstractC10760Rg.A0k("p-", getPrimaryDexIdentifierString(this.mContext), ".zip");
    }

    public static void enableTracingIfNeeded() {
        C18450mG c18450mGA00;
        if (ClassTracingLogger.A01 && (c18450mGA00 = C18450mG.A00()) != null && sRegisteredClassLoaderCallback == null) {
            C18440mF c18440mF = new C18440mF();
            sRegisteredClassLoaderCallback = c18440mF;
            c18450mGA00.A04(c18440mF);
        }
    }

    private File getProfileFileAndInfo(boolean z) throws IOException {
        File parentFile = this.mZipFile.getParentFile();
        if (parentFile == null) {
            return null;
        }
        File profileFile = getProfileFile(parentFile);
        if (profileFile != null && z && Build.VERSION.SDK_INT <= 30) {
            serializeDex2ChecksumMap(profileFile);
        }
        return profileFile;
    }

    public static boolean isUnpackRequested(String str) {
        Set set = sForceUnpackSet;
        if (!set.contains(str)) {
            return false;
        }
        set.remove(str);
        return true;
    }

    private void registerCodeAndProfileBgDexopt() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT == 29) {
            registerCodeAndProfileBgDexoptWithPrimary();
            return;
        }
        BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) OdexSchemeOreo.class.getClassLoader();
        boolean zIsXiaomiDevice = isXiaomiDevice();
        if (zIsXiaomiDevice) {
            Achilles.simulateReportClassLoaderChainR(baseDexClassLoader, this.mContext.getPackageName(), VMRuntime.getRuntime().vmInstructionSet(), this.mContext.getPackageManager(), zIsXiaomiDevice);
        } else {
            Achilles.reportClassLoaderChain(baseDexClassLoader);
        }
    }

    private void registerCodeAndProfileBgDexoptWithPrimary() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) OdexSchemeOreo.class.getClassLoader();
        File fileA0F = AnonymousClass001.A0F(getMainDexStoreLocation(), buildPrimaryDexDecoyFilename());
        if (!fileA0F.exists()) {
            try {
                createDecoy(fileA0F, this.mContext.getApplicationInfo().publicSourceDir);
            } catch (IOException e) {
                Mlog.m62w(e, "Unable to unpack decoy, continuing without!!!!", new Object[0]);
            }
        }
        String strA0k = AbstractC10760Rg.A0k(fileA0F.getAbsolutePath(), File.pathSeparator, this.mZipFile.getAbsolutePath());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(baseDexClassLoader);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        arrayListA0t2.add(strA0k);
        Achilles.simulateReportClassLoaderChainQ(new String[]{this.mZipFile.getAbsolutePath()}, baseDexClassLoader, arrayListA0t, arrayListA0t2, this.mContext.getPackageName(), VMRuntime.getRuntime().vmInstructionSet(), this.mContext.getPackageManager(), isXiaomiDevice());
    }

    public static Object[] removeFromOldElements(Class cls, Object[] objArr, Object obj) {
        int length;
        if (obj != null && objArr != null && (length = objArr.length) != 0) {
            int i = 0;
            int i2 = 0;
            while (obj != objArr[i2]) {
                i2++;
                if (i2 < length) {
                }
            }
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) cls, length - 1);
            int i3 = 0;
            do {
                Object obj2 = objArr[i];
                if (obj != obj2) {
                    objArr2[i3] = obj2;
                    i3++;
                }
                i++;
            } while (i < length);
            return objArr2;
        }
        return objArr;
    }

    public static void requestUnpack(String str) {
        sForceUnpackSet.add(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void setupErrorReportingFields() {
        Object classLoader;
        boolean z;
        C21630ry c21630ry = AbstractC19450o5.A00;
        if (c21630ry != null) {
            c21630ry.A02(AbstractC19630oQ.A84, new InterfaceC12750aj() { // from class: com.facebook.common.dextricks.OdexSchemeOreo.1
                /* JADX WARN: Removed duplicated region for block: B:32:0x000f  */
                @Override // p000X.InterfaceC12750aj
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public String get() {
                    Object obj;
                    boolean z2;
                    C18450mG c18450mG = C18450mG.A07;
                    if (c18450mG != null) {
                        synchronized (c18450mG) {
                            z2 = c18450mG.A01;
                            obj = c18450mG;
                        }
                        if (!z2) {
                            Object classLoader2 = OdexSchemeOreo.class.getClassLoader();
                            obj = classLoader2;
                            if (classLoader2 == null) {
                                return "";
                            }
                        }
                    }
                    return obj.toString();
                }
            });
            C18450mG c18450mG = C18450mG.A07;
            if (c18450mG != null) {
                synchronized (c18450mG) {
                    z = c18450mG.A01;
                    classLoader = c18450mG;
                }
                if (!z) {
                    classLoader = OdexSchemeOreo.class.getClassLoader();
                }
            }
            c21630ry.A01(AbstractC19630oQ.A97, classLoader == null ? "" : classLoader.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static IOException[] threadSafeAddDexPath(BaseDexClassLoader baseDexClassLoader, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, NegativeArraySizeException {
        int length;
        int length2;
        int length3;
        if (Build.VERSION.SDK_INT >= 33) {
            file.setWritable(false);
        }
        Class<?> cls = Class.forName("dalvik.system.DexPathList");
        Class<?> cls2 = Class.forName("dalvik.system.DexPathList$Element");
        Method declaredMethod = cls.getDeclaredMethod("makeDexElements", List.class, File.class, List.class, ClassLoader.class);
        declaredMethod.setAccessible(true);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(file);
        Object[] objArr = (Object[]) declaredMethod.invoke(null, arrayListA0u, null, arrayListA0t, baseDexClassLoader);
        if (objArr == null || (length = objArr.length) != 1) {
            throw AnonymousClass001.A0P("got null or too large array");
        }
        Object objRecordAddedDexElement = recordAddedDexElement(file, objArr[0]);
        Object obj = AnonymousClass001.A0r(BaseDexClassLoader.class, "pathList").get(baseDexClassLoader);
        Field fieldA0r = AnonymousClass001.A0r(cls, "dexElements");
        Object[] objArrRemoveFromOldElements = (Object[]) fieldA0r.get(obj);
        if (objArrRemoveFromOldElements != null && ((objArrRemoveFromOldElements.length <= 0 || (objArrRemoveFromOldElements = removeFromOldElements(cls2, objArrRemoveFromOldElements, objRecordAddedDexElement)) != null) && (length3 = objArrRemoveFromOldElements.length) > 0)) {
            Object objNewInstance = Array.newInstance(cls2, length3 + 1);
            System.arraycopy(objArrRemoveFromOldElements, 0, objNewInstance, 0, length3);
            System.arraycopy(objArr, 0, objNewInstance, length3, length);
            objArr = objNewInstance;
        }
        fieldA0r.set(obj, objArr);
        Field fieldA0r2 = AnonymousClass001.A0r(cls, "dexElementsSuppressedExceptions");
        int size = arrayListA0t.size();
        if (size <= 0) {
            return (IOException[]) fieldA0r2.get(obj);
        }
        IOException[] iOExceptionArr = (IOException[]) arrayListA0t.toArray(new IOException[size]);
        IOException[] iOExceptionArr2 = (IOException[]) fieldA0r2.get(obj);
        if (iOExceptionArr2 != null && (length2 = iOExceptionArr2.length) > 0) {
            IOException[] iOExceptionArr3 = new IOException[length2 + size];
            System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, 0, length2);
            System.arraycopy(iOExceptionArr, 0, iOExceptionArr3, length2, size);
            iOExceptionArr = iOExceptionArr3;
        }
        fieldA0r2.set(obj, iOExceptionArr);
        return iOExceptionArr;
    }

    public static IOException[] threadSafeAddDexPathSynchronized(BaseDexClassLoader baseDexClassLoader, List list) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        IOException[] iOExceptionArr;
        int length;
        int length2;
        if (Build.VERSION.SDK_INT >= 33) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((File) it.next()).setWritable(false);
            }
        }
        Class<?> cls = Class.forName("dalvik.system.DexPathList");
        Class<?> cls2 = Class.forName("dalvik.system.DexPathList$Element");
        Method declaredMethod = cls.getDeclaredMethod("makeDexElements", List.class, File.class, List.class, ClassLoader.class);
        declaredMethod.setAccessible(true);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Object[] objArrFilterDexElements = (Object[]) declaredMethod.invoke(null, list, null, arrayListA0t, baseDexClassLoader);
        if (objArrFilterDexElements == null || objArrFilterDexElements.length != list.size()) {
            throw AnonymousClass001.A0P("got null or wrong size array");
        }
        Object obj = AnonymousClass001.A0r(BaseDexClassLoader.class, "pathList").get(baseDexClassLoader);
        if (obj == null) {
            throw AnonymousClass001.A0P("pathList is null");
        }
        Field fieldA0r = AnonymousClass001.A0r(cls, "dexElements");
        synchronized (sPathListLock) {
            Object[] objArr = (Object[]) fieldA0r.get(obj);
            if (objArr != null) {
                objArrFilterDexElements = filterDexElements(objArr, objArrFilterDexElements);
            }
            int length3 = objArrFilterDexElements.length;
            if (length3 < 1) {
                Mlog.m61w("No new dex elements to add, as they may already be present in the pathlist.", new Object[0]);
                iOExceptionArr = new IOException[0];
            } else {
                if (objArr != null && (length2 = objArr.length) > 0) {
                    Object[] objArr2 = (Object[]) Array.newInstance(cls2, length3 + length2);
                    System.arraycopy(objArr, 0, objArr2, 0, length2);
                    System.arraycopy(objArrFilterDexElements, 0, objArr2, length2, length3);
                    objArrFilterDexElements = objArr2;
                }
                fieldA0r.set(obj, objArrFilterDexElements.clone());
                Field fieldA0r2 = AnonymousClass001.A0r(cls, "dexElementsSuppressedExceptions");
                int size = arrayListA0t.size();
                if (size > 0) {
                    iOExceptionArr = (IOException[]) arrayListA0t.toArray(new IOException[size]);
                    IOException[] iOExceptionArr2 = (IOException[]) fieldA0r2.get(obj);
                    if (iOExceptionArr2 != null && (length = iOExceptionArr2.length) > 0) {
                        IOException[] iOExceptionArr3 = new IOException[length + size];
                        System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, 0, length);
                        System.arraycopy(iOExceptionArr, 0, iOExceptionArr3, length, size);
                        iOExceptionArr = iOExceptionArr3;
                    }
                    fieldA0r2.set(obj, iOExceptionArr);
                } else {
                    iOExceptionArr = (IOException[]) fieldA0r2.get(obj);
                }
            }
        }
        return iOExceptionArr;
    }

    public void finalizeZip() {
        long j = this.mStorer;
        if (j != 0) {
            Storer.cleanup(j);
            this.mStorer = 0L;
        }
    }

    public File getMainDexStoreLocation() {
        try {
            return DexStoreUtils.getMainDexStoreLocation(this.mContext);
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public File getProfileFile(File file) {
        File fileA0F = AnonymousClass001.A0F(file, OdexSchemeArtTurbo.OREO_ODEX_DIR);
        if (!fileA0F.exists() && !fileA0F.mkdir()) {
            C10340Pf.A00("RegisterProf", AnonymousClass001.A0Z(fileA0F, "Failed to mkdir for prof dir: ", AnonymousClass001.A0k()), null);
            return null;
        }
        File fileA01 = AbstractC10760Rg.A01(this.mZipFile.getName(), ".cur.prof", fileA0F);
        try {
            if (fileA01.createNewFile()) {
                Mlog.m61w("Created new profile file: %s", fileA01);
            }
            return fileA01;
        } catch (IOException e) {
            C10340Pf.A00("RegisterProf", "Failed to touch new profile file", e);
            return null;
        }
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public String getSchemeName() {
        return "OdexSchemeOreo";
    }

    public IOException[] getSuppressedExceptions() {
        return this.mSuppressedExceptions;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0064 A[Catch: ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException -> 0x006d, IllegalAccessException -> 0x006f, InvocationTargetException -> 0x0071, NoSuchMethodException -> 0x0073, NoSuchFieldException -> 0x0075, ClassNotFoundException -> 0x0077, all -> 0x0087, TryCatch #4 {all -> 0x0087, blocks: (B:72:0x001c, B:74:0x0023, B:75:0x0026, B:82:0x0043, B:84:0x0047, B:86:0x004c, B:93:0x0060, B:95:0x0064, B:97:0x0069, B:98:0x006c, B:110:0x0078), top: B:124:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0069 A[Catch: ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException -> 0x006d, IllegalAccessException -> 0x006f, InvocationTargetException -> 0x0071, NoSuchMethodException -> 0x0073, NoSuchFieldException -> 0x0075, ClassNotFoundException -> 0x0077, all -> 0x0087, TryCatch #4 {all -> 0x0087, blocks: (B:72:0x001c, B:74:0x0023, B:75:0x0026, B:82:0x0043, B:84:0x0047, B:86:0x004c, B:93:0x0060, B:95:0x0064, B:97:0x0069, B:98:0x006c, B:110:0x0078), top: B:124:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initializeClassLoader() {
        Throwable e;
        Object dexLoadReporter;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        ClassLoader classLoader = OdexSchemeOreo.class.getClassLoader();
        if (classLoader instanceof BaseDexClassLoader) {
            if (!DalvikInternals.toggleBlockDex2Oat(true)) {
                C10340Pf.A00("FBDex101", "Failed to block dex2oat", null);
            }
            try {
                try {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.mQplCollector;
                    if (lightweightQuickPerformanceLogger2 != null) {
                        lightweightQuickPerformanceLogger2.markerStart(8914508);
                    }
                    boolean zIsXiaomiDevice = isXiaomiDevice();
                    if (zIsXiaomiDevice) {
                        try {
                            dexLoadReporter = Achilles.getDexLoadReporter();
                            Achilles.setDexLoadReporter(null);
                        } catch (Throwable th) {
                            th = th;
                            dexLoadReporter = null;
                            lightweightQuickPerformanceLogger = this.mQplCollector;
                            if (lightweightQuickPerformanceLogger != null) {
                                lightweightQuickPerformanceLogger.markerEnd(8914508, (short) 2);
                            }
                            if (zIsXiaomiDevice) {
                                Achilles.setDexLoadReporter(dexLoadReporter);
                            }
                            throw th;
                        }
                    } else {
                        dexLoadReporter = null;
                    }
                    try {
                        this.mSuppressedExceptions = threadSafeAddDexPath((BaseDexClassLoader) classLoader, this.mZipFile);
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.mQplCollector;
                        if (lightweightQuickPerformanceLogger3 != null) {
                            lightweightQuickPerformanceLogger3.markerEnd(8914508, (short) 2);
                        }
                        if (zIsXiaomiDevice) {
                            Achilles.setDexLoadReporter(dexLoadReporter);
                        }
                        if (!DalvikInternals.toggleBlockDex2Oat(false)) {
                            C10340Pf.A00("FBDex101", "Failed to unblock dex2oat", null);
                        }
                        enableTracingIfNeeded();
                        setupErrorReportingFields();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        lightweightQuickPerformanceLogger = this.mQplCollector;
                        if (lightweightQuickPerformanceLogger != null) {
                        }
                        if (zIsXiaomiDevice) {
                        }
                        throw th;
                    }
                } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e2) {
                    e = e2;
                    C10340Pf.A00("FBDex101", "Failed to merge dex elements", e);
                    if (!DalvikInternals.toggleBlockDex2Oat(false)) {
                        C10340Pf.A00("FBDex101", "Failed to unblock dex2oat", null);
                    }
                }
            } finally {
            }
        } else {
            String strA0Z = AbstractC10760Rg.A0Z("Unknown Application ClassLoader: ", classLoader.toString());
            C10340Pf.A00("FBDex101", strA0Z, null);
            e = AnonymousClass001.A0T(strA0Z);
        }
        throw new RuntimeException("[FBDex101] Unknown Application ClassLoader or failed to merge dex, app bound to crash with NoClassDef", e);
    }

    public boolean isXiaomiDevice() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || i > 30) {
            return false;
        }
        return Achilles.existsNotifyDexLoadWithStatus();
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public OdexScheme.Compiler makeCompiler(DexStore dexStore, int i) {
        long jOpen = Storer.open(this.mZipFile.getPath(), 420);
        this.mStorer = jOpen;
        return new OreoCompiler(jOpen, this.mDexNameMap);
    }

    public int markLoadResult(int i, boolean z) {
        int i2 = i | 8;
        if (OreoFileUtils.hasVdexOdex(this.mZipFile)) {
            i2 = i | 512 | Constants.LOAD_RESULT_WITH_VDEX_ODEX;
        }
        File file = this.mZipFile;
        if (z) {
            if (OreoFileUtils.getOdex(file).length() < 4194304) {
                return i2;
            }
        } else if (!OreoFileUtils.getReferenceProfile(file).exists()) {
            return i2;
        }
        return i2 | Constants.LOAD_RESULT_PGO;
    }

    public boolean needsUnpack() {
        if (isUnpackRequested(this.mZipFile.getAbsolutePath()) || !this.mZipFile.exists()) {
            return true;
        }
        if (OreoFileUtils.isTruncated(this.mZipFile)) {
            return !OreoFileUtils.hasVdexOdex(this.mZipFile);
        }
        return false;
    }

    public void requestDexUnpack() {
        requestUnpack(this.mZipFile.getAbsolutePath());
    }

    public static void createDecoy(File file, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long jOpen = Storer.open(file.getPath(), 420);
        Storer.start(jOpen, "classes.dex", 4);
        ZipFile zipFile = new ZipFile(str);
        try {
            InputStream inputStream = zipFile.getInputStream(new ZipEntry("classes.dex"));
            try {
                byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i < 0) {
                        inputStream.close();
                        zipFile.close();
                        Storer.finish(jOpen);
                        Storer.cleanup(jOpen);
                        return;
                    }
                    Storer.write(jOpen, bArr, i);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                zipFile.close();
                throw th;
            } finally {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
            }
        }
    }

    private Object disableReporter() {
        Object dexLoadReporter = Achilles.getDexLoadReporter();
        Achilles.setDexLoadReporter(null);
        return dexLoadReporter;
    }

    public static Object[] filterDexElements(Object[] objArr, Object[] objArr2) {
        int i;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : objArr2) {
            int length = objArr.length;
            while (true) {
                if (i >= length) {
                    arrayListA0t.add(obj);
                    break;
                }
                i = obj.toString().equals(objArr[i].toString()) ? 0 : i + 1;
            }
        }
        return arrayListA0t.toArray();
    }

    public static String getPrimaryDexIdentifierString(Context context) {
        return String.valueOf(DexStore.getApkIdentifier(AnonymousClass001.A0G(context.getApplicationInfo().publicSourceDir), false));
    }

    public static Object recordAddedDexElement(File file, Object obj) {
        return sOurAddedDexElements.put(file.getAbsolutePath(), obj);
    }

    public void addEmptyDex(Context context) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        AssetManager assets = context.getAssets();
        String strA0i = AbstractC10760Rg.A0i("classes", DexManifest.DEX_EXT, this.mNumDexes + 1);
        InputStream inputStreamOpen = assets.open("secondary-program-dex-jars/empty.dex");
        try {
            Storer.start_unaligned(this.mStorer, strA0i, 4);
            long j = this.mStorer;
            byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i < 0) {
                    Storer.finish(this.mStorer);
                    inputStreamOpen.close();
                    return;
                }
                Storer.write(j, bArr, i);
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public void registerCodeAndProfile(boolean z, boolean z2) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        File profileFileAndInfo = getProfileFileAndInfo(z2);
        if (z) {
            registerCodeAndProfileBgDexopt();
            return;
        }
        if (profileFileAndInfo != null) {
            String path = profileFileAndInfo.getPath();
            String[] strArr = {this.mZipFile.getPath()};
            try {
                Method declaredMethod = VMRuntime.class.getDeclaredMethod("registerAppInfo", String.class, String[].class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, path, strArr);
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
                Achilles.registerAppInfo(path, strArr);
            }
        }
    }

    private void enableReporter(Object obj) {
        Achilles.setDexLoadReporter(obj);
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public void configureClassLoader(File file, ClassLoaderConfiguration classLoaderConfiguration) {
    }
}
