package p000X;

import android.content.pm.ApplicationInfo;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.function.Function;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C25080zo extends C15G implements C15E {
    public final String A00;
    public final Function A01;

    @Override // p000X.C15G
    public int A04(StrictMode.ThreadPolicy threadPolicy, String str, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (C20050pB.A05 == null) {
            throw AnonymousClass001.A0P("SoLoader.init() not yet called");
        }
        String str2 = this.A00;
        ZipFile zipFile = new ZipFile(str2);
        try {
            ZipEntry entry = zipFile.getEntry(AbstractC10760Rg.A0Z("assets/d_native_raw_v7/force-store/lib/", str));
            if (entry == null) {
                Log.w("DoppelgangerSoSource", AbstractC10760Rg.A0k(str, " does not exist in ", str2));
                zipFile.close();
                return 0;
            }
            C24330xa c24330xa = new C24330xa(entry, zipFile);
            try {
                C23090uW.A03(threadPolicy, c24330xa, str, i);
                c24330xa.close();
                zipFile.close();
                String strA07 = A07(str);
                Function function = this.A01;
                if (function != null) {
                    function.apply(strA07);
                } else {
                    C20050pB.A05.load(strA07, i | 4);
                }
                Log.w("DoppelgangerSoSource", AbstractC10760Rg.A0k(str, " found on ", str2));
                return 1;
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

    @Override // p000X.C15G
    public File A05(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ZipFile zipFile = new ZipFile(this.A00);
        try {
            if (zipFile.getEntry(AbstractC10760Rg.A0Z("assets/d_native_raw_v7/force-store/lib/", str)) == null) {
                zipFile.close();
                return null;
            }
            zipFile.close();
            return AnonymousClass001.A0G(A07(str));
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

    @Override // p000X.C15G
    public String A06() {
        return "DoppelgangerSoSource";
    }

    @Override // p000X.C15G
    public String A07(String str) {
        return AbstractC10760Rg.A0k(this.A00, "!/", AbstractC10760Rg.A0Z("assets/d_native_raw_v7/force-store/lib/", str));
    }

    @Override // p000X.C15E
    public C15G Clc(ApplicationInfo applicationInfo) {
        String str = this.A00;
        String name = AnonymousClass001.A0G(str).getName();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            for (String str2 : strArr) {
                if (str.equals(str2)) {
                    return this;
                }
                if (str2.endsWith(name)) {
                    Log.w("DoppelgangerSoSource", AbstractC10760Rg.A0x("Recovering, previous path: ", str, "; new path: ", str2));
                    return new C25080zo(str2);
                }
            }
        }
        throw AnonymousClass001.A0T("Could not recover - split apk was removed");
    }

    @Override // p000X.C15G
    public String toString() {
        return AbstractC10760Rg.A0m("DoppelgangerSoSource", this.A00, "]", '[');
    }

    public C25080zo(String str) {
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L("DoppelgangerSoSourceempty apk path");
        }
        this.A00 = str;
        this.A01 = str.startsWith("/mnt/asec/") ? C18470mI.A00(AbstractC10760Rg.A0k(str, "!/", "assets/d_native_raw_v7/force-store/lib/")) : null;
    }
}
