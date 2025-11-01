package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.media.upload.apis.ResumableUploadCallableFactory;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.NmI */
/* loaded from: classes9.dex */
public final class C49333NmI implements C4G0, InterfaceC50454OTk {
    public static final ImmutableSet A05 = ImmutableSet.A06("media_upload", "photo_upload", "photo_upload_parallel", "photo_upload_hires", "photo_upload_hires_parallel");
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public MWC A03;
    public N3R A04;

    @Override // p000X.InterfaceC50454OTk
    public synchronized boolean AEC(FbUserSession fbUserSession, String str) {
        return this.A04.A01(str);
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws Exception {
        MediaUploadResult mediaUploadResult;
        Integer num;
        MYH myh;
        File file;
        L9O l9o;
        String scheme;
        String authority;
        MXG mxg;
        String scheme2;
        String str;
        long jLongValue;
        Integer num2;
        Integer num3;
        String str2 = c1nl.A06;
        if (!A05.contains(str2)) {
            throw AbstractC10760Rg.A04("Unknown operation type: ", str2);
        }
        String str3 = c1nl.A05;
        if (str3 != null) {
            N3R n3r = this.A04;
            if (n3r.A03(str3)) {
                Bundle bundle = c1nl.A00;
                MediaResource mediaResource = (MediaResource) bundle.getParcelable("mediaResource");
                H9G h9g = (H9G) bundle.getSerializable(ECE.A00(82));
                long j = bundle.getLong(AbstractC93724aA.A00(299));
                if (h9g == null) {
                    if (mediaResource == null) {
                        throw AnonymousClass001.A0L("MediaResource is required but was null");
                    }
                    MFN mfn = MFN.UPLOAD;
                    this.A02.get();
                    h9g = new H9G(mfn, C5fG.A00(mediaResource), "", false);
                } else if (mediaResource == null) {
                    throw AnonymousClass001.A0L("MediaResource is required but was null");
                }
                MWC mwc = this.A03;
                C105094wT c105094wT = (C105094wT) C273418w.A0D(mwc.A0B);
                String str4 = mediaResource.A10;
                String strA01 = c105094wT.A01(4, str4);
                AtomicReference atomicReference = new AtomicReference();
                C117295fK c117295fK = mwc.A0H;
                c117295fK.A0A(mediaResource);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                MediaResource mediaResource2 = mediaResource.A0S;
                C18N.A1R(arrayListA0t, mediaResource2 != null ? mediaResource2.A07 : 0L);
                long j2 = mediaResource.A07;
                C18N.A1R(arrayListA0t, j2);
                int i = mediaResource.A00;
                C18N.A1R(arrayListA0t, i);
                int i2 = mediaResource.A04;
                C18N.A1R(arrayListA0t, i2);
                int i3 = mediaResource.A03;
                C18N.A1R(arrayListA0t, i3);
                C18N.A1R(arrayListA0t, mediaResource.A08);
                ((GDN) C273418w.A0D(mwc.A09)).A00(mwc.A01, mediaResource);
                if (strA01 != null) {
                    ((C105094wT) C273418w.A0D(mwc.A0B)).A06(strA01, arrayListA0t, 4, 1109);
                }
                long jA0B = C18N.A0B(C1CO.A08(), 36592614556632079L);
                C273418w.A0G(mwc.A0A);
                long jMin = 10;
                MediaUploadResult mediaUploadResult2 = null;
                int i4 = 0;
                while (true) {
                    try {
                        try {
                            num = C0RG.A01;
                            myh = mwc.A0E;
                            if (!myh.A06.A00(mediaResource)) {
                                long jA01 = j2;
                                if (j2 == 0) {
                                    jA01 = ((L9O) myh.A04.get()).A01(mediaResource.A0G);
                                }
                                if (jA01 != 0) {
                                    switch (mediaResource.A0R.ordinal()) {
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                            num = C0RG.A00;
                                            break;
                                    }
                                }
                            }
                            String strA02 = mediaResource.A02();
                            if (!Platform.stringIsNullOrEmpty(strA02) && !strA02.equals(ConstantsKt.CAMERA_ID_FRONT) && num != (num3 = C0RG.A00)) {
                                C273418w.A06(mwc.A06).DBR("MediaUploadServiceHelper_wrong_upload_method", AbstractC10760Rg.A0k("Upload method ", num.intValue() != 0 ? "UN_SPECIFIED" : "Resumable", " does not support update with fbid"));
                                num = num3;
                            }
                            if (mediaResource.A0V != null && num != (num2 = C0RG.A00)) {
                                num = num2;
                            }
                        } catch (CancellationException e) {
                            C273418w.A0C(((GDN) C273418w.A0D(mwc.A09)).A01).markerEnd(481241037, C18P.A06(str4), (short) 4);
                            c117295fK.A0H(mediaResource, (Map) atomicReference.get(), i4);
                            if (strA01 == null) {
                                throw e;
                            }
                            ((C105094wT) C273418w.A0D(mwc.A0B)).A06(strA01, null, 4, 1111);
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        mediaUploadResult = mediaUploadResult2;
                    }
                    if (num.intValue() != 0) {
                        C65532xw c65532xw = new C65532xw();
                        C863740i c863740i = new C863740i();
                        c863740i.A02 = new C49519Nps(mwc, mediaResource);
                        c863740i.A03 = c65532xw;
                        mwc.A0E.A00(c863740i, mediaResource);
                        ListenableFuture listenableFutureSubmit = ECH.A0p(mwc.A07).submit(new HGI(5, mediaResource, c863740i, mwc));
                        do {
                            try {
                                mediaUploadResult = new MediaUploadResult((String) listenableFutureSubmit.get(50L, TimeUnit.MILLISECONDS));
                            } catch (TimeoutException unused) {
                            }
                        } while (!mwc.A0I.A00(str3));
                        c65532xw.A01();
                        throw new CancellationException();
                    }
                    try {
                        C0M4 c0m4 = myh.A04;
                        L9O l9o2 = (L9O) c0m4.get();
                        Uri uri = mediaResource.A0G;
                        Integer num4 = C0RG.A00;
                        L9Q l9qA02 = l9o2.A02(uri, num4);
                        try {
                            file = l9qA02.A00;
                            Preconditions.checkNotNull(file, "Unable to retrieve the object file.");
                            l9o = (L9O) c0m4.get();
                            Preconditions.checkNotNull(file, "Unable to retrieve the object file.");
                            Preconditions.checkState(file.exists(), "The file is not present! (!exists)");
                        } catch (Throwable th) {
                            l9qA02.A00();
                            throw th;
                        }
                        if (file.length() <= 0) {
                            long jA012 = uri != null ? l9o.A01(uri) : 0L;
                            String authority2 = null;
                            if (uri != null) {
                                scheme = uri.getScheme();
                                authority = uri.getAuthority();
                            } else {
                                scheme = null;
                                authority = null;
                            }
                            MXG mxg2 = new MXG();
                            mxg2.A00 = jA012;
                            mxg2.A02 = scheme;
                            mxg2.A01 = authority;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (mediaResource2 != null) {
                                Uri uri2 = mediaResource2.A0G;
                                long jA013 = l9o.A01(uri2);
                                if (uri2 != null) {
                                    scheme2 = uri2.getScheme();
                                    authority2 = uri2.getAuthority();
                                } else {
                                    scheme2 = null;
                                }
                                mxg = new MXG();
                                mxg.A00 = jA013;
                                mxg.A02 = scheme2;
                                mxg.A01 = authority2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                mxg = null;
                            }
                            long jA07 = C05E.A01().A07(num4);
                            boolean z = l9qA02.A01;
                            MML mml = new MML();
                            mml.mMediaDataToUpload = mxg2;
                            mml.mOriginalMediaData = mxg;
                            mml.mAvailableBytes = jA07;
                            mml.mIsTemporaryFile = z;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            throw mml;
                        }
                        C48257My9 c48257My9 = new C48257My9();
                        Map map = c48257My9.A00;
                        atomicReference.set(map);
                        c48257My9.A00(num4);
                        map.put("media_size", Long.toString(file.length()));
                        L7E l7e = AbstractC69333Fi.A00;
                        C101564oY c101564oY = new C101564oY(file);
                        L78 l78A00 = l7e.A00();
                        MF3 mf3 = new MF3();
                        Preconditions.checkNotNull(l78A00);
                        mf3.A00 = l78A00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c101564oY.A01(mf3);
                        String strA0Z = AbstractC10760Rg.A0Z(l78A00.A03().toString(), str4);
                        synchronized (myh) {
                            try {
                                InterfaceC50553OYf interfaceC50553OYf = myh.A09;
                                str = (String) interfaceC50553OYf.AsH(strA0Z);
                                if (str == null) {
                                    interfaceC50553OYf.Cju(strA0Z, strA0Z);
                                    str = strA0Z;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        c48257My9.A00(num);
                        int i5 = C183888l0.A03(mediaResource) ? myh.A01 : myh.A00;
                        C46906MVt c46906MVt = myh.A07;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ListenableFuture listenableFutureSubmit2 = null;
                        C65532xw c65532xw2 = new C65532xw();
                        myh.A03.get();
                        myh.A05.get();
                        long jMin2 = 10;
                        C863740i c863740i2 = new C863740i();
                        myh.A00(c863740i2, mediaResource);
                        c48257My9.A00(C0RG.A0C);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if (listenableFutureSubmit2 == null || listenableFutureSubmit2.isDone()) {
                                c863740i2.A02 = new C49520Npt(c46906MVt, mediaResource, str, file.length());
                                c863740i2.A03 = c65532xw2;
                                C49021NfA c49021NfA = c46906MVt.A07;
                                synchronized (c49021NfA) {
                                    try {
                                        InterfaceC50553OYf interfaceC50553OYf2 = c49021NfA.A03;
                                        Long lValueOf = (Long) interfaceC50553OYf2.AsH(str);
                                        if (lValueOf == null && C49021NfA.A00(c49021NfA)) {
                                            jLongValue = 0;
                                            try {
                                                byte[] resourceToMemory = c49021NfA.A00.readResourceToMemory(str);
                                                lValueOf = resourceToMemory == null ? 0L : Long.valueOf(C2L7.A00(resourceToMemory));
                                                interfaceC50553OYf2.Cju(str, lValueOf);
                                                jLongValue = lValueOf.longValue();
                                            } catch (Exception e3) {
                                                C18N.A0I(c49021NfA.A02).softReport("ResumableUploadCache_disk_cache_fetch_failed cd_v2", e3);
                                            }
                                        } else {
                                            jLongValue = lValueOf.longValue();
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                    if (i4 < jA0B && ((C117485fd) C273418w.A0D(mwc.A08)).A02(e)) {
                                        i4++;
                                        Thread.sleep(jMin);
                                        jMin = Math.min(jMin << 1, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                                        mediaUploadResult2 = mediaUploadResult;
                                    }
                                }
                                boolean zA1O = AnonymousClass001.A1O((jLongValue > 0L ? 1 : (jLongValue == 0L ? 0 : -1)));
                                ResumableUploadCallableFactory resumableUploadCallableFactory = c46906MVt.A06;
                                OqL oqL = new OqL(0, false);
                                C46903MVp c46903MVp = new C46903MVp();
                                c46903MVp.A07 = str;
                                c46903MVp.A02 = c863740i2;
                                c46903MVp.A06 = file;
                                c46903MVp.A05 = mediaResource;
                                c46903MVp.A03 = h9g;
                                c46903MVp.A04 = c48257My9;
                                c46903MVp.A01 = oqL;
                                c46903MVp.A08 = zA1O;
                                c46903MVp.A00 = j;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                listenableFutureSubmit2 = ((AnonymousClass469) c46906MVt.A03.get()).submit(new OHO(c46903MVp, resumableUploadCallableFactory));
                                if (listenableFutureSubmit2 == null) {
                                    throw AnonymousClass001.A0P("No upload started");
                                }
                                l9qA02.A00();
                                throw th;
                            }
                            do {
                                try {
                                    C46904MVq c46904MVq = (C46904MVq) listenableFutureSubmit2.get(100L, TimeUnit.MILLISECONDS);
                                    c48257My9.A00(C0RG.A0j);
                                    if (c46904MVq == null) {
                                        throw AnonymousClass001.A0P("Server response is not available");
                                    }
                                    String str5 = c46904MVq.A03;
                                    C49021NfA c49021NfA2 = c46906MVt.A07;
                                    synchronized (c49021NfA2) {
                                        try {
                                            c49021NfA2.A03.BUV(str);
                                            if (C49021NfA.A00(c49021NfA2)) {
                                                try {
                                                    c49021NfA2.A00.remove(str);
                                                } catch (Exception e4) {
                                                    C18N.A0I(c49021NfA2.A02).softReport("ResumableUploadCache_disk_cache_remove_failed cd_v2", e4);
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                    c48257My9.A00(C0RG.A0u);
                                    L7E l7e2 = C1J8.A00;
                                    C101564oY c101564oY2 = new C101564oY(file);
                                    L78 l78A002 = l7e2.A00();
                                    MF3 mf32 = new MF3();
                                    Preconditions.checkNotNull(l78A002);
                                    mf32.A00 = l78A002;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c101564oY2.A01(mf32);
                                    byte[] bArrA06 = l78A002.A03().A06();
                                    String str6 = c46904MVq.A02;
                                    long length = file.length();
                                    boolean z2 = mediaResource.A14;
                                    boolean z3 = c46904MVq.A07;
                                    boolean z4 = c46904MVq.A08;
                                    int i7 = c46904MVq.A00;
                                    String str7 = c46904MVq.A01;
                                    boolean z5 = c46904MVq.A05;
                                    boolean z6 = c46904MVq.A06;
                                    String str8 = c46904MVq.A04;
                                    boolean zA1W = C18O.A1W(h9g.mUploadType, MFN.PRE_UPLOAD);
                                    C24750yX.A0G(bArrA06, 2);
                                    mediaUploadResult = new MediaUploadResult();
                                    mediaUploadResult.A00 = -1.0d;
                                    if (bArrA06.length != 32) {
                                        throw C18N.A0k();
                                    }
                                    mediaUploadResult.A08 = str5;
                                    mediaUploadResult.A0H = bArrA06;
                                    mediaUploadResult.A07 = str6;
                                    mediaUploadResult.A05 = length;
                                    mediaUploadResult.A01 = i;
                                    mediaUploadResult.A02 = i2;
                                    mediaUploadResult.A04 = i3;
                                    mediaUploadResult.A0B = z2;
                                    mediaUploadResult.A00 = -1.0d;
                                    mediaUploadResult.A0F = z3;
                                    mediaUploadResult.A0G = z4;
                                    mediaUploadResult.A03 = i7;
                                    mediaUploadResult.A06 = str7;
                                    mediaUploadResult.A0E = z5;
                                    mediaUploadResult.A0D = z6;
                                    mediaUploadResult.A0A = str4;
                                    mediaUploadResult.A09 = str8;
                                    mediaUploadResult.A0C = zA1W;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    l9qA02.A00();
                                } catch (TimeoutException unused2) {
                                } catch (Exception e5) {
                                    String message = e5.getMessage();
                                    String message2 = "";
                                    if (message == null) {
                                        message = "";
                                    }
                                    if (e5.getCause() != null && e5.getCause().getMessage() != null) {
                                        message2 = e5.getCause().getMessage();
                                    }
                                    map.put("upload_fail_exception", message);
                                    map.put("upload_fail_cause", message2);
                                    if (!c46906MVt.A05.A02(e5)) {
                                        throw e5;
                                    }
                                    NNH nnh = c46906MVt.A04;
                                    C24750yX.A0G(c46906MVt.A01, 0);
                                    String strA012 = NNH.A01(nnh);
                                    synchronized (nnh) {
                                        try {
                                            NNH.A00(nnh, strA012).A04(MGY.A03);
                                            Thread.sleep(jMin2);
                                            jMin2 = Math.min(jMin2 << 1, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                                        } catch (Throwable th5) {
                                            throw th5;
                                        }
                                    }
                                }
                            } while (!c46906MVt.A09.A00(str3));
                            c48257My9.A00(C0RG.A0Y);
                            c65532xw2.A01();
                            throw new CancellationException();
                        }
                        c48257My9.A00(C0RG.A0N);
                        throw new TimeoutException("Uploading media failed due to time out");
                    } catch (Throwable th6) {
                        throw th6;
                    }
                    try {
                        c117295fK.A0C(mediaResource, mediaUploadResult, mediaUploadResult.A08, (Map) atomicReference.get(), i4);
                        ((GDN) C273418w.A0D(mwc.A09)).A02(str4);
                        if (strA01 != null) {
                            ((C105094wT) C273418w.A0D(mwc.A0B)).A06(strA01, null, 4, 1110);
                        }
                        mwc.A0C.A07(mediaUploadResult.A0F, str4);
                        if (!n3r.A02(str3)) {
                            throw new CancellationException();
                        }
                        C49Y c49y = (C49Y) this.A01.get();
                        Intent intentA08 = AnonymousClass001.A08(AbstractC93724aA.A00(138));
                        intentA08.putExtra("resource", mediaResource);
                        intentA08.putExtra("upload_result", mediaUploadResult);
                        c49y.Cur(intentA08);
                        return OperationResult.A05(mediaUploadResult);
                    } catch (Exception e6) {
                        e = e6;
                    }
                }
                c117295fK.A0D(mediaResource, mediaUploadResult, e, (Map) atomicReference.get(), i4);
                ((GDN) C273418w.A0D(mwc.A09)).A01(str4);
                if (strA01 != null) {
                    ((C105094wT) C273418w.A0D(mwc.A0B)).A06(strA01, null, 4, 1111);
                }
                mwc.A0C.A07(mediaUploadResult != null ? mediaUploadResult.A0F : false, str4);
                throw e;
            }
        }
        throw new CancellationException();
    }
}
