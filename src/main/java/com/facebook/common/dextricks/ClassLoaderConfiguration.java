package com.facebook.common.dextricks;

import android.os.Build;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC16560id;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class ClassLoaderConfiguration {
    public static final int BASE_DEX_RETRY_WAIT_MS = 500;
    public static final int LOAD_SECONDARY = 4;
    public static final int MAX_LOAD_DEX_RETRY = 3;
    public static final int SUPPORTS_LOCATORS = 2;
    public static final String TAG = "ClassLoaderConfiguration";
    public final ArrayList coldstartDexBaseNames;
    public final int coldstartDexCount;
    public int configFlags;
    public boolean disableVerifier;
    public final ArrayList mDexFiles;

    private void appendColdstartDexBaseName(File file) {
        if (this.coldstartDexBaseNames.size() < this.coldstartDexCount) {
            String name = file.getName();
            String strA0d = AnonymousClass001.A0d(name, name.indexOf(46));
            this.coldstartDexBaseNames.add(strA0d);
            DalvikInternals.addDexBaseNames(strA0d);
        }
    }

    public void addDexFileToClassLoaderPath(BaseDexClassLoader baseDexClassLoader) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.mDexFiles.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(AnonymousClass001.A0G(((DexFile) it.next()).getName()));
        }
        try {
            IOException[] iOExceptionArrThreadSafeAddDexPathSynchronized = OdexSchemeOreo.threadSafeAddDexPathSynchronized(baseDexClassLoader, arrayListA0t);
            if (iOExceptionArrThreadSafeAddDexPathSynchronized != null) {
                AbstractC16560id.A03(TAG, "%d suppressed exceptions were found in BaseDexClassLoader.", Integer.valueOf(iOExceptionArrThreadSafeAddDexPathSynchronized.length));
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    AbstractC16560id.A03(TAG, "Dex file: %s", it2.next());
                }
                for (IOException iOException : iOExceptionArrThreadSafeAddDexPathSynchronized) {
                    Log.w(TAG, AbstractC16560id.A00("Suppressed exception:", new Object[0]), iOException);
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("ClassLoaderConfigurationfail to add dex file to class loader path", e);
        }
    }

    public int getConfigFlags() {
        return this.configFlags;
    }

    public boolean getDisableVerifier() {
        return this.disableVerifier;
    }

    public int getNumberConfiguredDexFiles() {
        return this.mDexFiles.size();
    }

    public ClassLoaderConfiguration(int i, int i2, boolean z) {
        this.mDexFiles = new ArrayList();
        this.coldstartDexBaseNames = new ArrayList();
        this.configFlags = i;
        this.coldstartDexCount = i2;
        this.disableVerifier = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r1 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r8.mDexFiles.add(r1);
        appendColdstartDexBaseName(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        throw p000X.AnonymousClass001.A0H(p000X.AbstractC10760Rg.A0Z("Could not load dex file ", r5));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addDex(File file, File file2, boolean z) throws InterruptedException, IOException {
        DexFile dexFileLoadDex;
        String canonicalPath = file.getCanonicalPath();
        String canonicalPath2 = file2 != null ? file2.getCanonicalPath() : null;
        if (Build.VERSION.SDK_INT >= 33) {
            file.setWritable(false);
        }
        int i = 0;
        while (true) {
            i++;
            try {
                dexFileLoadDex = DexFile.loadDex(file.getCanonicalPath(), canonicalPath2, 0);
            } catch (IOException e) {
                Mlog.m61w("ClassLoaderConfiguration Failed loading dex ( %s )", canonicalPath, e);
                if (!z || 3 < i) {
                    throw e;
                }
            }
            if (z) {
                if (dexFileLoadDex != null) {
                    break;
                }
                if (i > 3) {
                    break;
                }
                if (i > 0) {
                    try {
                        Thread.sleep(i * 500);
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                    }
                }
            }
        }
        throw e;
    }

    public void setConfigFlags(int i) {
        this.configFlags = i;
    }

    public void setDisableVerifier(boolean z) {
        this.disableVerifier = z;
    }

    public ClassLoaderConfiguration(int i, int i2) {
        this.mDexFiles = new ArrayList();
        this.coldstartDexBaseNames = new ArrayList();
        this.configFlags = i;
        this.coldstartDexCount = i2;
        this.disableVerifier = false;
    }

    public void addDex(DexFile dexFile) {
        this.mDexFiles.add(dexFile);
    }

    public void addDex(File file, boolean z) throws InterruptedException, IOException {
        addDex(file, null, z);
    }

    public void addDex(File file, File file2) throws InterruptedException, IOException {
        addDex(file, file2, false);
    }

    public void addDex(File file) throws InterruptedException, IOException {
        addDex(file, false);
    }
}
