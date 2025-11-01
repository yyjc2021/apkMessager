package p000X;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Xj */
/* loaded from: classes.dex */
public final class C12190Xj {
    public static final HashMap A06 = AnonymousClass001.A0w();
    public static final HashSet A07 = AnonymousClass001.A0y(new C0XS[]{C0XS.A07, C0XS.A03, C0XS.A05, C0XS.A04});
    public final C12160Xg A01;
    public final String A02;
    public final Context A04;
    public final AnonymousClass119 A05;
    public final HashMap A03 = AnonymousClass001.A0w();
    public boolean A00 = false;

    public C12190Xj(Context context, ProviderInfo providerInfo, AnonymousClass119 anonymousClass119, int i, int i2) {
        ProviderInfo providerInfoA01 = providerInfo;
        this.A05 = anonymousClass119;
        this.A04 = context;
        if (providerInfo == null || ((PackageItemInfo) providerInfo).metaData == null) {
            C14U.A00().A00(i, i2, "info_resolution_start");
            String strA0Z = AbstractC10760Rg.A0Z(context.getApplicationContext().getPackageName(), ".securefileprovider");
            this.A02 = strA0Z;
            try {
                providerInfoA01 = AbstractC08370Ex.A01(context, strA0Z, 2176);
                C14U.A00().A00(i, i2, "info_resolution_end");
            } catch (RuntimeException e) {
                if (!AnonymousClass001.A1X(e)) {
                    throw e;
                }
                C14U.A00().A00(i, i2, "info_resolution_failed");
                this.A05.CqP("SecurePathStrategy", "DeadObjectException", e);
            }
        } else {
            this.A02 = providerInfo.authority;
        }
        this.A01 = new C12160Xg(context, providerInfoA01, anonymousClass119, this.A02, i, i2);
    }

    private Uri A00(String str, String str2, String str3, boolean z) {
        boolean zEndsWith = str.endsWith("/");
        int length = str3.length();
        int length2 = str.length();
        if (!zEndsWith) {
            length2++;
        }
        String strSubstring = length > length2 ? str3.substring(length2) : "";
        if (z) {
            str2 = AbstractC10760Rg.A0Z("secure_shared_", str2);
        }
        int length3 = strSubstring.length();
        String strEncode = Uri.encode(str2);
        if (length3 > 0) {
            strEncode = AbstractC10760Rg.A0b(strEncode, Uri.encode(strSubstring, "/"), '/');
        }
        return new Uri.Builder().scheme("content").authority(this.A02).encodedPath(strEncode).build();
    }

    public static C12190Xj A01(Context context) {
        return A02(context, null, new AnonymousClass154(), 0, 0);
    }

    public static void A05(C12190Xj c12190Xj) {
        if (c12190Xj.A00) {
            return;
        }
        synchronized (c12190Xj.A03) {
            if (!c12190Xj.A00) {
                Iterator it = A07.iterator();
                while (it.hasNext()) {
                    A03(c12190Xj, (C0XS) it.next(), 0, 0);
                }
                c12190Xj.A00 = true;
            }
        }
    }

    public static C12190Xj A02(Context context, ProviderInfo providerInfo, AnonymousClass119 anonymousClass119, int i, int i2) {
        C14U.A00().A00(i, i2, "get_strategy_start");
        String strA0Z = providerInfo == null ? AbstractC10760Rg.A0Z(context.getApplicationContext().getPackageName(), ".securefileprovider") : providerInfo.authority;
        HashMap map = A06;
        synchronized (map) {
            C12190Xj c12190Xj = (C12190Xj) map.get(strA0Z);
            if (c12190Xj != null) {
                C263314s.A00();
                if (i != 0) {
                    AbstractC25100zr.A00.markerPoint(i, i2, "get_strategy_end", "cache_hit");
                }
                return c12190Xj;
            }
            try {
                C12190Xj c12190Xj2 = new C12190Xj(context, providerInfo, anonymousClass119, i, i2);
                map.put(strA0Z, c12190Xj2);
                C14U.A00().A00(i, i2, "get_strategy_end");
                return c12190Xj2;
            } catch (IOException | XmlPullParserException e) {
                C14U.A00().A00(i, i2, "get_strategy_failed");
                anonymousClass119.CqP("SecurePathStrategy", "Failed to parse com.facebook.secure.fileprovider.SECURE_FILE_PROVIDER_PATHS meta-data.", e);
                throw AnonymousClass001.A0L("Failed to parse com.facebook.secure.fileprovider.SECURE_FILE_PROVIDER_PATHS meta-data.");
            }
        }
    }

