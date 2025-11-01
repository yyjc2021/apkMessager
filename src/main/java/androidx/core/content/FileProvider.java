package androidx.core.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0TF;
import p000X.C0TG;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class FileProvider extends ContentProvider {
    public C0TF A00;
    public String A01;
    public final int A02;
    public final Object A03;
    public static final String[] A06 = {"_display_name", "_size"};
    public static final File A04 = AnonymousClass001.A0G("/");
    public static final HashMap A05 = AnonymousClass001.A0w();

    private C0TF A00() {
        C0TF c0tfA01;
        synchronized (this.A03) {
            if (this.A01 == null) {
                throw AnonymousClass001.A0R("mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
            }
            c0tfA01 = this.A00;
            if (c0tfA01 == null) {
                c0tfA01 = A01(getContext(), this.A01, this.A02);
                this.A00 = c0tfA01;
            }
        }
        return c0tfA01;
    }

    public static C0TF A01(Context context, String str, int i) {
        File fileA0F;
        File[] externalFilesDirs;
        C0TF c0tf;
        HashMap map = A05;
        synchronized (map) {
            C0TF c0tf2 = (C0TF) map.get(str);
            c0tf = c0tf2;
            if (c0tf2 == null) {
                try {
                    C0TG c0tg = new C0TG();
                    c0tg.A01 = AnonymousClass001.A0w();
                    c0tg.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
                    if (providerInfoResolveContentProvider == null) {
                        throw AbstractC10760Rg.A04("Couldn't find meta-data for provider with authority ", str);
                    }
                    if (((PackageItemInfo) providerInfoResolveContentProvider).metaData == null && i != 0) {
                        Bundle bundle = new Bundle(1);
                        ((PackageItemInfo) providerInfoResolveContentProvider).metaData = bundle;
                        bundle.putInt("android.support.FILE_PROVIDER_PATHS", i);
                    }
                    XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
                    if (xmlResourceParserLoadXmlMetaData != null) {
                        while (true) {
                            int next = xmlResourceParserLoadXmlMetaData.next();
                            if (next == 1) {
                                map.put(str, c0tg);
                                c0tf = c0tg;
                                break;
                            }
                            if (next == 2) {
                                String name = xmlResourceParserLoadXmlMetaData.getName();
                                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path");
                                if ("root-path".equals(name)) {
                                    fileA0F = A04;
                                } else if ("files-path".equals(name)) {
                                    fileA0F = context.getFilesDir();
                                } else if ("cache-path".equals(name)) {
                                    fileA0F = context.getCacheDir();
                                } else if ("external-path".equals(name)) {
                                    fileA0F = Environment.getExternalStorageDirectory();
                                } else {
                                    if ("external-files-path".equals(name)) {
                                        externalFilesDirs = context.getExternalFilesDirs(null);
                                    } else if ("external-cache-path".equals(name)) {
                                        externalFilesDirs = context.getExternalCacheDirs();
                                    } else if ("external-media-path".equals(name)) {
                                        externalFilesDirs = context.getExternalMediaDirs();
                                    } else {
                                        continue;
                                    }
                                    if (externalFilesDirs.length > 0) {
                                        fileA0F = externalFilesDirs[0];
                                    } else {
                                        continue;
                                    }
                                }
                                if (fileA0F == null) {
                                    continue;
                                } else {
                                    String str2 = new String[]{attributeValue2}[0];
                                    if (str2 != null) {
                                        fileA0F = AnonymousClass001.A0F(fileA0F, str2);
                                    }
                                    if (TextUtils.isEmpty(attributeValue)) {
                                        throw AnonymousClass001.A0L("Name must not be empty");
                                    }
                                    try {
                                        c0tg.A01.put(attributeValue, fileA0F.getCanonicalFile());
                                    } catch (IOException e) {
                                        throw new IllegalArgumentException(AnonymousClass001.A0Z(fileA0F, "Failed to resolve canonical path for ", AnonymousClass001.A0k()), e);
                                    }
                                }
                            }
                        }
                    } else {
                        throw AnonymousClass001.A0L("Missing android.support.FILE_PROVIDER_PATHS meta-data");
                    }
                } catch (IOException e2) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                } catch (XmlPullParserException e3) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e3);
                }
            }
        }
        return c0tf;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw AnonymousClass001.A0q("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw AnonymousClass001.A0q("No external updates");
    }

    public FileProvider(int i) {
        this.A03 = AnonymousClass001.A0S();
        this.A02 = i;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (((ComponentInfo) providerInfo).exported) {
            throw AnonymousClass001.A0V("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw AnonymousClass001.A0V("Provider must grant uri permissions");
        }
        String str = providerInfo.authority.split(";")[0];
        synchronized (this.A03) {
            this.A01 = str;
        }
        HashMap map = A05;
        synchronized (map) {
            map.remove(str);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return A00().Aok(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileAok = A00().Aok(uri);
        int iLastIndexOf = fileAok.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(AnonymousClass001.A0W(iLastIndexOf, fileAok.getName()));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        int i;
        File fileAok = A00().Aok(uri);
        if ("r".equals(str)) {
            i = 268435456;
        } else if ("w".equals(str) || "wt".equals(str)) {
            i = 738197504;
        } else if ("wa".equals(str)) {
            i = 704643072;
        } else if ("rw".equals(str)) {
            i = 939524096;
        } else {
            if (!"rwt".equals(str)) {
                throw AbstractC10760Rg.A04("Invalid mode: ", str);
            }
            i = 1006632960;
        }
        return ParcelFileDescriptor.open(fileAok, i);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        Object objValueOf;
        File fileAok = A00().Aok(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = A06;
        }
        int length = strArr.length;
        String[] strArr3 = new String[length];
        Object[] objArr = new Object[length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objValueOf = queryParameter == null ? fileAok.getName() : queryParameter;
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objValueOf = Long.valueOf(fileAok.length());
            }
            objArr[i2] = objValueOf;
            i2 = i;
        }
        String[] strArr4 = new String[i2];
        System.arraycopy(strArr3, 0, strArr4, 0, i2);
        Object[] objArr2 = new Object[i2];
        System.arraycopy(objArr, 0, objArr2, 0, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    public FileProvider() {
        this(0);
    }
}
