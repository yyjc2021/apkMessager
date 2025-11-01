package com.facebook.common.dextricks;

import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import p000X.AbstractC10760Rg;
import p000X.C0IV;

/* loaded from: classes.dex */
public final class DexManifest {
    public static final String DEX_EXT = ".dex";
    public static final String ODEX_EXT = ".odex";
    public final Dex[] dexes;

    /* renamed from: id */
    public final String f3512id;
    public final boolean isArtMainStore;
    public final boolean isExoPackage;
    public final boolean locators;
    public final String[] requires;
    public final boolean rootRelative;
    public final C0IV superpackExtension;
    public final int superpackFiles;

    public final class Dex {
        public final String assetName;
        public final String canaryClass;
        public final String hash;

        public String makeDexName() {
            return DexManifest.makeCompileUnitNameFromHashAndExtension(this.hash, DexManifest.DEX_EXT);
        }

        public String makeOdexName() {
            return DexManifest.makeCompileUnitNameFromHashAndExtension(this.hash, DexManifest.ODEX_EXT);
        }

        public String toString() {
            return String.format("<Dex assetName:[%s]>", this.assetName);
        }

        public Dex(String str, String str2, String str3) {
            this.assetName = str;
            this.hash = str2;
            this.canaryClass = str3;
        }
    }

    @NeverInline
    private boolean isUncompressedDex() {
        Dex[] dexArr = this.dexes;
        if (dexArr.length != 0) {
            return dexArr[0].assetName.endsWith(DEX_EXT);
        }
        return false;
    }

    public static String makeCompileUnitNameFromHashAndExtension(String str, String str2) {
        if (!str2.startsWith(".")) {
            str2 = AbstractC10760Rg.A0Z(".", str2);
        }
        return AbstractC10760Rg.A0k("prog-", str, str2);
    }

    public static String makeDexNameFromHash(String str) {
        return makeCompileUnitNameFromHashAndExtension(str, DEX_EXT);
    }

    public static String makeOdexNameFromHash(String str) {
        return makeCompileUnitNameFromHashAndExtension(str, ODEX_EXT);
    }

    private void preloadDexClass() {
        Mlog.m61w("Preloading class %s", Dex.class.getName());
    }

    public boolean canLoadCanaryClass() throws ClassNotFoundException {
        if (this.isArtMainStore) {
            Mlog.m61w("Art main store, not checking canary class", new Object[0]);
            return true;
        }
        Dex[] dexArr = this.dexes;
        if (dexArr.length == 0) {
            return false;
        }
        try {
            Class.forName(dexArr[0].canaryClass);
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }

    public boolean isArtMainStore() {
        return this.isArtMainStore;
    }

    public boolean isUncompressedExo() {
        return this.isExoPackage && isUncompressedDex();
    }

    @NeverInline
    public void verifyCanaryClasses() throws ClassNotFoundException {
        int i = 0;
        if (this.isArtMainStore) {
            Mlog.m61w("Art main store, not verifying canary class", new Object[0]);
            return;
        }
        while (true) {
            Dex[] dexArr = this.dexes;
            if (i >= dexArr.length) {
                return;
            }
            Class.forName(dexArr[i].canaryClass);
            i++;
        }
    }

    public DexManifest(InputStream inputStream, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        preloadDexClass();
        this.isExoPackage = z;
        ArrayList arrayList = new ArrayList();
        C0IV c0iv = C0IV.NONE;
        String str = DexStoreUtils.MAIN_DEX_STORE_ID;
        ArrayList arrayList2 = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        boolean z2 = false;
        boolean z3 = false;
        int i = 0;
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    this.rootRelative = z2;
                    this.locators = z3;
                    this.superpackFiles = i;
                    this.superpackExtension = c0iv;
                    this.f3512id = str;
                    this.requires = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                    this.dexes = (Dex[]) arrayList.toArray(new Dex[arrayList.size()]);
                    this.isArtMainStore = false;
                    return;
                }
                if (line.length() != 0) {
                    if (line.equals(".root_relative")) {
                        z2 = true;
                    } else if (line.equals(".locators")) {
                        z3 = true;
                    } else if (line.startsWith(".superpack_files")) {
                        i = Integer.parseInt(line.split(" ")[1]);
                    } else if (line.startsWith(".superpack_extension")) {
                        String str2 = line.split(" ")[1];
                        if (!str2.isEmpty()) {
                            if (str2.equalsIgnoreCase("xz")) {
                                c0iv = C0IV.XZ;
                            } else if (str2.equalsIgnoreCase("zst") || str2.equalsIgnoreCase("zstd")) {
                                c0iv = C0IV.ZST;
                            } else if (str2.equalsIgnoreCase("spo")) {
                                c0iv = C0IV.OB;
                            }
                        }
                        c0iv = c0iv;
                    } else if (line.startsWith(".id")) {
                        str = line.split(" ")[1];
                    } else if (line.startsWith(".requires")) {
                        arrayList2.add(line.split(" ")[1]);
                    } else if (line.startsWith(".")) {
                        Mlog.m61w("ignoring dex metadata pragma [%s]", line);
                    } else {
                        String[] strArrSplit = line.split(" ");
                        arrayList.add(new Dex(strArrSplit[0], strArrSplit[1], strArrSplit[2]));
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
    }

    public static DexManifest loadManifestFrom(ResProvider resProvider, String str, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        InputStream inputStreamOpen = resProvider.open(str);
        try {
            DexManifest dexManifest = new DexManifest(inputStreamOpen, resProvider.isExoResProvider());
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            if (z && dexManifest.rootRelative) {
                resProvider.markRootRelative();
            }
            return dexManifest;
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

    @NeverInline
    public DexManifest(boolean z) {
        this.dexes = new Dex[0];
        this.rootRelative = false;
        this.locators = false;
        this.superpackFiles = 0;
        this.superpackExtension = C0IV.NONE;
        this.f3512id = DexStoreUtils.MAIN_DEX_STORE_ID;
        this.requires = new String[0];
        this.isArtMainStore = true;
        this.isExoPackage = z;
    }
}
