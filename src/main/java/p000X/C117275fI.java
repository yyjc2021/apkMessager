package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cipher.jni.CipherHybrid;
import com.facebook.cipher.jni.EncryptHybrid;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.reliability.AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
import com.facebook.messaging.media.upload.common.EncryptedPhotoUploadResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117275fI {
    public boolean A00;
    public boolean A01;
    public final Context A02;
    public final C49Y A03;
    public final C0M4 A04;
    public final C117285fJ A05;
    public final C117385fT A06;
    public final C117295fK A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C104134tx A0A;
    public final C117255fF A0B;
    public final C117365fR A0C;

    public C117275fI() {
        Context contextA00 = FbInjector.A00();
        this.A02 = contextA00;
        this.A05 = (C117285fJ) AbstractC272018e.A07(contextA00, 49525);
        this.A04 = C271818c.A00(16398);
        this.A03 = (C49Y) AbstractC93734aB.A12(contextA00);
        this.A08 = AbstractC93744aC.A0G();
        this.A09 = C271818c.A00(16433);
        this.A0B = (C117255fF) C272118f.A01(132625);
        this.A07 = (C117295fK) C272118f.A01(132639);
        this.A0C = (C117365fR) C272118f.A01(49526);
        this.A06 = (C117385fT) AbstractC272018e.A05(131878);
        this.A0A = (C104134tx) C272118f.A01(49410);
    }

    public static C30333EIp A00(FbUserSession fbUserSession, MediaResource mediaResource) {
        if (!AbstractC29281Ij.A0A(mediaResource.A02())) {
            return new C30333EIp(mediaResource.A0U, null, C0RG.A0N, null, null, null);
        }
        C30333EIp c30333EIpA00 = ((C117495fe) C1C7.A04(fbUserSession, 132626)).A00(GLD.A00(mediaResource));
        return c30333EIpA00 == null ? C30333EIp.A0D : c30333EIpA00;
    }

    public static boolean A01(MediaResource mediaResource) {
        Integer numA01;
        boolean zContains = C7XD.A03.contains(mediaResource.A0R);
        if (mediaResource.A0P == C5VT.A0A && ((numA01 = GGQ.A01(mediaResource.A0G)) == null || (numA01 != C0RG.A00 && numA01 != C0RG.A01))) {
            zContains = false;
        }
        if (mediaResource.A0D == null || mediaResource.A0J == null) {
            return zContains;
        }
        return false;
    }

    public MediaResource A02(MediaResource mediaResource) {
        MediaResource mediaResourceA00;
        return (!C7XD.A02.contains(mediaResource.A0R) || (mediaResourceA00 = this.A0B.A00(mediaResource)) == null) ? mediaResource : mediaResourceA00;
    }

    public C30333EIp A03(FbUserSession fbUserSession, MediaResource mediaResource, String str, Throwable th) {
        Integer num;
        GLD gldA00 = GLD.A00(mediaResource);
        C117495fe c117495fe = (C117495fe) C1C7.A04(fbUserSession, 132626);
        C30333EIp c30333EIpA00 = c117495fe.A00(gldA00);
        if (c30333EIpA00 != null) {
            num = c30333EIpA00.A02;
            if (num == null) {
            }
            C30333EIp c30333EIp = new C30333EIp(null, null, C0RG.A0Y, num, str, th);
            c117495fe.A02(gldA00, c30333EIp);
            A06();
            return c30333EIp;
        }
        C18N.A0I(this.A08).DBI("MediaUploadManagerImpl_MISSING_UPLOAD_STATUS", "Missing status for failed media resource");
        num = C0RG.A0Y;
        C30333EIp c30333EIp2 = new C30333EIp(null, null, C0RG.A0Y, num, str, th);
        c117495fe.A02(gldA00, c30333EIp2);
        A06();
        return c30333EIp2;
    }

    public ListenableFuture A04(final FbUserSession fbUserSession, MediaResource mediaResource) {
        final MediaResource mediaResourceA02 = A02(mediaResource);
        final String str = mediaResourceA02.A0p;
        if (str != null) {
            return ((AnonymousClass469) this.A09.get()).submit(new Callable() { // from class: X.3ab
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    boolean z;
                    InputStream fileInputStream;
                    C117285fJ c117285fJ = this.A05;
                    Uri uri = mediaResourceA02.A0G;
                    C30681Pc c30681PcA00 = C117285fJ.A00(c117285fJ, str);
                    try {
                        c30681PcA00.A01.A03();
                        z = true;
                    } catch (Throwable unused) {
                        z = false;
                    }
                    if (!z) {
                        return null;
                    }
                    Context context = c117285fJ.A01;
                    File fileA0F = AnonymousClass001.A0F(context.getFilesDir(), AbstractC10760Rg.A0W("attachement", System.currentTimeMillis()));
                    if (C0CP.A04(uri)) {
                        C4AG c4agA0A = ((C2DT) c117285fJ.A02.get()).A0A(C2F8.A01(uri).A04(), CallerContext.A07(context.getClass()));
                        try {
                            C2D2 c2d2 = (C2D2) C1FZ.A00(C39337InK.A00(c4agA0A));
                            if (c2d2 == null) {
                                throw AnonymousClass001.A0P("Failed to download image request. Network might be down.");
                            }
                            int size = ((InterfaceC76753fy) c2d2.A09()).size();
                            byte[] bArr = new byte[size];
                            try {
                                ((InterfaceC76753fy) c2d2.A09()).read(0, bArr, 0, size);
                                c2d2.close();
                                fileInputStream = new ByteArrayInputStream(bArr);
                            } catch (Throwable th) {
                                c2d2.close();
                                throw th;
                            }
                        } finally {
                            c4agA0A.AGF();
                        }
                    } else {
                        String path = uri.getPath();
                        Preconditions.checkNotNull(path);
                        fileInputStream = new FileInputStream(path);
                    }
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileA0F));
                        try {
                            C1O7 c1o7 = C117285fJ.A05;
                            C30691Pd c30691Pd = c30681PcA00.A00;
                            c30691Pd.A01.A03();
                            CipherHybrid cipherHybrid = new CipherHybrid((byte) 2, c30691Pd.A00);
                            byte[] bArr2 = c1o7.A00;
                            EncryptHybrid encryptHybridCreateEncrypt = cipherHybrid.createEncrypt(bArr2, 0, bArr2.length);
                            bufferedOutputStream.write(encryptHybridCreateEncrypt.start());
                            C38J c38j = new C38J(bufferedOutputStream);
                            c38j.A00 = encryptHybridCreateEncrypt;
                            c38j.A01 = new byte[128];
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            try {
                                byte[] bArr3 = new byte[131072];
                                while (true) {
                                    int i = fileInputStream.read(bArr3);
                                    if (i == -1) {
                                        Uri uriFromFile = Uri.fromFile(fileA0F);
                                        c38j.close();
                                        bufferedOutputStream.close();
                                        fileInputStream.close();
                                        return uriFromFile;
                                    }
                                    c38j.write(bArr3, 0, i);
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                            throw th2;
                        } finally {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th);
                        }
                    }
                }
            });
        }
        throw AnonymousClass001.A0P("Encryption key is null but encryption was requested");
    }

    public ListenableFuture A05(FbUserSession fbUserSession, MediaResource mediaResource) {
        C30333EIp c30333EIpA00 = A00(fbUserSession, mediaResource);
        C117415fW c117415fW = (C117415fW) C1C7.A04(fbUserSession, 132621);
        synchronized (c117415fW) {
            GLD gldA00 = GLD.A00(mediaResource);
            if (!C117415fW.A00(c117415fW, gldA00).isEmpty()) {
                String str = mediaResource.A10;
                if (!Platform.stringIsNullOrEmpty(str)) {
                    c117415fW.A01.Cjv(gldA00, str);
                    c117415fW.A00.Cjv(str, gldA00);
                }
            }
        }
        Integer num = c30333EIpA00.A03;
        Integer num2 = C0RG.A0N;
        if (num == num2) {
            this.A07.A07(fbUserSession, mediaResource);
            this.A0C.A01(mediaResource);
            return new C1FJ(new C30333EIp(c30333EIpA00.A00, null, num2, null, null, null));
        }
        if (num != C0RG.A01) {
            return null;
        }
        this.A07.A06(fbUserSession, mediaResource);
        return c30333EIpA00.A01;
    }

    public void A06() {
        C18N.A14(this.A04).execute(new HA7(this));
    }

    public void A07(FbUserSession fbUserSession, MediaResource mediaResource, C30333EIp c30333EIp) {
        ((C117495fe) C1C7.A04(fbUserSession, 132626)).A02(GLD.A00(mediaResource), c30333EIp);
        A06();
    }

    public void A08(FbUserSession fbUserSession, MediaResource mediaResource, Integer num, Integer num2) {
        C0NH c0nhA0I;
        String str;
        GLD gldA00 = GLD.A00(mediaResource);
        C117495fe c117495fe = (C117495fe) C1C7.A04(fbUserSession, 132626);
        C30333EIp c30333EIpA00 = c117495fe.A00(gldA00);
        if (c30333EIpA00 == null) {
            c0nhA0I = C18N.A0I(this.A08);
            str = "Missing status for in progress media resource";
        } else {
            ListenableFuture listenableFuture = c30333EIpA00.A01;
            if (listenableFuture != null) {
                c117495fe.A02(gldA00, C7VY.A00(c30333EIpA00.A00, listenableFuture, num, num2));
                A06();
                return;
            } else {
                c0nhA0I = C18N.A0I(this.A08);
                str = "Missing status future for in progress media resource";
            }
        }
        c0nhA0I.DBI("MediaUploadManagerImpl_MISSING_UPLOAD_STATUS", str);
    }

    public void A09(MediaResource mediaResource) {
        Intent intentA08 = AnonymousClass001.A08("EncryptedAttachmentUploadStatusAction");
        String str = mediaResource.A10;
        if (str == null) {
            str = "";
        }
        Uri uri = mediaResource.A0G;
        Integer num = C0RG.A01;
        EncryptedPhotoUploadResult encryptedPhotoUploadResult = new EncryptedPhotoUploadResult();
        encryptedPhotoUploadResult.A05 = str;
        encryptedPhotoUploadResult.A00 = uri;
        encryptedPhotoUploadResult.A01 = num;
        encryptedPhotoUploadResult.A03 = null;
        encryptedPhotoUploadResult.A06 = null;
        encryptedPhotoUploadResult.A04 = null;
        encryptedPhotoUploadResult.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        intentA08.putExtra("EncryptedAttachmentUploadStatusKey", encryptedPhotoUploadResult);
        this.A03.Cur(intentA08);
    }

    public boolean A0A(FbUserSession fbUserSession, MediaResource mediaResource, MediaUploadResult mediaUploadResult, SettableFuture settableFuture) {
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T;
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T2;
        C104134tx c104134tx = this.A0A;
        String str = mediaResource.A10;
        MediaResource mediaResourceA02 = A02(mediaResource);
        synchronized (c104134tx) {
            if (!AbstractC29281Ij.A0A(str) && C104134tx.A03(c104134tx) && (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T2 = AbstractC93754aD.A0T(c104134tx, str)) != null) {
                aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T2.sizeInBytesOfSubAttachments += (int) mediaResourceA02.A07;
                C104134tx.A02(c104134tx);
            }
        }
        if (mediaUploadResult != null) {
            synchronized (c104134tx) {
                String str2 = mediaUploadResult.A0A;
                if (!AbstractC29281Ij.A0A(str2) && C104134tx.A03(c104134tx) && (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T = AbstractC93754aD.A0T(c104134tx, str2)) != null) {
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.sizeInBytesOfSubAttachments = (int) (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.sizeInBytesOfSubAttachments + mediaUploadResult.A05);
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.downsizedWidth = mediaUploadResult.A02;
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.downsizedHeight = mediaUploadResult.A01;
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.transcodedBitrate = mediaUploadResult.A04;
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.mediaFbId = mediaUploadResult.A08;
                    C104134tx.A02(c104134tx);
                }
            }
            if (C183888l0.A01(mediaResource)) {
                Intent intentA08 = AnonymousClass001.A08("EncryptedAttachmentUploadStatusAction");
                if (str == null) {
                    str = "";
                }
                String str3 = mediaUploadResult.A08;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = mediaUploadResult.A07;
                if (str4 == null) {
                    str4 = "";
                }
                Uri uri = mediaResource.A0G;
                byte[] bArr = mediaUploadResult.A0H;
                Long lValueOf = Long.valueOf(mediaUploadResult.A05);
                Preconditions.checkNotNull(lValueOf);
                Integer num = C0RG.A00;
                EncryptedPhotoUploadResult encryptedPhotoUploadResult = new EncryptedPhotoUploadResult();
                encryptedPhotoUploadResult.A05 = str;
                encryptedPhotoUploadResult.A00 = uri;
                encryptedPhotoUploadResult.A01 = num;
                encryptedPhotoUploadResult.A03 = str3;
                encryptedPhotoUploadResult.A06 = bArr;
                encryptedPhotoUploadResult.A04 = str4;
                encryptedPhotoUploadResult.A02 = lValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                intentA08.putExtra("EncryptedAttachmentUploadStatusKey", encryptedPhotoUploadResult);
                this.A03.Cur(intentA08);
            }
        }
        C30333EIp c30333EIp = new C30333EIp(mediaUploadResult, null, C0RG.A0N, null, null, null);
        C5VO c5vo = mediaResource.A0R;
        if (c5vo != null && c5vo != C5VO.A0B && c5vo != C5VO.A0C) {
            GLD gldA00 = GLD.A00(mediaResource);
            C117495fe c117495fe = (C117495fe) C1C7.A04(fbUserSession, 132626);
            synchronized (c117495fe) {
                C30333EIp c30333EIpA00 = c117495fe.A00(gldA00);
                if (c30333EIpA00 != null && c30333EIpA00.A03 == c30333EIp.A03) {
                    A00(fbUserSession, mediaResource);
                    this.A0C.A01(mediaResource);
                    return false;
                }
                c117495fe.A02(gldA00, c30333EIp);
                A06();
            }
        }
        if (mediaUploadResult == null || !mediaUploadResult.A0C) {
            this.A07.A07(fbUserSession, mediaResource);
        }
        this.A03.Cur(AnonymousClass001.A08("com.facebook.orca.media.upload.MEDIA_UPLOAD_STATUS_CHANGED"));
        settableFuture.set(c30333EIp);
        return true;
    }
}
