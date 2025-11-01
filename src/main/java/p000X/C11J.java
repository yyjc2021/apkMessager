package p000X;

import android.content.pm.ApplicationInfo;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.11J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11J extends C15G implements C15E {
    public final Set A02;
    public final Map A01 = AnonymousClass001.A0w();
    public final Map A00 = AnonymousClass001.A0w();

    private void A01() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int iIndexOf;
        int i;
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            String strSubstring = (TextUtils.isEmpty(strA0h) || (iIndexOf = strA0h.indexOf(33)) < 0 || (i = iIndexOf + 2) >= strA0h.length()) ? null : strA0h.substring(i);
            if (!TextUtils.isEmpty(strSubstring)) {
                ZipFile zipFile = new ZipFile(AnonymousClass001.A0d(strA0h, strA0h.indexOf(33)));
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement != null && zipEntryNextElement.getMethod() == 0 && zipEntryNextElement.getName().startsWith(strSubstring) && zipEntryNextElement.getName().endsWith(".so")) {
                            String strA0W = AnonymousClass001.A0W(strSubstring.length(), zipEntryNextElement.getName());
                            Map map = this.A01;
                            synchronized (map) {
                                if (!map.containsKey(strA0h)) {
                                    map.put(strA0h, AnonymousClass001.A0x());
                                }
                                ((Set) map.get(strA0h)).add(strA0W);
                            }
                        }
                    }
                    zipFile.close();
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
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7 A[PHI: r0
      0x00b7: PHI (r0v11 java.util.Set) = (r0v10 java.util.Set), (r0v35 java.util.Set) binds: [B:16:0x0040, B:38:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C15G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A04(StrictMode.ThreadPolicy threadPolicy, String str, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Set set;
        int i2 = i;
        if (C20050pB.A05 == null) {
            throw AnonymousClass001.A0P("SoLoader.init() not yet called");
        }
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Set set2 = (Set) this.A01.get(strA0h);
            if (!TextUtils.isEmpty(strA0h) && set2 != null && set2.contains(str)) {
                Map map = this.A00;
                synchronized (map) {
                    set = (Set) map.get(AbstractC10760Rg.A0Z(strA0h, str));
                }
                if (set == null) {
                    int iIndexOf = strA0h.indexOf(33);
                    String strA0d = AnonymousClass001.A0d(strA0h, iIndexOf);
                    ZipFile zipFile = new ZipFile(strA0d);
                    try {
                        String strA0k = AbstractC10760Rg.A0k(strA0h.substring(iIndexOf + 2), File.separator, str);
                        ZipEntry entry = zipFile.getEntry(strA0k);
                        if (entry == null) {
                            Log.e("SoLoader", AbstractC10760Rg.A0k(strA0k, " not found in ", strA0d));
                        } else {
                            C24330xa c24330xa = new C24330xa(entry, zipFile);
                            try {
                                for (String str2 : C23090uW.A06(c24330xa, str)) {
                                    if (!str2.startsWith("/")) {
                                        synchronized (map) {
                                            String strA0Z = AbstractC10760Rg.A0Z(strA0h, str);
                                            if (!map.containsKey(strA0Z)) {
                                                map.put(strA0Z, AnonymousClass001.A0x());
                                            }
                                            ((Set) map.get(strA0Z)).add(str2);
                                        }
                                    }
                                }
                                c24330xa.close();
                            } finally {
                            }
                        }
                        zipFile.close();
                        synchronized (map) {
                            set = (Set) map.get(AbstractC10760Rg.A0Z(strA0h, str));
                        }
                        if (set != null) {
                            Iterator it2 = set.iterator();
                            while (it2.hasNext()) {
                                C20050pB.A07(threadPolicy, AnonymousClass001.A0h(it2), i2);
                            }
                        }
                        try {
                            i2 |= 4;
                            C20050pB.A05.load(AbstractC10760Rg.A0k(strA0h, File.separator, str), i2);
                            return 1;
                        } catch (UnsatisfiedLinkError e) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            AnonymousClass001.A1F(str, " not found on ", strA0h, sbA0k);
                            sbA0k.append(" flag: ");
                            sbA0k.append(i2);
                            Log.w("SoLoader", sbA0k.toString(), e);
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
            }
        }
        return 0;
    }

    @Override // p000X.C15G
    public File A05(String str) {
        throw AnonymousClass001.A0q("DirectAPKSoSource doesn't support unpackLibrary");
    }

    @Override // p000X.C15G
    public String A06() {
        return "DirectApkSoSource";
    }

    @Override // p000X.C15G
    public String A07(String str) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Set set = (Set) this.A01.get(strA0h);
            if (!TextUtils.isEmpty(strA0h) && set != null && set.contains(str)) {
                return AbstractC10760Rg.A0k(strA0h, File.separator, str);
            }
        }
        return null;
    }

    @Override // p000X.C15E
    public C15G Clc(ApplicationInfo applicationInfo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C11J c11j = new C11J(applicationInfo);
        try {
            c11j.A01();
            return c11j;
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.C15G
    @NeverInline
    public String toString() {
        return AbstractC10760Rg.A0l("DirectApkSoSource", "[root = ", this.A02.toString(), ']');
    }

    public C11J(ApplicationInfo applicationInfo) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strA00 = A00(applicationInfo.sourceDir);
        if (strA00 != null) {
            hashSetA0x.add(strA00);
        }
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            for (String str : strArr) {
                String strA002 = A00(str);
                if (strA002 != null) {
                    hashSetA0x.add(strA002);
                }
            }
        }
        this.A02 = hashSetA0x;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 java.lang.StringBuilder) = (r1v0 java.lang.StringBuilder), (r1v3 java.lang.StringBuilder) binds: [B:12:0x002b, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(String str) {
        StringBuilder sbA0k;
        String[] strArrA03 = AbstractC19500oA.A03();
        String str2 = StrictModeDI.empty;
        if (str == null || str.isEmpty()) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot compute fallback path, apk path is ");
            if (str != null) {
                str2 = LigerHttpResponseHandler.DEFAULT_REASON;
            }
        } else {
            if (strArrA03 != null && strArrA03.length != 0) {
                return AbstractC10760Rg.A0k(str, "!/lib/", strArrA03[0]);
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot compute fallback path, supportedAbis is ");
            if (strArrA03 != null) {
            }
        }
        Log.w("SoLoader", AnonymousClass001.A0e(str2, sbA0k));
        return null;
    }

    @Override // p000X.C15G
    public void A08(int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        A01();
    }
}
