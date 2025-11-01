package p000X;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.facebook.secure.file.format.extended.jni.Magi;
import com.facebook.secure.fileprovider.common.FileStatHelper;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.0MD */
/* loaded from: classes.dex */
public final class C0MD {
    public InterfaceC12540aG A00;
    public AbstractC16970jQ A01;
    public C16550ic A02;
    public C16350gw A03;
    public C16340gv A04;
    public File A05;
    public boolean A06 = true;

    public static final void A04(Context context, Uri uri, C0MD c0md, C0XS c0xs) {
        C24750yX.A0G(context, 0);
        AbstractC12350Yt abstractC12350Yt = new AbstractC12350Yt() { // from class: X.0Y8
            {
                this.A00 = C0RG.A00;
            }

            @Override // p000X.AbstractC12350Yt
            public Boolean A00(Context context2, Uri uri2) {
                return AnonymousClass001.A0K();
            }
        };
        WeakReference weakReference = new WeakReference(context);
        C16550ic c16550ic = new C16550ic();
        c16550ic.A04 = weakReference;
        c16550ic.A01 = abstractC12350Yt;
        c16550ic.A00 = uri;
        c16550ic.A02 = c0xs;
        c16550ic.A03 = null;
        c16550ic.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0md.A02 = c16550ic;
    }

