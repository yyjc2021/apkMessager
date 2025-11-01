package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.download.params.DownloadVideoParams;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.messaging.media.download.params.SaveMultipleMediaParams;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.p123io.Closeables;
import com.google.common.p123io.FileWriteMode;
import com.google.common.p123io.Files;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.apache.http.client.methods.HttpGet;

/* renamed from: X.8k5 */
/* loaded from: classes5.dex */
public final class C8k5 implements C4G0 {
    public static final Pattern A0B;
    public static final ImmutableSet A0C;
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final File A09;
    public final File A0A;

    static {
        Pattern patternCompile = Pattern.compile("[.:]");
        C24750yX.A0C(patternCompile);
        A0B = patternCompile;
        C1F6 c1f6 = new C1F6();
        for (C2Da c2Da : C2E0.A0E) {
            String str = c2Da.A01;
            String str2 = c2Da.A00;
            if (str2 != null) {
                try {
                    c1f6.A08(str2);
                } catch (UnsupportedOperationException e) {
                    C18960nH.A0M("MediaDownloadServiceHandler", "Unknown image format %s", e, str);
                }
            }
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        A0C = immutableSetBuild;
    }

    public C8k5(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A02 = C273518x.A00(65727);
        this.A04 = C273518x.A00(32972);
        this.A03 = C273518x.A00(16900);
        this.A08 = C273518x.A00(131280);
        this.A06 = C273318u.A01(context, 66532);
        this.A07 = C273318u.A00(131878);
        this.A05 = C273518x.A00(66543);
        this.A01 = C273318u.A01(context, 49525);
        this.A09 = (File) AbstractC272018e.A05(66658);
        this.A0A = (File) AbstractC272018e.A05(66659);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x009c, code lost:
    
        if (r6 == null) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final DownloadedMedia A00(SaveMediaParams saveMediaParams) {
        Integer num;
        File fileA08;
        Uri uriFromFile;
        Integer num2;
        String str;
        File file;
        C0NH c0nhA06;
        String str2;
        C24750yX.A0G(saveMediaParams, 0);
        Context context = this.A00;
        AbstractC93754aD.A14(context);
        Uri uri = saveMediaParams.A00;
        if (uri == null || (num = saveMediaParams.A02) == null) {
            C18960nH.A0E("MediaDownloadServiceHandler", "failed to save media: null uri or file");
        } else {
            boolean z = saveMediaParams.A06;
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                String strA0Y = AbstractC18140lj.A0Y(lastPathSegment, ":", "_");
                Integer num3 = C0RG.A00;
                if (num == num3) {
                    if (z) {
                        str = ".mp4";
                        file = this.A0A;
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                    } else {
                        str = ".jpg";
                        file = this.A09;
                        if (!file.exists() && !file.mkdirs()) {
                            c0nhA06 = C273418w.A06(this.A02);
                            str2 = "Failed to create directory to save photos.";
                        }
                    }
                    fileA08 = new File(file, AbstractC10760Rg.A0Z(strA0Y, str));
                } else {
                    fileA08 = ((L9S) C273418w.A0D(this.A08)).A08(num3, strA0Y, ".tmp");
                }
                if (fileA08.exists() && num != (num2 = C0RG.A01)) {
                    Uri uriFromFile2 = Uri.fromFile(fileA08);
                    C24750yX.A0C(uriFromFile2);
                    return new DownloadedMedia(uriFromFile2, num2);
                }
                try {
                    A05(uri, saveMediaParams.A01, fileA08);
                    if (z) {
                        String path = uri.getPath();
                        uriFromFile = Uri.fromFile(A02(fileA08, (path == null || !AbstractC18130li.A0V(path, ".", false) || AbstractC18130li.A0V(path, "sent.", false)) ? "mp4" : AbstractC93734aB.A18(path, AbstractC18130li.A05(path, '.', path.length() - 1) + 1)));
                        C24750yX.A0C(uriFromFile);
                    } else {
                        uriFromFile = Uri.fromFile(A01(fileA08));
                        C24750yX.A0C(uriFromFile);
                    }
                    context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile));
                    return new DownloadedMedia(uriFromFile, num3);
                } catch (Exception e) {
                    C18960nH.A0Q("MediaDownloadServiceHandler", e, "failed to save photo");
                    return new DownloadedMedia(null, C0RG.A0C);
                }
            }
            c0nhA06 = C273418w.A06(this.A02);
            str2 = "Failed to create file to save photos.";
            c0nhA06.DBI("MediaDownloadServiceHandler", str2);
            C273418w.A06(this.A02).DBI("MediaDownloadServiceHandler", "Could not create photo file for saving");
        }
        return new DownloadedMedia(null, C0RG.A0C);
    }

    private final File A01(File file) throws IOException {
        String str;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            C2Da c2DaA01 = ((C2E4) C2E4.A04.getValue()).A01(fileInputStream);
            try {
                str = c2DaA01.A00;
            } catch (UnsupportedOperationException e) {
                C18960nH.A0M("MediaDownloadServiceHandler", "Unknown image format %s", e, c2DaA01.A01);
                str = null;
            }
            if (str != null) {
                return A02(file, str);
            }
            throw new IOException(AbstractC10760Rg.A0Z("Failed to determine file extension for image format ", c2DaA01.A01));
        } finally {
            fileInputStream.close();
        }
    }

    public static final File A02(File file, String str) {
        String strA01 = Files.A01(file.getName());
        if (strA01 != null && !strA01.equalsIgnoreCase(str) && str.length() != 0) {
            File file2 = new File(file.getParentFile(), AbstractC10760Rg.A0b(Files.A02(file.getName()), str, '.'));
            if (file.renameTo(file2)) {
                return file2;
            }
            C18960nH.A0O("MediaDownloadServiceHandler", "Could not rename file %s to %s", file.getAbsolutePath(), file2.getAbsolutePath());
        }
        return file;
    }

    private final File A03(Integer num, String str, String str2) {
        StringBuilder sb = new StringBuilder(256);
        sb.append("received");
        sb.append("_");
        sb.append(str);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                return null;
            }
            return ((L9S) C273418w.A0D(this.A08)).A08(C0RG.A00, AnonymousClass001.A0e("_", sb), AbstractC10760Rg.A0N(str2, '.'));
        }
        File file = this.A09;
        if (!file.exists() && !file.mkdirs()) {
            C18960nH.A0F("MediaDownloadServiceHandler", "Failed to create directory to save photos.");
            return null;
        }
        sb.append(".");
        sb.append(str2);
        return new File(file, sb.toString());
    }

    private final File A04(String str) {
        File file = this.A0A;
        if (file.exists() || file.mkdirs()) {
            return new File(file, AbstractC10760Rg.A0k("received_", str, ".mp4"));
        }
        throw AnonymousClass001.A0P("Failed to create directory to save videos.");
    }

    private final void A05(Uri uri, final AbstractC16970jQ abstractC16970jQ, File file) {
        InputStream inputStreamOpenInputStream;
        String scheme;
        InputStream inputStream = null;
        try {
            if (C53A.A03(uri)) {
                inputStreamOpenInputStream = new URL(uri.toString()).openStream();
            } else if (uri.getPath() == null || (scheme = uri.getScheme()) == null || !scheme.equalsIgnoreCase("file")) {
                inputStreamOpenInputStream = this.A00.getContentResolver().openInputStream(uri);
            } else {
                final String path = uri.getPath();
                if (path == null) {
                    throw AnonymousClass001.A0L("Invalid file Uri. Unable to get file path");
                }
                inputStreamOpenInputStream = abstractC16970jQ != null ? new FileInputStream(abstractC16970jQ, path) { // from class: X.0qm
                    {
                        C08220Ee c08220Ee = new C08220Ee(abstractC16970jQ, path);
                        super(c08220Ee);
                        if (c08220Ee.A00(true)) {
                            return;
                        }
                        close();
                        throw AnonymousClass001.A0V(StringFormatUtil.formatStrLocaleSafe("You are operating the StrictFile with the canonical path: \n%s\nHowever, the path does not locate inside the defined location scope: \n%s\n", c08220Ee.getCanonicalPath(), c08220Ee.mLocationScope.A00));
                    }
                } : new FileInputStream(path);
            }
            inputStream = inputStreamOpenInputStream;
            if (inputStreamOpenInputStream == null) {
                throw AnonymousClass001.A0L("InputStream cannot be null");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.close();
                        Closeables.A01(inputStreamOpenInputStream);
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (inputStream != null) {
                Closeables.A01(inputStream);
            }
            throw th3;
        }
    }

    public static final void A06(C8k5 c8k5, BufferedInputStream bufferedInputStream, File file, boolean z) throws Throwable {
        if (z) {
            ((C3OH) C273418w.A0D(c8k5.A04)).A01(bufferedInputStream, file, C0RG.A00);
            return;
        }
        Preconditions.checkNotNull(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file, RegularImmutableSet.A05.contains(FileWriteMode.A01));
        try {
            AbstractC112445Ot.A00(bufferedInputStream, fileOutputStream);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public final File A07(Integer num, String str) {
        File fileA03;
        C24750yX.A0G(num, 1);
        if (num == C0RG.A01) {
            num = C0RG.A00;
        }
        C4GG it = A0C.iterator();
        C24750yX.A0C(it);
        while (true) {
            fileA03 = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (str != null) {
                if (str2 == null) {
                    C24750yX.A0F(str2);
                }
                fileA03 = A03(num, str, str2);
                if (fileA03 != null && fileA03.exists()) {
                    break;
                }
            }
        }
        return fileA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:338:0x025d A[Catch: Exception -> 0x02d9, URISyntaxException -> 0x02e6, IOException -> 0x02f3, TryCatch #14 {IOException -> 0x02f3, URISyntaxException -> 0x02e6, Exception -> 0x02d9, blocks: (B:277:0x00a7, B:279:0x00ad, B:281:0x00b1, B:283:0x00b7, B:285:0x00cf, B:288:0x00e8, B:334:0x023f, B:335:0x0242, B:355:0x02d8, B:354:0x02d5, B:310:0x013e, B:336:0x024d, B:338:0x025d, B:339:0x026d, B:341:0x0271, B:342:0x0285, B:345:0x029a, B:346:0x029f, B:343:0x028f, B:311:0x0148, B:313:0x0154, B:316:0x0165, B:318:0x019b, B:322:0x01a7, B:323:0x01b2, B:325:0x01c6, B:327:0x01d1, B:329:0x0211, B:331:0x0215, B:333:0x0238, B:348:0x02ac, B:349:0x02b3, B:350:0x02b8, B:352:0x02c9), top: B:483:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0271 A[Catch: Exception -> 0x02d9, URISyntaxException -> 0x02e6, IOException -> 0x02f3, TryCatch #14 {IOException -> 0x02f3, URISyntaxException -> 0x02e6, Exception -> 0x02d9, blocks: (B:277:0x00a7, B:279:0x00ad, B:281:0x00b1, B:283:0x00b7, B:285:0x00cf, B:288:0x00e8, B:334:0x023f, B:335:0x0242, B:355:0x02d8, B:354:0x02d5, B:310:0x013e, B:336:0x024d, B:338:0x025d, B:339:0x026d, B:341:0x0271, B:342:0x0285, B:345:0x029a, B:346:0x029f, B:343:0x028f, B:311:0x0148, B:313:0x0154, B:316:0x0165, B:318:0x019b, B:322:0x01a7, B:323:0x01b2, B:325:0x01c6, B:327:0x01d1, B:329:0x0211, B:331:0x0215, B:333:0x0238, B:348:0x02ac, B:349:0x02b3, B:350:0x02b8, B:352:0x02c9), top: B:483:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x028f A[Catch: Exception -> 0x02d9, URISyntaxException -> 0x02e6, IOException -> 0x02f3, TryCatch #14 {IOException -> 0x02f3, URISyntaxException -> 0x02e6, Exception -> 0x02d9, blocks: (B:277:0x00a7, B:279:0x00ad, B:281:0x00b1, B:283:0x00b7, B:285:0x00cf, B:288:0x00e8, B:334:0x023f, B:335:0x0242, B:355:0x02d8, B:354:0x02d5, B:310:0x013e, B:336:0x024d, B:338:0x025d, B:339:0x026d, B:341:0x0271, B:342:0x0285, B:345:0x029a, B:346:0x029f, B:343:0x028f, B:311:0x0148, B:313:0x0154, B:316:0x0165, B:318:0x019b, B:322:0x01a7, B:323:0x01b2, B:325:0x01c6, B:327:0x01d1, B:329:0x0211, B:331:0x0215, B:333:0x0238, B:348:0x02ac, B:349:0x02b3, B:350:0x02b8, B:352:0x02c9), top: B:483:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x029a A[Catch: Exception -> 0x02d9, URISyntaxException -> 0x02e6, IOException -> 0x02f3, TryCatch #14 {IOException -> 0x02f3, URISyntaxException -> 0x02e6, Exception -> 0x02d9, blocks: (B:277:0x00a7, B:279:0x00ad, B:281:0x00b1, B:283:0x00b7, B:285:0x00cf, B:288:0x00e8, B:334:0x023f, B:335:0x0242, B:355:0x02d8, B:354:0x02d5, B:310:0x013e, B:336:0x024d, B:338:0x025d, B:339:0x026d, B:341:0x0271, B:342:0x0285, B:345:0x029a, B:346:0x029f, B:343:0x028f, B:311:0x0148, B:313:0x0154, B:316:0x0165, B:318:0x019b, B:322:0x01a7, B:323:0x01b2, B:325:0x01c6, B:327:0x01d1, B:329:0x0211, B:331:0x0215, B:333:0x0238, B:348:0x02ac, B:349:0x02b3, B:350:0x02b8, B:352:0x02c9), top: B:483:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x02b8 A[Catch: Exception -> 0x02d9, URISyntaxException -> 0x02e6, IOException -> 0x02f3, TryCatch #14 {IOException -> 0x02f3, URISyntaxException -> 0x02e6, Exception -> 0x02d9, blocks: (B:277:0x00a7, B:279:0x00ad, B:281:0x00b1, B:283:0x00b7, B:285:0x00cf, B:288:0x00e8, B:334:0x023f, B:335:0x0242, B:355:0x02d8, B:354:0x02d5, B:310:0x013e, B:336:0x024d, B:338:0x025d, B:339:0x026d, B:341:0x0271, B:342:0x0285, B:345:0x029a, B:346:0x029f, B:343:0x028f, B:311:0x0148, B:313:0x0154, B:316:0x0165, B:318:0x019b, B:322:0x01a7, B:323:0x01b2, B:325:0x01c6, B:327:0x01d1, B:329:0x0211, B:331:0x0215, B:333:0x0238, B:348:0x02ac, B:349:0x02b3, B:350:0x02b8, B:352:0x02c9), top: B:483:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x003b A[SYNTHETIC] */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) throws Throwable {
        ArrayList arrayListA0t;
        DownloadedMedia downloadedMediaA00;
        File fileA04;
        VideoAttachmentData videoAttachmentData;
        File fileA08;
        String string;
        ImmutableList immutableList;
        DownloadedMedia downloadedMedia;
        int i;
        Throwable th;
        Uri uri;
        Boolean bool;
        boolean z;
        Uri uriFromFile;
        ThreadKey threadKey;
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        C24750yX.A0G(c1nl, 0);
        String str2 = c1nl.A06;
        Context context = this.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        if (!C18M.A00(230).equals(str2)) {
            if (!"video_download".equals(str2)) {
                if (C18M.A00(470).equals(str2)) {
                    Bundle bundle = c1nl.A00;
                    Uri uri2 = (Uri) bundle.getParcelable("videoUri");
                    String string2 = bundle.getString(AbstractC93724aA.A00(1100));
                    if (string2 != null && string2.length() != 0) {
                        fileA04 = A04(string2);
                    } else if (uri2 != null) {
                        fileA04 = A04(String.valueOf(uri2.hashCode()));
                    } else {
                        fileA04 = null;
                        if (uri2 != null || fileA04 == null) {
                            C18960nH.A0E("MediaDownloadServiceHandler", "failed to save local video: null uri or file");
                            downloadedMediaA00 = new DownloadedMedia(null, C0RG.A0C);
                        } else {
                            try {
                                A05(uri2, null, fileA04);
                                Uri uriFromFile2 = Uri.fromFile(fileA04);
                                C24750yX.A0C(uriFromFile2);
                                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile2));
                                downloadedMediaA00 = new DownloadedMedia(uriFromFile2, C0RG.A00);
                            } catch (Exception e) {
                                C18960nH.A0Q("MediaDownloadServiceHandler", e, "failed to save local video");
                                downloadedMediaA00 = new DownloadedMedia(null, C0RG.A0C);
                            }
                        }
                    }
                    if (fileA04.exists()) {
                        Integer num = C0RG.A01;
                        Uri uriFromFile3 = Uri.fromFile(fileA04);
                        C24750yX.A0C(uriFromFile3);
                        downloadedMediaA00 = new DownloadedMedia(uriFromFile3, num);
                    } else if (uri2 != null) {
                        C18960nH.A0E("MediaDownloadServiceHandler", "failed to save local video: null uri or file");
                        downloadedMediaA00 = new DownloadedMedia(null, C0RG.A0C);
                    }
                } else {
                    if (!C18M.A00(112).equals(str2)) {
                        throw AbstractC10760Rg.A04(AbstractC93724aA.A00(25), str2);
                    }
                    Bundle bundle2 = c1nl.A00;
                    C24750yX.A0F(bundle2);
                    int i2 = Build.VERSION.SDK_INT;
                    SaveMediaParams saveMediaParams = (SaveMediaParams) (i2 >= 33 ? bundle2.getParcelable("savePhotoParams", SaveMediaParams.class) : bundle2.getParcelable("savePhotoParams"));
                    if (saveMediaParams == null) {
                        String strA00 = AbstractC93724aA.A00(1562);
                        SaveMultipleMediaParams saveMultipleMediaParams = (SaveMultipleMediaParams) (i2 >= 33 ? bundle2.getParcelable(strA00, SaveMultipleMediaParams.class) : bundle2.getParcelable(strA00));
                        if (saveMultipleMediaParams != null) {
                            C30281Mz c30281Mz = c1nl.A03;
                            arrayListA0t = AnonymousClass001.A0t();
                            Iterator it = saveMultipleMediaParams.A01.iterator();
                            while (it.hasNext()) {
                                arrayListA0t.add(A00((SaveMediaParams) it.next()));
                                if (c30281Mz != null) {
                                    c30281Mz.A00(OperationResult.A07(arrayListA0t));
                                }
                            }
                            return OperationResult.A07(arrayListA0t);
                        }
                        return OperationResult.A02(EnumC37701k2.OTHER);
                    }
                    downloadedMediaA00 = A00(saveMediaParams);
                }
                return OperationResult.A01(downloadedMediaA00);
            }
            DownloadVideoParams downloadVideoParams = (DownloadVideoParams) c1nl.A00.getParcelable("video_download_params");
            if (downloadVideoParams != null && (videoAttachmentData = downloadVideoParams.A00) != null) {
                Integer num2 = downloadVideoParams.A01;
                File file = this.A0A;
                if (file.exists() || file.mkdirs()) {
                    Iterator it2 = videoAttachmentData.A0O.iterator();
                    while (it2.hasNext()) {
                        Uri uri3 = ((VideoDataSource) it2.next()).A07;
                        if (!C0CU.A05(uri3)) {
                            if (uri3 == null) {
                                string = "videoUri is null";
                            } else if (!"content".equals(uri3.getScheme())) {
                                string = uri3.toString();
                                if (string == null) {
                                }
                            }
                            C18960nH.A0N("MediaDownloadServiceHandler", "Called with non-http or non-content URI: %s", string);
                        }
                        Integer num3 = C0RG.A01;
                        if (num2 == num3 && C0CP.A03(uri3)) {
                            downloadedMediaA00 = new DownloadedMedia(uri3, num3);
                        } else {
                            Integer num4 = C0RG.A00;
                            String str3 = videoAttachmentData.A0K;
                            if (num2 == num4) {
                                C24750yX.A0B(str3);
                                fileA08 = A04(str3);
                            } else {
                                C24750yX.A0B(str3);
                                fileA08 = ((L9S) C273418w.A0D(this.A08)).A08(num4, str3, ".mp4");
                            }
                            if (fileA08 != null) {
                                if (num2 != num4 || !fileA08.exists()) {
                                    CallerContext callerContext = c1nl.A02;
                                    if (callerContext != null && uri3 != null) {
                                        try {
                                            C2q2 c2q2A00 = AbstractC85523yc.A00("MessengerVideoDownload", new C50272OJj(this, fileA08), new HttpGet(new URI(uri3.toString())));
                                            c2q2A00.A05 = callerContext;
                                            c2q2A00.A08 = EnumC61472qa.A0F;
                                            ((C60192oE) C273418w.A0D(this.A03)).A01(c2q2A00.A00());
                                        } catch (IOException | URISyntaxException e2) {
                                            C273418w.A06(this.A02).DBI("MediaDownloadServiceHandler", AnonymousClass001.A0e(e2.getMessage(), AnonymousClass001.A0n("Unable to write to file ")));
                                            try {
                                                A05(uri3, null, fileA08);
                                            } catch (IOException e3) {
                                                C18960nH.A0J("MediaDownloadServiceHandler", "Failed to save from video uri", e3);
                                                return OperationResult.A02(EnumC37701k2.OTHER);
                                            }
                                        }
                                    }
                                    Uri uriFromFile4 = Uri.fromFile(fileA08);
                                    C24750yX.A0C(uriFromFile4);
                                    context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile4));
                                    num3 = num4;
                                }
                                Uri uriFromFile5 = Uri.fromFile(fileA08);
                                C24750yX.A0C(uriFromFile5);
                                downloadedMediaA00 = new DownloadedMedia(uriFromFile5, num3);
                            }
                        }
                        return OperationResult.A01(downloadedMediaA00);
                    }
                }
            }
            return OperationResult.A02(EnumC37701k2.OTHER);
        }
        Bundle bundle3 = c1nl.A00;
        C30281Mz c30281Mz2 = c1nl.A03;
        DownloadPhotosParams downloadPhotosParams = (DownloadPhotosParams) bundle3.getParcelable("downloadPhotosParams");
        if (downloadPhotosParams != null && (immutableList = downloadPhotosParams.A00) != null) {
            arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                PhotoToDownload photoToDownload = (PhotoToDownload) c4ggA0e.next();
                C24750yX.A0F(photoToDownload);
                CallerContext callerContext2 = c1nl.A02;
                String str4 = photoToDownload.A03;
                if (str4 == null) {
                    str = "Called with no FBID.";
                } else {
                    boolean z2 = downloadPhotosParams.A03;
                    String strReplaceAll = A0B.matcher(str4).replaceAll("_");
                    Integer num5 = downloadPhotosParams.A01;
                    File fileA07 = A07(num5, strReplaceAll);
                    if (fileA07 == null || z2) {
                        C24750yX.A0F(strReplaceAll);
                        File fileA03 = A03(num5, strReplaceAll, "jpg");
                        if (fileA03 == null) {
                            str = "Could not create photo file for saving";
                        } else {
                            try {
                                String str5 = photoToDownload.A02;
                                if (str5 == null || (threadKey = photoToDownload.A00) == null) {
                                    Boolean bool2 = true;
                                    String str6 = (bool2.equals(photoToDownload.A01) && C18N.A1X(C1CO.A08(), 36323345876209834L)) ? "image/webp" : "image/gif";
                                    C177928Xo c177928Xo = (C177928Xo) C273418w.A0D(this.A06);
                                    C117385fT c117385fT = (C117385fT) C273418w.A0D(this.A07);
                                    C24750yX.A0G(fbUserSessionA0M, 0);
                                    C0M4 c0m4 = c117385fT.A04.A00;
                                    if (((C40691qE) C273418w.A0D(((C5R2) c0m4.get()).A00)).A05(C18M.A00(488))) {
                                        c0m4.get();
                                        i = AppLinksTransportProvider.DATAX_OUTGOING_MTU;
                                    } else {
                                        i = 4096;
                                    }
                                    ((C1CI) c177928Xo.A01.get()).A00();
                                    try {
                                        uri = (Uri) c177928Xo.A00(fbUserSessionA0M, callerContext2, str4, str6, i).get();
                                    } catch (Exception e4) {
                                        Throwables.propagateIfPossible(e4, IOException.class);
                                        th = new IOException(e4);
                                    }
                                    if (uri != null) {
                                        if (callerContext2 != null) {
                                            C183388k3 c183388k3 = (C183388k3) C273418w.A0D(this.A05);
                                            RunnableFutureC475227d runnableFutureC475227dA0A = C1E6.A0A(new AOB(fbUserSessionA0M, callerContext2, C2CD.A00(uri), c183388k3.A03, c183388k3, str4), C18N.A14(c183388k3.A02));
                                            C53972al c53972al = new C53972al();
                                            c53972al.A01 = runnableFutureC475227dA0A;
                                            C1E6.A0D(new C62922t0(c53972al, 3), runnableFutureC475227dA0A);
                                            Object objA00 = C1FZ.A00(C39337InK.A00(c53972al));
                                            if (objA00 != null) {
                                                C2D2 c2d2 = (C2D2) objA00;
                                                if (c2d2 != null) {
                                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new C54342bY((InterfaceC76753fy) c2d2.A09()));
                                                    try {
                                                        A06(this, bufferedInputStream, fileA03, C2E0.A00(((C2E4) C2E4.A04.getValue()).A01(bufferedInputStream)));
                                                        Closeables.A01(bufferedInputStream);
                                                        c2d2.close();
                                                        File fileA01 = A01(fileA03);
                                                        bool = true;
                                                        if (bool.equals(photoToDownload.A01)) {
                                                            boolean z3 = C54098Qox.A0u;
                                                            QYC.A00.A00(new C54098Qox(fileA01.getAbsolutePath()));
                                                        }
                                                        if (num5 != C0RG.A01) {
                                                            z = true;
                                                            C0MD c0md = new C0MD();
                                                            c0md.A05 = fileA01;
                                                            uriFromFile = c0md.A0A().A00().A00(context);
                                                        } else {
                                                            z = false;
                                                            uriFromFile = Uri.fromFile(fileA01);
                                                            C24750yX.A0C(uriFromFile);
                                                        }
                                                        Intent intentA08 = AnonymousClass001.A08("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                                                        intentA08.setData(uriFromFile);
                                                        if (z) {
                                                            intentA08.addFlags(1);
                                                        }
                                                        context.sendBroadcast(intentA08);
                                                        downloadedMedia = new DownloadedMedia(uriFromFile, C0RG.A00);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        Closeables.A01(bufferedInputStream);
                                                        c2d2.close();
                                                    }
                                                } else {
                                                    th = new IOException(AnonymousClass001.A0Z(uri, "Closeable reference is null. uri=", AnonymousClass001.A0k()));
                                                }
                                            } else {
                                                th = AnonymousClass001.A0O();
                                            }
                                        }
                                        throw th;
                                    }
                                    downloadedMedia = new DownloadedMedia(null, C0RG.A0C);
                                } else {
                                    File fileA00 = C41089Jby.A00(context, threadKey, str4);
                                    if (fileA00 != null) {
                                        C117285fJ c117285fJ = (C117285fJ) C273418w.A0D(this.A01);
                                        Uri uriFromFile6 = Uri.fromFile(fileA00);
                                        C24750yX.A0C(uriFromFile6);
                                        C30681Pc c30681PcA00 = C117285fJ.A00(c117285fJ, str5);
                                        try {
                                            c30681PcA00.A01.A03();
                                            String path = uriFromFile6.getPath();
                                            Preconditions.checkNotNull(path);
                                            long length = new File(path).length();
                                            Preconditions.checkState(length <= 2147483647L);
                                            byteArrayOutputStream = new ByteArrayOutputStream((int) length);
                                        } catch (Throwable unused) {
                                            C18960nH.A02(C117285fJ.class, "Crypto is not available");
                                            byteArray = null;
                                        }
                                        try {
                                            String path2 = uriFromFile6.getPath();
                                            Preconditions.checkNotNull(path2);
                                            FileInputStream fileInputStream = new FileInputStream(path2);
                                            try {
                                                C46544MEr c46544MErA00 = c30681PcA00.A00.A00(C117285fJ.A05, fileInputStream);
                                                try {
                                                    byte[] bArr = new byte[131072];
                                                    while (true) {
                                                        int i3 = c46544MErA00.read(bArr);
                                                        if (i3 == -1) {
                                                            break;
                                                        }
                                                        byteArrayOutputStream.write(bArr, 0, i3);
                                                    }
                                                    byteArray = byteArrayOutputStream.toByteArray();
                                                    c46544MErA00.close();
                                                    fileInputStream.close();
                                                    byteArrayOutputStream.close();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(fileA03);
                                                    fileOutputStream.write(byteArray);
                                                    fileOutputStream.close();
                                                } catch (Throwable th3) {
                                                    try {
                                                        c46544MErA00.close();
                                                    } catch (Throwable th4) {
                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                                    }
                                                    throw th3;
                                                }
                                            } catch (Throwable th5) {
                                                try {
                                                    fileInputStream.close();
                                                } catch (Throwable th6) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                                                }
                                                throw th5;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Throwable th8) {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th8);
                                            }
                                        }
                                    }
                                    File fileA012 = A01(fileA03);
                                    bool = true;
                                    if (bool.equals(photoToDownload.A01)) {
                                    }
                                    if (num5 != C0RG.A01) {
                                    }
                                    Intent intentA082 = AnonymousClass001.A08("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                                    intentA082.setData(uriFromFile);
                                    if (z) {
                                    }
                                    context.sendBroadcast(intentA082);
                                    downloadedMedia = new DownloadedMedia(uriFromFile, C0RG.A00);
                                }
                            } catch (IOException e5) {
                                C18960nH.A0H("MediaDownloadServiceHandler", "Unable to download to file ", e5);
                                downloadedMedia = new DownloadedMedia(null, C0RG.A0C);
                            } catch (URISyntaxException e6) {
                                C18960nH.A0H("MediaDownloadServiceHandler", "Unable to download to file ", e6);
                                downloadedMedia = new DownloadedMedia(null, C0RG.A0C);
                            } catch (Exception e7) {
                                C18960nH.A0H("MediaDownloadServiceHandler", "Unable to download to file ", e7);
                                downloadedMedia = new DownloadedMedia(null, C0RG.A0C);
                            }
                        }
                    } else {
                        Integer num6 = C0RG.A01;
                        Uri uriFromFile7 = Uri.fromFile(fileA07);
                        C24750yX.A0C(uriFromFile7);
                        downloadedMedia = new DownloadedMedia(uriFromFile7, num6);
                    }
                    arrayListA0t.add(downloadedMedia);
                    if (c30281Mz2 == null) {
                        c30281Mz2.A00(OperationResult.A07(arrayListA0t));
                    }
                }
                C18960nH.A0E("MediaDownloadServiceHandler", str);
                downloadedMedia = new DownloadedMedia(null, C0RG.A0C);
                arrayListA0t.add(downloadedMedia);
                if (c30281Mz2 == null) {
                }
            }
            return OperationResult.A07(arrayListA0t);
        }
        return OperationResult.A02(EnumC37701k2.OTHER);
    }
}
