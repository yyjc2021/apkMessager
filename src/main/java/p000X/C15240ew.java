package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.DalvikInternals;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import redex.C$StoreFenceHelper;

/* renamed from: X.0ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15240ew {
    public static final Set A00 = AnonymousClass001.A0x();

    public static C15G A00(File file, File file2, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C15G c21900sR;
        ZipFile zipFile = new ZipFile(file2);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement.getName().startsWith(AbstractC10760Rg.A0Z("lib", File.separator)) && zipEntryNextElement.getName().endsWith(".so")) {
                    if (A06(file2)) {
                        c21900sR = new C21900sR();
                    } else {
                        Context context = C20050pB.A03;
                        if (context == null) {
                            throw AnonymousClass001.A0P("SoLoader.init() not yet called");
                        }
                        C15300f2 c15300f2 = new C15300f2(context, file, file2, "^lib/([^/]+)/([^/]+\\.so)$");
                        c15300f2.A00 = str;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c21900sR = c15300f2;
                    }
                    zipFile.close();
                    return c21900sR;
                }
            }
            zipFile.close();
            return null;
        } catch (Throwable th) {
            try {
                zipFile.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public static synchronized C15G A01(File file, File file2, String str) {
        EnumC15200es enumC15200es;
        C15G c15300f2;
        String str2 = File.separator;
        String strA0x = AbstractC10760Rg.A0x("assets", str2, str, str2);
        String strA0Z = AbstractC10760Rg.A0Z(strA0x, "libs.txt");
        ZipFile zipFile = new ZipFile(file2);
        try {
            if (zipFile.getEntry(strA0Z) == null) {
                Log.w("SoLoader", AbstractC10760Rg.A0x("No asset libraries in ", str, " ", file2.getName()));
                zipFile.close();
                return null;
            }
            if (BuildConfig.NATIVE_LIB_COMPRESSION_TYPE.isEmpty()) {
                enumC15200es = EnumC15200es.SUPERPACK_OB;
            } else {
                enumC15200es = (EnumC15200es) EnumC15200es.A00.get(BuildConfig.NATIVE_LIB_COMPRESSION_TYPE);
                if (enumC15200es == null) {
                    throw AbstractC10760Rg.A06("Invalid libs compression type: ", BuildConfig.NATIVE_LIB_COMPRESSION_TYPE);
                }
            }
            String strA0k = AbstractC10760Rg.A0k(strA0x, "libs", enumC15200es.mExtension);
            if (zipFile.getEntry(strA0k) != null) {
                Context context = C20050pB.A03;
                if (context == null) {
                    throw AnonymousClass001.A0P("SoLoader.init() not yet called");
                }
                c15300f2 = new C15160eo(context, enumC15200es, file, file2, str, strA0k, strA0Z);
                zipFile.close();
            } else {
                zipFile.close();
                Log.w("SoLoader", AbstractC10760Rg.A0k("No supported superpacked asset for ", str, ", will fallback to APK extraction."));
                Context context2 = C20050pB.A03;
                if (context2 == null) {
                    throw AnonymousClass001.A0P("SoLoader.init() not yet called");
                }
                c15300f2 = new C15300f2(context2, file, file2, str, AbstractC10760Rg.A0k("^assets/", str, "/([^/]+)/([^/]+\\.so)$"));
            }
            return c15300f2;
        } catch (Throwable th) {
            try {
                zipFile.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public static synchronized void A02(C15G c15g, String str) {
        Set set = A00;
        if (!set.contains(str)) {
            Log.w("SoLoader", AbstractC10760Rg.A0L(c15g, "Prepending SoSource ", str, ": "));
            if (!(c15g instanceof C21900sR)) {
                ReentrantReadWriteLock reentrantReadWriteLock = C20050pB.A0A;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    if (!C20050pB.A09()) {
                        throw AnonymousClass001.A0P("SoLoader.init() not called yet");
                    }
                    c15g.A08(C20050pB.A00());
                    C15G[] c15gArr = new C15G[C20050pB.A0E.length + 1];
                    c15gArr[0] = c15g;
                    System.arraycopy(C20050pB.A0E, 0, c15gArr, 1, C20050pB.A0E.length);
                    C20050pB.A0E = c15gArr;
                    C20050pB.A09.getAndIncrement();
                } finally {
                    AnonymousClass001.A1L(reentrantReadWriteLock);
                }
            }
            set.add(str);
        }
    }

    public static synchronized void A04(File file, File file2, String str) {
        C15G c21900sR;
        Log.w("SoLoader", AbstractC10760Rg.A0x("Registering application split ", str, " ", file2.getName()));
        File fileA0F = AnonymousClass001.A0F(file, Integer.toString(BuildConstants.A01()));
        File fileA0F2 = AnonymousClass001.A0F(fileA0F, "libs");
        File fileA0F3 = AnonymousClass001.A0F(fileA0F, "asset-libs");
        A03(file);
        String[] strArr = {fileA0F.getName()};
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add(strArr[0]);
        A05(file, hashSetA0x);
        A03(fileA0F);
        String[] strArr2 = {"asset-libs", "libs"};
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        int i = 0;
        do {
            hashSetA0x2.add(strArr2[i]);
            i++;
        } while (i < 2);
        A05(fileA0F, hashSetA0x2);
        C15G c15gA01 = A01(fileA0F3, file2, str);
        if (c15gA01 != null) {
            A02(c15gA01, AbstractC10760Rg.A0Z(str, "-asset-libs"));
        }
        if (!file2.getName().equals(DalvikInternals.APK_BASE_NAME)) {
            if (A06(file2)) {
                ZipFile zipFile = new ZipFile(file2);
                try {
                    String str2 = C20050pB.A07;
                    if (str2 == null) {
                        throw AnonymousClass001.A0P("no primary abi");
                    }
                    String strA0k = AbstractC10760Rg.A0k("lib/", str2, "/");
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        String name = zipEntryNextElement.getName();
                        if (name.startsWith(strA0k) && name.endsWith(".so")) {
                            final int i2 = zipEntryNextElement.getMethod() != 0 ? 3 : 1;
                            final String strSubstring = name.substring(strA0k.length());
                            arrayListA0t.add(new Object(strSubstring, i2) { // from class: X.0vP
                                public int A00;
                                public String A01;

                                public boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C23590vP)) {
                                        return false;
                                    }
                                    C23590vP c23590vP = (C23590vP) obj;
                                    if (this.A00 == c23590vP.A00) {
                                        return this.A01.equals(c23590vP.A01);
                                    }
                                    return false;
                                }

                                public int hashCode() {
                                    return (this.A01.hashCode() * 31) + this.A00;
                                }

                                {
                                    this.A01 = strSubstring;
                                    this.A00 = i2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                            });
                        }
                    }
                    if (Collections.unmodifiableList(arrayListA0t).isEmpty()) {
                        zipFile.close();
                    } else {
                        c21900sR = new C21900sR();
                        zipFile.close();
                        A02(c21900sR, AbstractC10760Rg.A0Z(str, "-libs"));
                    }
                } finally {
                }
            } else {
                c21900sR = A00(fileA0F2, file2, str);
                if (c21900sR != null) {
                    A02(c21900sR, AbstractC10760Rg.A0Z(str, "-libs"));
                }
            }
        }
    }

    public static boolean A06(File file) {
        String parent;
        String[] strArr;
        C15V c15v = C20050pB.A04;
        if (c15v == null) {
            throw AnonymousClass001.A0P("SoLoader not initialized");
        }
        ApplicationInfo applicationInfoAVw = c15v.AVw();
        String name = file.getName();
        String strSubstring = (name.startsWith("split_") && name.endsWith(".apk")) ? name.substring(6, name.length() - 4) : null;
        return (strSubstring == null || (parent = file.getCanonicalFile().getParent()) == null || !parent.equals(AnonymousClass001.A0G(applicationInfoAVw.sourceDir).getParent()) || (strArr = applicationInfoAVw.splitNames) == null || Arrays.binarySearch(strArr, strSubstring) < 0) ? false : true;
    }

    public static void A03(File file) throws IOException {
        file.mkdirs();
        if (file.exists() && !file.isDirectory()) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "path points to a non-directory ", AnonymousClass001.A0k()));
        }
        if (file.exists()) {
            file.setWritable(true);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("directory ");
        sbA0k.append(file);
        throw AnonymousClass001.A0H(AnonymousClass001.A0e(" does not exist", sbA0k));
    }

    public static void A05(File file, Set set) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (!set.contains(file2.getName())) {
                    try {
                        AbstractC19130nY.A03(file2);
                    } catch (IOException e) {
                        Log.e("sosource.ModuleDirectory", AnonymousClass001.A0Z(file2, "Could not delete ", AnonymousClass001.A0k()), e);
                    }
                }
            }
        }
    }
}
