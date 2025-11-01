package p000X;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.0Xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12160Xg {
    public final AnonymousClass119 A01;
    public final boolean A03;
    public final Context A04;
    public final HashSet A05;
    public boolean A00 = false;
    public final HashMap A02 = AnonymousClass001.A0w();

    public C12160Xg(Context context, ProviderInfo providerInfo, AnonymousClass119 anonymousClass119, String str, int i, int i2) throws XmlPullParserException, IOException {
        C263414t c263414tA00;
        String str2;
        this.A04 = context;
        this.A01 = anonymousClass119;
        if (providerInfo == null) {
            anonymousClass119.CqP("SecureRootPathManager", AbstractC10760Rg.A0Z("Could not retrieve provider info for ", str), null);
            this.A05 = AnonymousClass001.A0x();
            return;
        }
        this.A03 = providerInfo.grantUriPermissions;
        C14U.A00().A00(i, i2, "load_roots_start");
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), "com.facebook.secure.fileprovider.SECURE_FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData != null) {
            C14U.A00().A00(i, i2, "load_roots_read_complete");
            LinkedList linkedList = new LinkedList();
            while (true) {
                int next = xmlResourceParserLoadXmlMetaData.next();
                if (next == 1) {
                    this.A05 = new HashSet(linkedList);
                    c263414tA00 = C14U.A00();
                    str2 = "load_roots_end";
                    break;
                } else if (next == 2) {
                    String name = xmlResourceParserLoadXmlMetaData.getName();
                    if ("paths".equals(name)) {
                        continue;
                    } else {
                        C0XS c0xs = (C0XS) C0XS.A00.get(name);
                        if (c0xs == null) {
                            throw AbstractC10760Rg.A04("Unrecognized storage root ", name);
                        }
                        linkedList.add(new C12570aK(c0xs, xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name"), xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path")));
                    }
                }
            }
        } else {
            anonymousClass119.CqP("SecureRootPathManager", AbstractC10760Rg.A0k("Could not read ", "com.facebook.secure.fileprovider.SECURE_FILE_PROVIDER_PATHS", " meta-data"), null);
            this.A05 = AnonymousClass001.A0x();
            c263414tA00 = C14U.A00();
            str2 = "load_roots_failed";
        }
        c263414tA00.A00(i, i2, str2);
    }

    public static void A00(C12160Xg c12160Xg) {
        if (c12160Xg.A00) {
            return;
        }
        HashMap map = c12160Xg.A02;
        synchronized (map) {
            if (!c12160Xg.A00) {
                Iterator it = c12160Xg.A05.iterator();
                while (it.hasNext()) {
                    C12570aK c12570aK = (C12570aK) it.next();
                    String str = c12570aK.A01;
                    File fileA00 = c12570aK.A00.A00(c12160Xg.A04);
                    String str2 = new String[]{c12570aK.A02}[0];
                    if (str2 != null) {
                        String strTrim = str2.trim();
                        if (strTrim.trim().length() != 0) {
                            fileA00 = AnonymousClass001.A0F(fileA00, strTrim);
                        }
                    }
                    if (str == null || str.trim().length() == 0) {
                        c12160Xg.A01.CqP("SecureRootPathManager", "Path names may not be empty", null);
                    } else {
                        map.put(str, fileA00.getCanonicalFile());
                    }
                }
                c12160Xg.A00 = true;
            }
        }
    }
}