    public static C0QH A03(C12190Xj c12190Xj, C0XS c0xs, int i, int i2) {
        C0QH c0qh;
        File fileA0F;
        C14U.A00().A00(i, i2, "get_managed_directory_start");
        HashMap map = c12190Xj.A03;
        synchronized (map) {
            c0qh = (C0QH) map.get(c0xs);
            if (c0qh != null) {
                C263314s.A00();
                if (i != 0) {
                    AbstractC25100zr.A00.markerPoint(i, i2, "get_managed_directory_end", "cache_hit");
                }
            } else {
                if (!A07.contains(c0xs)) {
                    C14U.A00().A00(i, i2, "get_managed_directory_failed");
                    throw AnonymousClass002.A05(c0xs, "No directory manager defined for ", AnonymousClass001.A0k());
                }
                Context context = c12190Xj.A04;
                try {
                    int i3 = c0xs.mCaskConfigId;
                    fileA0F = i3 == 0 ? AnonymousClass001.A0F(c0xs.A00(context), "secure_shared") : AbstractC14970eT.A00(context, i3);
                } catch (IllegalArgumentException unused) {
                    fileA0F = AnonymousClass001.A0F(c0xs.A00(context), "secure_shared");
                }
                File canonicalFile = fileA0F.getCanonicalFile();
                AnonymousClass154 anonymousClass154 = new AnonymousClass154();
                c0qh = new C0QH();
                c0qh.A02 = AnonymousClass001.A0w();
                c0qh.A01 = canonicalFile.getCanonicalFile();
                c0qh.A00 = anonymousClass154;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(c0xs, c0qh);
                C14U.A00().A00(i, i2, "get_managed_directory_end");
            }
        }
        return c0qh;
    }

