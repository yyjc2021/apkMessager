package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.NBq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48600NBq {
    public static final C273418w A00 = AbstractC93734aB.A0X();
    public static final C0K4 A02 = AnonymousClass016.A01(OMs.A00);
    public static final C0K4 A01 = AnonymousClass016.A01(OMr.A00);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ea, code lost:
    
        if (p000X.AbstractC18130li.A0V(r3, "image", false) != false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws IOException {
        Integer num;
        File fileCreateTempFile;
        String path;
        String str;
        String path2;
        String reason;
        String path3;
        String message;
        Boolean bool;
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) objA02;
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) objA01;
        C24750yX.A0G(str3, 0);
        switch (str3.hashCode()) {
            case 3143036:
                if (str3.equals("file")) {
                    num = C0RG.A0N;
                    break;
                }
                throw AbstractC10760Rg.A04("Error. Unknown file type: ", str3);
            case 93166550:
                if (str3.equals("audio")) {
                    num = C0RG.A0C;
                    break;
                }
                throw AbstractC10760Rg.A04("Error. Unknown file type: ", str3);
            case 100313435:
                if (str3.equals("image")) {
                    num = C0RG.A00;
                    break;
                }
                throw AbstractC10760Rg.A04("Error. Unknown file type: ", str3);
            case 112202875:
                if (str3.equals("video")) {
                    num = C0RG.A01;
                    break;
                }
                throw AbstractC10760Rg.A04("Error. Unknown file type: ", str3);
            default:
                throw AbstractC10760Rg.A04("Error. Unknown file type: ", str3);
        }
        String strA14 = AbstractC44812L6r.A14(c44871L9k, 2);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 3);
        InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 4);
        HTZ htz = (HTZ) c44871L9k.A02(5);
        Integer num2 = C0RG.A00;
        if (num == num2 && C24750yX.areEqual(strA14, "")) {
            C24750yX.A0F(htz);
            C24750yX.A0G(htz, 0);
            String strA0F = htz.A0F();
            String strA0E = htz.A0E();
            C44899LBa c44899LBa = C44899LBa.A01;
            Uri uriA01 = AbstractC44900LBb.A01(AbstractC93734aB.A0F(str2), true);
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36322744580722014L)) {
                String strA03 = C24750yX.A03(uriA01);
                if (!C18P.A1Z(A02)) {
                    String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(strA03);
                    if (fileExtensionFromUrl != null) {
                        String strA0h = AbstractC44811L6q.A0h(fileExtensionFromUrl);
                        if (strA0h != null) {
                            if (MimeTypeMap.getSingleton().hasMimeType(strA0h)) {
                            }
                        }
                    }
                    throw new SecurityException("Non photo file type can not be uploaded");
                }
                if (!C24750yX.A0W("content://", 1, C24750yX.A04(strA03)) || C18P.A1Z(A01)) {
                    C0MD c0md = new C0MD();
                    c0md.A0H(strA03);
                    c0md.A0D(C273418w.A03(A00));
                    c0md.A0I("image/");
                    c0md.A0A();
                    try {
                        File fileAZS = ((C46H) C272118f.A01(131136)).AZS(162190293);
                        if (fileAZS.exists()) {
                            C03b c03bA01 = AnonymousClass016.A01(new L72(fileAZS, 26));
                            if (C24750yX.A0W("file://", 1, AbstractC93754aD.A0u(Locale.US, strA03))) {
                                try {
                                    C0MD c0md2 = new C0MD();
                                    c0md2.A0G((AbstractC16970jQ) c03bA01.getValue(), new URI(strA03));
                                    c0md2.A0A();
                                } catch (URISyntaxException unused) {
                                }
                            } else {
                                C0MD c0md3 = new C0MD();
                                c0md3.A0F((AbstractC16970jQ) c03bA01.getValue(), strA03, false);
                                c0md3.A0A();
                            }
                            throw new SecurityException("Sensitive e2ee file path detected");
                        }
                    } catch (SecurityException unused2) {
                    }
                }
                throw new SecurityException("Non photo file type can not be uploaded");
            }
            if (AbstractC44953LDy.A01(c36624HaZ) instanceof LD7) {
                C273418w c273418wA0K = AbstractC165607oQ.A0K();
                C273418w c273418wA00 = C273318u.A00(115547);
                C5VS c5vs = new C5VS();
                c5vs.A03(uriA01);
                c5vs.A07((strA0E == null || !strA0E.equals("message_image")) ? C5VO.A08 : C5VO.A0G);
                c5vs.A12 = strA0F;
                C273418w.A0J(c273418wA0K, new O54(1, c36624HaZ, interfaceC44543KyPA002, interfaceC44543KyPA00, c273418wA00), ((HRG) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 132652)).DCr(new MediaResource(c5vs)));
                return null;
            }
        } else {
            C24750yX.A0F(htz);
            C24750yX.A0G(htz, 0);
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(44);
            InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(41);
            if (num != num2) {
                C104054tn c104054tn = ((C104034tl) C272118f.A01(49403)).A00;
                C24750yX.A0C(c104054tn);
                AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(C0RG.A0N);
                C43081up c43081upA06 = AbstractC43031uk.A06(num2);
                C24750yX.A0G(abstractC63382trA02, 2);
                MVV mvv = new MVV();
                mvv.A00 = c104054tn;
                mvv.A05 = abstractC63382trA02;
                mvv.A06 = c43081upA06;
                mvv.A04 = interfaceC44543KyPA00;
                mvv.A02 = interfaceC44543KyPA002;
                mvv.A03 = interfaceC44543KyPAnO;
                mvv.A01 = interfaceC44543KyPAnO2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                boolean zA0Q = C24750yX.A0Q(0, str2, strA14);
                C118825ig c118825ig = c36624HaZ.A03;
                Context context = c118825ig != null ? c118825ig.A00 : null;
                C24750yX.A0K(context, AbstractC36434HSp.A00(6));
                Uri uriA0F = AbstractC93734aB.A0F(str2);
                C44899LBa c44899LBa2 = C44899LBa.A01;
                Uri uriA012 = AbstractC44900LBb.A01(uriA0F, zA0Q);
                if (uriA012 == null) {
                    str = "unsafe uri for upload";
                } else {
                    if (uriA012.getScheme() == null) {
                        uriA012 = Uri.fromFile(AnonymousClass001.A0G(uriA012.getPath()));
                    }
                    ContentResolver contentResolver = context.getContentResolver();
                    String type = C24750yX.areEqual(uriA012.getScheme(), "content") ? contentResolver.getType(uriA012) : AbstractC44811L6q.A0h(MimeTypeMap.getFileExtensionFromUrl(uriA012.toString()));
                    if (!C24750yX.areEqual(uriA012.getScheme(), "file") || (path2 = uriA012.getPath()) == null || path2.startsWith(AbstractC44811L6q.A0e(context.getCacheDir())) != zA0Q) {
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                        if (extensionFromMimeType != null) {
                            if (C24750yX.areEqual(uriA012.getScheme(), "file") && (path = uriA012.getPath()) != null) {
                                String path4 = context.getFilesDir().getPath();
                                C24750yX.A0C(path4);
                                if (path.startsWith(path4) == zA0Q) {
                                    fileCreateTempFile = AnonymousClass001.A0G(uriA012.getPath());
                                }
                                if (fileCreateTempFile.exists() != zA0Q) {
                                    C0MD c0md4 = new C0MD();
                                    String path5 = fileCreateTempFile.getPath();
                                    C24750yX.A0C(path5);
                                    c0md4.A0H(path5);
                                    c0md4.A0C(context, "audio/", "image/", "video/", "image/bmp", "image/gif", "image/heic", "image/png", "image/tiff", "image/webp", "image/jpeg", "video/mp4", "application/pdf", "application/x-tar");
                                    try {
                                        c0md4.A0A();
                                        C51316OqH c51316OqH = new C51316OqH(new C51313OqE(AbstractC47149MdC.A00(strA14)));
                                        String strA0h2 = AbstractC44811L6q.A0h(MimeTypeMap.getFileExtensionFromUrl(fileCreateTempFile.getName()));
                                        if (strA0h2 == null) {
                                            strA0h2 = "application/octet-stream";
                                        }
                                        C03R c03rA17 = C18N.A17(new C44926LCt(fileCreateTempFile, strA0h2), c51316OqH);
                                        AbstractC42681u7.A02(null, null, new C22684Apk(fileCreateTempFile, mvv, c03rA17.second, c36624HaZ, c03rA17.first, (InterfaceC09350Kg) null, 48), mvv.A06, 3);
                                        return null;
                                    } catch (SecurityException e) {
                                        Log.e("SecureFileBuilder", "Unable to build SecureFile", e);
                                        str = "upload denied";
                                    }
                                }
                            }
                            fileCreateTempFile = File.createTempFile("bloks_file_upload", AbstractC10760Rg.A0N(extensionFromMimeType, '.'), context.getCacheDir());
                            if (fileCreateTempFile != null) {
                                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriA012);
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
                                        try {
                                            AbstractC267816n.A00(inputStreamOpenInputStream, fileOutputStreamA0b);
                                            fileOutputStreamA0b.close();
                                            inputStreamOpenInputStream.close();
                                        } finally {
                                        }
                                    } finally {
                                    }
                                }
                                if (fileCreateTempFile.exists() != zA0Q) {
                                }
                            }
                        }
                        str = "unable to create temp file";
                    }
                }
                AbstractC36680HbT.A00(c36624HaZ, new C44871L9k(C24750yX.A07(str)), mvv.A02);
                return null;
            }
            C48072Mt7 c48072Mt7 = (C48072Mt7) AbstractC272018e.A05(132478);
            C118825ig c118825ig2 = c36624HaZ.A03;
            c118825ig2.getClass();
            Context context2 = c118825ig2.A00;
            try {
                C44899LBa c44899LBa3 = C44899LBa.A01;
                URI uri = new URI(str2);
                String strA01 = C44899LBa.A01(new C48967NeE(uri), true);
                if (strA01 != null) {
                    uri = new URI(strA01);
                }
                boolean zA1X = C18N.A1X(AbstractC44812L6r.A0e(AbstractC93734aB.A0b()), 36322774645493105L);
                if (uri.getScheme() == null || !uri.getScheme().equals("content")) {
                    path3 = uri.toURL().getPath();
                } else {
                    Uri uriA04 = C0C4.A04(uri.toString());
                    if (uriA04 != null) {
                        path3 = C0CP.A01(context2.getContentResolver(), uriA04);
                    }
                    message = "Unable to get unobfuscated file path";
                    AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA002, message);
                }
                if (path3 != null) {
                    if (zA1X) {
                        try {
                            C0MD c0md5 = new C0MD();
                            c0md5.A0H(path3);
                            c0md5.A0D((InterfaceC12540aG) C272118f.A01(16518));
                            c0md5.A0C(context2, "image/", "video/", "audio/");
                            c0md5.A0A();
                            try {
                                C271818c c271818cA00 = C271818c.A00(131136);
                                File[] fileArr = {((C46H) c271818cA00.get()).AZS(1629850392), ((C46H) c271818cA00.get()).AZS(162190293)};
                                int i = 0;
                                do {
                                    M0w m0w = new M0w(fileArr[i].getCanonicalPath());
                                    if (path3.toLowerCase(Locale.US).startsWith("file://")) {
                                        try {
                                            C0MD c0md6 = new C0MD();
                                            c0md6.A0G(m0w, new URI(path3));
                                            c0md6.A0A();
                                        } catch (URISyntaxException unused3) {
                                        }
                                    } else {
                                        C0MD c0md7 = new C0MD();
                                        c0md7.A0F(m0w, path3, false);
                                        c0md7.A0A();
                                    }
                                    i++;
                                } while (i < 2);
                                bool = true;
                            } catch (SecurityException unused4) {
                                bool = false;
                            }
                            if (bool.booleanValue()) {
                                throw new SecurityException("Sensitive e2ee file path detected");
                            }
                        } catch (IOException e2) {
                            message = e2.getMessage();
                        }
                    }
                    C18N.A14(c48072Mt7.A01).execute(new OG3(c36624HaZ, interfaceC44543KyPA002, interfaceC44543KyPAnO, interfaceC44543KyPAnO2, interfaceC44543KyPA00, path3, strA14, c48072Mt7));
                    return null;
                }
                message = "Unable to get unobfuscated file path";
                AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA002, message);
            } catch (MalformedURLException e3) {
                reason = e3.getMessage();
                AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA002, reason);
                return null;
            } catch (URISyntaxException e4) {
                reason = e4.getReason();
                AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA002, reason);
                return null;
            }
        }
        return null;
    }
}