    public static final void A05(Context context, Uri uri, C0MD c0md, C0XS c0xs, String str) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(uri, 1);
        AbstractC12350Yt abstractC12350Yt = new AbstractC12350Yt() { // from class: X.0Xw
            {
                this.A00 = C0RG.A01;
            }

            @Override // p000X.AbstractC12350Yt
            public Boolean A00(Context context2, Uri uri2) throws C0FX {
                boolean z;
                C061704y c061704yA03 = AbstractC061404v.A03();
                try {
                    String authority = uri2.getAuthority();
                    String scheme = uri2.getScheme();
                    C0H5 c0h5A02 = null;
                    if (authority == null) {
                        uri2.getHost();
                    } else if (scheme != null && scheme.equals("content")) {
                        ProviderInfo providerInfoA01 = AbstractC08370Ex.A01(context2, authority, 0);
                        if (providerInfoA01 == null) {
                            throw AnonymousClass001.A0V(AbstractC10760Rg.A0Z("Unable to get providerInfo for authority ", authority));
                        }
                        c0h5A02 = C0H5.A02(context2, ((PackageItemInfo) providerInfoA01).packageName, true);
                    }
                    C061704y.A01(context2, null, c0h5A02, c061704yA03);
                    z = true;
                } catch (SecurityException unused) {
                    z = false;
                }
                return Boolean.valueOf(!z);
            }
        };
        WeakReference weakReference = new WeakReference(context);
        C16550ic c16550ic = new C16550ic();
        c16550ic.A04 = weakReference;
        c16550ic.A01 = abstractC12350Yt;
        c16550ic.A00 = uri;
        c16550ic.A02 = c0xs;
        c16550ic.A03 = str;
        c16550ic.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0md.A02 = c16550ic;
    }

    public static final void A06(Context context, C0MD c0md, C0XS c0xs, String str, String str2) {
        C24750yX.A0H(context, 0, str2);
        WeakReference weakReference = new WeakReference(context);
        C16340gv c16340gv = new C16340gv();
        c16340gv.A03 = weakReference;
        c16340gv.A02 = str;
        c16340gv.A01 = str2;
        c16340gv.A00 = c0xs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0md.A04 = c16340gv;
    }

    public static final void A07(AbstractC16970jQ abstractC16970jQ, C0MD c0md, File file, String str) {
        C24750yX.A0G(str, 1);
        c0md.A05 = new File(file, str);
        c0md.A01 = abstractC16970jQ;
        c0md.A06 = true;
    }

    public static boolean A09(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        if (parcelFileDescriptor == null) {
            return false;
        }
        try {
            if (FileStatHelper.statOpenFile(FileStatHelper.A00(parcelFileDescriptor)).device == A00()) {
                return true;
            }
            String canonicalPath = new File("/proc/self/fd", Integer.toString(FileStatHelper.A00(parcelFileDescriptor))).getCanonicalPath();
            if (canonicalPath == null) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(AnonymousClass001.A0G(canonicalPath), 268435456);
            try {
                return FileStatHelper.statOpenFile(FileStatHelper.A00(parcelFileDescriptorOpen)).device == A00();
            } finally {
                parcelFileDescriptorOpen.close();
            }
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    public final void A0C(Context context, String... strArr) {
        C24750yX.A0G(strArr, 1);
        C16350gw c16350gw = this.A03;
        if (c16350gw == null) {
            WeakReference weakReference = new WeakReference(context);
            c16350gw = new C16350gw();
            c16350gw.A00 = weakReference;
            c16350gw.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = c16350gw;
        }
        List listAsList = Arrays.asList(strArr);
        C24750yX.A0C(listAsList);
        c16350gw.A01 = listAsList;
    }

    public final void A0D(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 0);
        this.A00 = interfaceC12540aG;
    }

    public final void A0F(AbstractC16970jQ abstractC16970jQ, String str, boolean z) {
        String path;
        C24750yX.A0G(abstractC16970jQ, 1);
        if (C24750yX.A0W("file:/", 1, str)) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null && (path = uriA04.getPath()) != null) {
                str = path;
            }
        }
        this.A05 = AnonymousClass001.A0G(str);
        this.A01 = abstractC16970jQ;
        this.A06 = z;
    }

    public final void A0G(AbstractC16970jQ abstractC16970jQ, URI uri) {
        C24750yX.A0G(abstractC16970jQ, 1);
        this.A05 = new File(uri);
        this.A01 = abstractC16970jQ;
        this.A06 = false;
    }

    public final void A0H(String str) {
        String path;
        C24750yX.A0G(str, 0);
        if (str.startsWith("file:/")) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null && (path = uriA04.getPath()) != null) {
                str = path;
            }
        }
        this.A05 = new File(str);
    }

    public final void A0I(String... strArr) {
        A0C(null, (String[]) Arrays.copyOf(strArr, 1));
    }

    @NeverInline
    public static C56332fO A02(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "secure_file_usage"), 209);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:? A[PHI: r4
      PHI (r4v4 int) = (r4v3 int), (r4v5 int) binds: [B:111:0x0092, B:113:0x0095] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08(C09370Kj c09370Kj) {
        String str;
        String strA03;
        int i;
        InterfaceC12540aG interfaceC12540aG = this.A00;
        if (interfaceC12540aG != null) {
            C56332fO c56332fOA02 = A02(interfaceC12540aG);
            if (C0JZ.A00(c56332fOA02)) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                C24750yX.A0C(stackTrace);
                Iterator it = AbstractC061004r.A0E(stackTrace, 2).iterator();
                while (true) {
                    str = "";
                    strA03 = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                    String className = stackTraceElement.getClassName();
                    C24750yX.A0C(className);
                    Map map = C08O.A03;
                    String strA01 = AbstractC069208n.A01(C0MD.class);
                    if (!AbstractC18130li.A0V(className, strA01 != null ? strA01 : "", false)) {
                        str = String.format("%s.%s", Arrays.copyOf(new Object[]{stackTraceElement.getClassName(), stackTraceElement.getMethodName()}, 2));
                        C24750yX.A0C(str);
                        break;
                    }
                }
                c56332fOA02.A0C("callsite", str);
                c56332fOA02.A0C("mimetype", c09370Kj.mimeType);
                String parent = c09370Kj.getParent();
                if (parent != null) {
                    int i2 = 0;
                    if (C24750yX.A0W("/data/data/", 1, parent)) {
                        i = 4;
                    } else if (C24750yX.A0W("/data/user/", 1, parent)) {
                        i = 5;
                    } else {
                        i = 1;
                        if (C24750yX.A0W("/storage/", 1, parent)) {
                            i = 3;
                        }
                    }
                    List listA0N = AbstractC18130li.A0N(parent, new String[]{"/"}, 0);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    int size = listA0N.size();
                    if (i > size) {
                        i = size;
                        if (size >= 0) {
                            while (true) {
                                if (((CharSequence) listA0N.get(i2)).length() > 0) {
                                    sbA0k.append("/");
                                    sbA0k.append((String) listA0N.get(i2));
                                }
                                if (i2 == i) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        strA03 = C24750yX.A03(sbA0k);
                    }
                }
                c56332fOA02.A0C("scope", strA03);
                c56332fOA02.A0C("extension_mimetype", A03(c09370Kj));
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(c09370Kj.getPath());
                C24750yX.A0C(fileExtensionFromUrl);
                c56332fOA02.A0C("extension", C0CQ.A02(fileExtensionFromUrl, 5));
                c56332fOA02.Beo();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.ref.Reference, java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v29, types: [X.14t] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v50, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v51, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    public final C09370Kj A0A() {
        C12760ak c12760akA01;
        String str;
        WeakReference weakReference;
        String str2;
        String str3;
        try {
            C16340gv c16340gv = this.A04;
            if (c16340gv != null) {
                WeakReference weakReference2 = c16340gv.A03;
                if (weakReference2.get() == null) {
                    throw AnonymousClass001.A0P("Context must be set");
                }
                this.A05 = new C0Zy().A01((Context) weakReference2.get(), c16340gv.A00, c16340gv.A02, c16340gv.A01);
            }
            C16550ic c16550ic = this.A02;
            if (c16550ic != null) {
                ?? th = c16550ic.A04;
                if (th.get() == null) {
                    throw AnonymousClass001.A0P("Context must be set");
                }
                File file = this.A05;
                AbstractC12350Yt abstractC12350Yt = c16550ic.A01;
                try {
                    if (file != null) {
                        Context context = (Context) th.get();
                        Uri uri = c16550ic.A00;
                        th = abstractC12350Yt.A00(context, uri).booleanValue();
                        if (th == 0) {
                            String scheme = uri.getScheme();
                            String host = uri.getHost();
                            switch (abstractC12350Yt.A00.intValue()) {
                                case 1:
                                    str3 = "THIRD_PARTY";
                                    break;
                                case 2:
                                    str3 = "FAMILY";
                                    break;
                                default:
                                    str3 = "ANY_APP";
                                    break;
                            }
                            throw AnonymousClass001.A0V(AbstractC10760Rg.A13("URI ", scheme, "://", host, " is out of scope for ", str3));
                        }
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        AssetFileDescriptor assetFileDescriptorA01 = A01(context, uri);
                        try {
                            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 805306368);
                            try {
                                if (A09(parcelFileDescriptorOpen) && !A09(assetFileDescriptorA01.getParcelFileDescriptor())) {
                                    throw AnonymousClass001.A0V("Attempted to save a file from internal storage onto sd card.");
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpen.getFileDescriptor());
                                try {
                                    AbstractC12610aP.A02(assetFileDescriptorA01.createInputStream(), fileOutputStream);
                                    fileOutputStream.close();
                                    parcelFileDescriptorOpen.close();
                                    assetFileDescriptorA01.close();
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (Throwable th3) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                                        throw th;
                                    }
                                }
                            } finally {
                                th = th;
                            }
                        } catch (Throwable th4) {
                            assetFileDescriptorA01.close();
                            throw th4;
                        }
                    } else {
                        Context context2 = (Context) th.get();
                        Uri uri2 = c16550ic.A00;
                        C0XS c0xs = c16550ic.A02;
                        String str4 = c16550ic.A03;
                        boolean z = c16550ic.A05;
                        int iIncrementAndGet = AbstractC12350Yt.A01.incrementAndGet();
                        C263314s.A00();
                        switch (abstractC12350Yt.A00.intValue()) {
                            case 1:
                                str2 = "THIRD_PARTY";
                                break;
                            case 2:
                                str2 = "FAMILY";
                                break;
                            default:
                                str2 = "ANY_APP";
                                break;
                        }
                        C0zv c0zv = AbstractC25100zr.A00;
                        c0zv.markerStart(115419151, iIncrementAndGet, "scope", str2);
                        boolean zBooleanValue = abstractC12350Yt.A00(context2, uri2).booleanValue();
                        C14U c14uA00 = C263314s.A00();
                        if (!zBooleanValue) {
                            c0zv.markerEnd(115419151, iIncrementAndGet, (short) 3);
                            throw AnonymousClass001.A0V(AbstractC10760Rg.A13("URI ", uri2.getScheme(), "://", uri2.getHost(), " is out of scope for ", str2));
                        }
                        th = c14uA00.A00;
                        th.A00(115419151, iIncrementAndGet, "resove_dest_start");
                        AssetFileDescriptor assetFileDescriptorA012 = A01(context2, uri2);
                        try {
                            C0XS c0xs2 = A09(assetFileDescriptorA012.getParcelFileDescriptor()) ? z ? C0XS.A04 : C0XS.A05 : z ? C0XS.A03 : C0XS.A07;
                            if (c0xs == null) {
                                c0xs = c0xs2;
                            } else if (!c0xs.mIsPrivate && c0xs2.mIsPrivate) {
                                C14U.A00().A00(115419151, iIncrementAndGet, "resove_dest_failed");
                                throw AnonymousClass001.A0V("Attempted to save a file from internal storage onto sd card.");
                            }
                            C14U.A00().A00(115419151, iIncrementAndGet, "resove_dest_end");
                            HashMap map = C12190Xj.A06;
                            C0QH c0qhA03 = C12190Xj.A03(C12190Xj.A02(context2, null, new AnonymousClass154(), 115419151, iIncrementAndGet), c0xs, 115419151, iIncrementAndGet);
                            String strA00 = str4 == null ? "inbound" : AbstractC12610aP.A00(AnonymousClass001.A0G(str4));
                            C14U.A00().A00(115419151, iIncrementAndGet, "copy_file_start");
                            String type = context2.getContentResolver().getType(uri2);
                            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                            th = type;
                            if (extensionFromMimeType != null) {
                                String str5 = ".";
                                th = str5;
                                if (!extensionFromMimeType.startsWith(".")) {
                                    extensionFromMimeType = AbstractC10760Rg.A0Z(".", extensionFromMimeType);
                                    th = str5;
                                }
                            }
                            File fileCreateTempFile = File.createTempFile(strA00, extensionFromMimeType, c0qhA03.A00());
                            FileOutputStream fileOutputStream2 = new FileOutputStream(fileCreateTempFile);
                            try {
                                AbstractC12610aP.A02(assetFileDescriptorA012.createInputStream(), fileOutputStream2);
                                fileOutputStream2.close();
                                C14U.A00().A00(115419151, iIncrementAndGet, "copy_file_end");
                                C263314s.A00();
                                c0zv.markerEnd(115419151, iIncrementAndGet, (short) 2);
                                assetFileDescriptorA012.close();
                                this.A05 = fileCreateTempFile;
                            } catch (Throwable th5) {
                                th = th5;
                                try {
                                    fileOutputStream2.close();
                                    throw th;
                                } catch (Throwable th6) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th6);
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            assetFileDescriptorA012.close();
                            throw th7;
                        }
                    }
                } catch (Throwable th8) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th8);
                    throw th;
                }
            }
            File c08220Ee = this.A05;
            if (c08220Ee == null) {
                throw AnonymousClass001.A0P("Path must be set");
            }
            AbstractC16970jQ abstractC16970jQ = this.A01;
            if (abstractC16970jQ != null) {
                c08220Ee = new C08220Ee(abstractC16970jQ, c08220Ee, this.A06);
            }
            String path = c08220Ee.getPath();
            C24750yX.A0C(path);
            C16350gw c16350gw = this.A03;
            if ((c16350gw == null || c16350gw.A01 == null) && this.A00 == null) {
                c12760akA01 = null;
            } else {
                C12770al c12770al = C12770al.A01;
                Context context3 = (c16350gw == null || (weakReference = c16350gw.A00) == null) ? null : (Context) weakReference.get();
                File file2 = this.A05;
                if (file2 == null) {
                    C24750yX.A0O("file");
                    throw C0RU.createAndThrow();
                }
                List list = c16350gw != null ? c16350gw.A01 : null;
                if (file2.exists()) {
                    String canonicalPath = file2.getCanonicalPath();
                    C24750yX.A0C(canonicalPath);
                    C12720ag c12720ag = Magi.Companion;
                    if (C12770al.A00 == 0) {
                        synchronized (C12770al.A02) {
                            try {
                                if (C12770al.A00 == 0) {
                                    C12770al.A00 = Magi.nativeCreate();
                                }
                            } catch (Throwable th9) {
                                throw th9;
                            }
                        }
                    }
                    Magi.MatchResult matchResultNativeMatch = Magi.nativeMatch(C12770al.A00, canonicalPath, null, list);
                    String str6 = matchResultNativeMatch.mimeType;
                    c12760akA01 = str6.length() == 0 ? c12770al.A01(canonicalPath, list) : new C12760ak(matchResultNativeMatch.match, matchResultNativeMatch.extension, str6, matchResultNativeMatch.error);
                    String str7 = c12760akA01.A00;
                    if (str7 != null && str7.length() != 0) {
                        throw AnonymousClass001.A0H(str7);
                    }
                } else {
                    String path2 = file2.getPath();
                    C24750yX.A0C(path2);
                    if (context3 == null || !C24750yX.A0W("content", 1, path2)) {
                        c12760akA01 = new C12760ak(true, "", "", "");
                    } else {
                        Uri uriA04 = C0C4.A04(AbstractC18140lj.A0Y(path2, "content:/", "content://"));
                        C24750yX.A0C(uriA04);
                        String type2 = context3.getContentResolver().getType(uriA04);
                        String extensionFromMimeType2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(type2);
                        String str8 = type2;
                        if (type2 == null) {
                            str8 = "";
                        }
                        boolean z2 = C12770al.A00(str8, list);
                        if (extensionFromMimeType2 == null) {
                            extensionFromMimeType2 = "";
                        }
                        if (type2 == null) {
                            type2 = "";
                        }
                        c12760akA01 = new C12760ak(z2, extensionFromMimeType2, type2, "");
                    }
                }
                if (!c12760akA01.A03 && list != null && !list.isEmpty()) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Invalid file format, expected ");
                    sbA0k.append((Object) null);
                    sbA0k.append(' ');
                    sbA0k.append(list);
                    sbA0k.append(" but got ");
                    sbA0k.append(c12760akA01.A01);
                    sbA0k.append(' ');
                    throw AnonymousClass001.A0H(AnonymousClass001.A0e(c12760akA01.A02, sbA0k));
                }
            }
            String str9 = "";
            if (c12760akA01 != null) {
                str = c12760akA01.A01;
                str9 = c12760akA01.A02;
            } else {
                str = "";
            }
            C09370Kj c09370Kj = new C09370Kj(path, str, str9);
            A08(c09370Kj);
            return c09370Kj;
        } catch (IOException e) {
            throw new SecurityException(e);
        } catch (IllegalStateException e2) {
            throw new SecurityException(e2);
        }
    }

    public static long A00() throws IOException {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return -1L;
        }
        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(externalStorageDirectory, 268435456);
        try {
            return FileStatHelper.statOpenFile(FileStatHelper.A00(parcelFileDescriptorOpen)).device;
        } finally {
            parcelFileDescriptorOpen.close();
        }
    }

    public static AssetFileDescriptor A01(Context context, Uri uri) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
            throw AnonymousClass001.A0H(AbstractC10760Rg.A0x("Failed to open descriptor for: ", uri.getScheme(), "://", uri.getHost()));
        }
        if (AbstractC12610aP.A03(assetFileDescriptorOpenAssetFileDescriptor.getParcelFileDescriptor())) {
            throw AnonymousClass001.A0V("Attempted to retrieve internal file.");
        }
        return assetFileDescriptorOpenAssetFileDescriptor;
    }

    @NeverInline
    public static final String A03(File file) {
        return AbstractC156077Tt.A00(file.getPath());
    }

    public final void A0B(Context context, Uri uri) {
        C24750yX.A0I(context, uri);
        A04(context, uri, this, null);
    }

    public final void A0E(AbstractC16970jQ abstractC16970jQ, File file, String str) {
        C24750yX.A0I(file, str);
        C24750yX.A0G(abstractC16970jQ, 2);
        A07(abstractC16970jQ, this, file, str);
    }
}
