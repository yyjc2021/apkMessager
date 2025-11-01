package p000X;

import android.content.ContentResolver;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.p123io.FileWriteMode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public final class N0A {
    public final ContentResolver A00 = FbInjector.A00().getContentResolver();
    public final C47123Mcj A03 = (C47123Mcj) C272118f.A01(132523);
    public final C0M4 A02 = C271818c.A00(99493);
    public final C0M4 A01 = C271818c.A00(131897);

    /* JADX WARN: Removed duplicated region for block: B:107:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0076 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:104:0x0066, B:108:0x0070, B:110:0x0076, B:111:0x007a, B:112:0x0089, B:116:0x00b0, B:117:0x00b3, B:127:0x00ca, B:128:0x00cd, B:130:0x00cf), top: B:146:0x0066, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Uri A00(Uri uri, FbUserSession fbUserSession, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        String strA0c;
        String strA0n;
        InterfaceC09250Jq interfaceC09250JqA04;
        InputStream inputStreamOpenInputStream;
        String strA0Z;
        String str2 = "file_name";
        if (uri == null || !AnonymousClass001.A1Q(uri, "content") || uri.getAuthority() == null) {
            z = false;
        } else {
            z = true;
            if (uri.getAuthority().startsWith("media")) {
            }
        }
        if (z) {
            ContentResolver contentResolver = this.A00;
            String type = contentResolver.getType(uri);
            try {
                try {
                    try {
                        try {
                            if (type != null) {
                                strA0c = AnonymousClass001.A0c(type, C53X.A02);
                                if (strA0c == null) {
                                    strA0c = C53X.A00.getExtensionFromMimeType(type);
                                }
                                if (strA0c == null) {
                                }
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(AbstractC066106z.A00());
                                strA0n = C18P.A0n(".", strA0c, sbA0k);
                                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                                if (strA0c == null) {
                                    try {
                                        strA0Z = !strA0c.isEmpty() ? strA0c : ".tmp";
                                    } catch (Throwable th) {
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                inputStreamOpenInputStream.close();
                                            } catch (Throwable th2) {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                if (!strA0Z.startsWith(".")) {
                                    strA0Z = AbstractC10760Rg.A0Z(".", strA0c);
                                }
                                File fileA03 = ((C46437M1a) this.A01.get()).A03(fbUserSession, strA0Z, 994116569);
                                C0OO.A00(inputStreamOpenInputStream);
                                C24750yX.A0G(inputStreamOpenInputStream, 0);
                                RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                                C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
                                c101574oZ.A00(inputStreamOpenInputStream);
                                FileOutputStream fileOutputStream = new FileOutputStream(fileA03, regularImmutableSet.contains(FileWriteMode.A01));
                                c101574oZ.A00(fileOutputStream);
                                AbstractC112445Ot.A00(inputStreamOpenInputStream, fileOutputStream);
                                inputStreamOpenInputStream.close();
                                return Uri.fromFile(fileA03);
                            }
                            strA0c = null;
                            c101574oZ.A00(inputStreamOpenInputStream);
                            FileOutputStream fileOutputStream2 = new FileOutputStream(fileA03, regularImmutableSet.contains(FileWriteMode.A01));
                            c101574oZ.A00(fileOutputStream2);
                            AbstractC112445Ot.A00(inputStreamOpenInputStream, fileOutputStream2);
                            inputStreamOpenInputStream.close();
                            return Uri.fromFile(fileA03);
                        } finally {
                        }
                        RegularImmutableSet regularImmutableSet2 = RegularImmutableSet.A05;
                        C101574oZ c101574oZ2 = new C101574oZ(C101574oZ.A03);
                    } finally {
                        inputStreamOpenInputStream.close();
                    }
                    C0OO.A00(inputStreamOpenInputStream);
                    C24750yX.A0G(inputStreamOpenInputStream, 0);
                } catch (IOException e) {
                    throw e;
                }
                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (strA0c == null) {
                }
                if (!strA0Z.startsWith(".")) {
                }
                File fileA032 = ((C46437M1a) this.A01.get()).A03(fbUserSession, strA0Z, 994116569);
            } catch (C155087Md e2) {
                e = e2;
                interfaceC09250JqA04 = ((C51155Ol7) this.A02.get()).A03("directory_create_failed", str, null, null);
                if (interfaceC09250JqA04 != null) {
                    interfaceC09250JqA04.A8c("file_name", strA0n);
                    str2 = "directory";
                    strA0n = e.getMessage();
                    interfaceC09250JqA04.A8c(str2, strA0n);
                    interfaceC09250JqA04.CxF(e);
                    interfaceC09250JqA04.report();
                }
            } catch (IOException e3) {
                e = e3;
                interfaceC09250JqA04 = ((C51155Ol7) this.A02.get()).A04("write_temp_image_file_failed", str, null, null);
                if (interfaceC09250JqA04 != null) {
                    interfaceC09250JqA04.A8c(str2, strA0n);
                    interfaceC09250JqA04.CxF(e);
                    interfaceC09250JqA04.report();
                }
            }
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            if (C53W.A00.containsKey(fileExtensionFromUrl)) {
                strA0c = fileExtensionFromUrl;
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(AbstractC066106z.A00());
            strA0n = C18P.A0n(".", strA0c, sbA0k2);
        }
        return uri;
    }
}