    public static Map.Entry A04(C12190Xj c12190Xj, File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        A05(c12190Xj);
        Iterator itA10 = AnonymousClass001.A10(c12190Xj.A03);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            try {
            } catch (IOException e) {
                AnonymousClass119 anonymousClass119 = c12190Xj.A05;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Cannot use the path ");
                sbA0k.append(entryA13.getValue());
                sbA0k.append(" as the writable root.\n The path triggers an IOException: ");
                anonymousClass119.CqP("SecurePathStrategy", AnonymousClass001.A0e(e.getMessage(), sbA0k), null);
            }
            if (canonicalPath.startsWith(((C0QH) entryA13.getValue()).A00().getPath())) {
                return entryA13;
            }
        }
        return null;
    }

    public Uri A06(File file) {
        String canonicalPath;
        String path;
        String strA0j;
        boolean z;
        int length;
        Map.Entry entryA04 = A04(this, file);
        if (entryA04 == null) {
            C12160Xg c12160Xg = this.A01;
            if (!c12160Xg.A03) {
                throw AnonymousClass001.A0V(AbstractC10760Rg.A0Z("Resolved path jumped beyond configured temporary roots: ", file.getPath()));
            }
            String canonicalPath2 = file.getCanonicalPath();
            C12160Xg.A00(c12160Xg);
            HashMap map = c12160Xg.A02;
            Iterator itA10 = AnonymousClass001.A10(map);
            Map.Entry entry = null;
            int i = 0;
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String canonicalPath3 = ((File) entryA13.getValue()).getCanonicalPath();
                if (canonicalPath2.startsWith(canonicalPath3) && (length = canonicalPath3.length()) > i) {
                    i = length;
                    entry = entryA13;
                }
            }
            canonicalPath = file.getCanonicalPath();
            if (entry == null) {
                StringBuilder sbA0o = AnonymousClass001.A0o(canonicalPath);
                Iterator itA102 = AnonymousClass001.A10(map);
                while (itA102.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                    AnonymousClass001.A1G(sbA0o);
                    sbA0o.append(((File) entryA132.getValue()).getCanonicalPath());
                }
                throw AnonymousClass001.A0V(AbstractC10760Rg.A0Z("Resolved path jumped beyond configured direct roots: ", sbA0o.toString()));
            }
            path = ((File) entry.getValue()).getPath();
            strA0j = AnonymousClass001.A0j(entry);
            z = false;
        } else {
            File fileA00 = ((C0QH) entryA04.getValue()).A00();
            canonicalPath = file.getCanonicalPath();
            path = fileA00.getPath();
            strA0j = ((C0XS) entryA04.getKey()).mTagName;
            z = true;
        }
        return A00(path, strA0j, canonicalPath, z);
    }

    public File A07(Uri uri, Boolean bool) throws IOException {
        File canonicalFile;
        String encodedPath = uri.getEncodedPath();
        if (encodedPath == null) {
            throw new FileNotFoundException("Unable to resolve file path");
        }
        int iIndexOf = encodedPath.indexOf(47, 1);
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        if (strDecode == null || !strDecode.startsWith("secure_shared")) {
            C12160Xg c12160Xg = this.A01;
            if (!c12160Xg.A03) {
                throw AnonymousClass001.A0V("Direct access to shared files is not enabled.");
            }
            String encodedPath2 = uri.getEncodedPath();
            int iIndexOf2 = encodedPath2.indexOf(47, 1);
            String strDecode2 = Uri.decode(encodedPath2.substring(1, iIndexOf2));
            String strDecode3 = Uri.decode(AnonymousClass001.A0W(iIndexOf2, encodedPath2));
            C12160Xg.A00(c12160Xg);
            File file = (File) c12160Xg.A02.get(strDecode2);
            if (file == null) {
                throw AnonymousClass001.A0V("Resolved path jumped beyond configured roots");
            }
            canonicalFile = AnonymousClass001.A0F(file, strDecode3).getCanonicalFile();
            if (!canonicalFile.getPath().startsWith(file.getPath())) {
                throw AnonymousClass001.A0V("Resolved path jumped beyond configured roots");
            }
            if (!canonicalFile.exists()) {
                throw new FileNotFoundException(AbstractC10760Rg.A0k("File ", canonicalFile.getPath(), " not found"));
            }
        } else {
            File fileA00 = A03(this, (C0XS) C0XS.A00.get(strDecode.substring(14)), 0, 0).A00();
            String strDecode4 = Uri.decode(AnonymousClass001.A0W(iIndexOf, encodedPath));
            if (strDecode4 == null) {
                throw new FileNotFoundException("Unable to resolve file path");
            }
            File fileA0F = AnonymousClass001.A0F(fileA00, strDecode4);
            if (!fileA0F.getCanonicalFile().getPath().startsWith(fileA00.getPath()) && (!(!fileA0F.getCanonicalFile().equals(fileA0F.getAbsoluteFile())) || !bool.booleanValue())) {
                throw AnonymousClass001.A0V("Resolved path jumped beyond configured roots");
            }
            canonicalFile = fileA0F.getCanonicalFile();
            if (!canonicalFile.exists()) {
                throw new FileNotFoundException(AbstractC10760Rg.A0k("File ", canonicalFile.getPath(), " not found"));
            }
        }
        return canonicalFile;
    }
}
