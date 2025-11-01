package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.media.MediaExtractor;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.media.transcode.video.VideoEditConfig;
import com.facebook.media.transcode.video.VideoTranscodeParameters;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.client.HttpResponseException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NjL implements CallerContextable {
    public static final CallerContext A0N = CallerContext.A08(C49335NmK.class, "video_transcode_upload");
    public static final String __redex_internal_original_name = "VideoSegmentTranscodeUploadOperation";
    public Context A00;
    public MediaResource A01;
    public String A02;
    public boolean A05;
    public final Context A06;
    public final C0M4 A0E;
    public final FbUserSession A0L;
    public final C0M4 A07 = C271818c.A00(65736);
    public final C0M4 A09 = C271818c.A00(16437);
    public final C0M4 A0A = C271818c.A00(132668);
    public final C0M4 A08 = C271918d.A00(164265);
    public final C0M4 A0D = C271918d.A00(132665);
    public final C0M4 A0G = C271918d.A00(132650);
    public final C0M4 A0F = C271818c.A00(114781);
    public final C0M4 A0H = C271818c.A00(114958);
    public final C0M4 A0B = C271818c.A00(132639);
    public final C34895GhA A0M = new C34895GhA();
    public final C49458Noe A0I = new C49458Noe();
    public final LinkedList A0J = C18N.A11();
    public final Set A0K = AnonymousClass001.A0x();
    public String A03 = "";
    public final C0M4 A0C = C271918d.A00(132624);
    public List A04 = AnonymousClass001.A0t();

    public NjL(Context context, FbUserSession fbUserSession, MediaResource mediaResource) {
        this.A0L = fbUserSession;
        this.A06 = context;
        this.A0E = AbstractC22352AkD.A0J(context, 132664);
        this.A00 = context;
        this.A01 = mediaResource;
    }

    public static void A00(NjL njL, Map map) {
        Mz5 mz5 = (Mz5) njL.A0G.get();
        map.put("upload_result", ConstantsKt.CAMERA_ID_FRONT);
        map.put("upload_exception", "Upload failed at end stage");
        C2R7 c2r7 = new C2R7("messenger_parallel_transcode_upload");
        C2R7.A03(c2r7, map, false);
        C45072LNp.A00((C35291fi) mz5.A01.get()).A03(c2r7);
    }

    public static void A01(NjL njL, Map map, CountDownLatch countDownLatch) {
        try {
            countDownLatch.await(30L, TimeUnit.MINUTES);
            List list = njL.A04;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
            njL.A0B.get();
            list.get(0);
            throw AnonymousClass001.A0R("mediaItem");
        } catch (HttpResponseException e) {
            C18960nH.A08(NjL.class, "Upload failed with at end stage with sessionId %s and streamId %s. Error: %s, Status Code: %s", e, njL.A02, njL.A03, e.getMessage(), AbstractC10760Rg.A0D(e.getStatusCode(), ""));
            if (e.getStatusCode() != 400) {
                return;
            }
            A00(njL, map);
            throw e;
        } catch (Exception e2) {
            C18960nH.A08(NjL.class, "Upload failed with at end stage with sessionId %s and streamId %s", e2, njL.A02, njL.A03);
            A00(njL, map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x020d A[Catch: all -> 0x0312, LOOP:0: B:75:0x0207->B:77:0x020d, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:11:0x005c, B:13:0x00a0, B:15:0x00a4, B:17:0x00ac, B:19:0x00d4, B:21:0x00f4, B:22:0x00fd, B:24:0x010a, B:26:0x011b, B:28:0x011f, B:29:0x0123, B:30:0x0125, B:32:0x012b, B:35:0x013b, B:38:0x0145, B:95:0x02f9, B:42:0x0151, B:45:0x0157, B:62:0x018c, B:48:0x015d, B:54:0x016f, B:55:0x017c, B:58:0x0184, B:94:0x02f5, B:63:0x0194, B:65:0x019e, B:67:0x01b7, B:69:0x01c9, B:70:0x01cf, B:73:0x01e6, B:72:0x01de, B:74:0x01f8, B:75:0x0207, B:77:0x020d, B:78:0x0225, B:80:0x0275, B:81:0x027c, B:83:0x0289, B:84:0x028f, B:86:0x029f, B:87:0x02aa, B:88:0x02b4, B:89:0x02b5, B:91:0x02d0, B:93:0x02dc, B:96:0x02fa, B:7:0x0018, B:9:0x0042, B:10:0x0046), top: B:102:0x0003, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0275 A[Catch: all -> 0x0312, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:11:0x005c, B:13:0x00a0, B:15:0x00a4, B:17:0x00ac, B:19:0x00d4, B:21:0x00f4, B:22:0x00fd, B:24:0x010a, B:26:0x011b, B:28:0x011f, B:29:0x0123, B:30:0x0125, B:32:0x012b, B:35:0x013b, B:38:0x0145, B:95:0x02f9, B:42:0x0151, B:45:0x0157, B:62:0x018c, B:48:0x015d, B:54:0x016f, B:55:0x017c, B:58:0x0184, B:94:0x02f5, B:63:0x0194, B:65:0x019e, B:67:0x01b7, B:69:0x01c9, B:70:0x01cf, B:73:0x01e6, B:72:0x01de, B:74:0x01f8, B:75:0x0207, B:77:0x020d, B:78:0x0225, B:80:0x0275, B:81:0x027c, B:83:0x0289, B:84:0x028f, B:86:0x029f, B:87:0x02aa, B:88:0x02b4, B:89:0x02b5, B:91:0x02d0, B:93:0x02dc, B:96:0x02fa, B:7:0x0018, B:9:0x0042, B:10:0x0046), top: B:102:0x0003, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02fa A[Catch: all -> 0x0312, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:11:0x005c, B:13:0x00a0, B:15:0x00a4, B:17:0x00ac, B:19:0x00d4, B:21:0x00f4, B:22:0x00fd, B:24:0x010a, B:26:0x011b, B:28:0x011f, B:29:0x0123, B:30:0x0125, B:32:0x012b, B:35:0x013b, B:38:0x0145, B:95:0x02f9, B:42:0x0151, B:45:0x0157, B:62:0x018c, B:48:0x015d, B:54:0x016f, B:55:0x017c, B:58:0x0184, B:94:0x02f5, B:63:0x0194, B:65:0x019e, B:67:0x01b7, B:69:0x01c9, B:70:0x01cf, B:73:0x01e6, B:72:0x01de, B:74:0x01f8, B:75:0x0207, B:77:0x020d, B:78:0x0225, B:80:0x0275, B:81:0x027c, B:83:0x0289, B:84:0x028f, B:86:0x029f, B:87:0x02aa, B:88:0x02b4, B:89:0x02b5, B:91:0x02d0, B:93:0x02dc, B:96:0x02fa, B:7:0x0018, B:9:0x0042, B:10:0x0046), top: B:102:0x0003, inners: #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Future A02(FbUserSession fbUserSession) {
        MediaItem mediaItem;
        CountDownLatch countDownLatch;
        Iterator it;
        Map mapA1D;
        boolean z;
        EFY efyAT6;
        MediaResource mediaResource = this.A01;
        Preconditions.checkNotNull(mediaResource);
        String string = C5VO.A0I.toString();
        String str = mediaResource.A0y;
        if (string.equals(str)) {
            mediaItem = null;
        } else {
            QlH qlH = new QlH();
            long j = mediaResource.A09;
            qlH.A06(Long.toString(j));
            qlH.A0E = PeB.A04;
            qlH.A04(mediaResource.A0G);
            qlH.A05(AbstractC47167MdX.A00(str));
            qlH.A08 = mediaResource.A04;
            qlH.A05 = mediaResource.A00;
            Uri uri = mediaResource.A0E;
            qlH.A0V = uri != null ? uri.toString() : null;
            qlH.A0D = mediaResource.A08;
            qlH.A0A = mediaResource.A06;
            qlH.A0C = j;
            mediaItem = new MediaItem(new MediaData(qlH));
        }
        Preconditions.checkNotNull(mediaItem);
        VideoTranscodeParameters videoTranscodeParameters = new VideoTranscodeParameters();
        ImmutableList immutableListA0c = C18N.A0c();
        RectF rectF = mediaResource.A0C;
        C24750yX.A0G(rectF, 0);
        int i = mediaResource.A02;
        int i2 = mediaResource.A01;
        boolean zA07 = C5VN.A07(mediaResource);
        boolean z2 = mediaResource.A18;
        VideoEditConfig videoEditConfig = new VideoEditConfig();
        videoEditConfig.A05 = AnonymousClass001.A0t();
        videoEditConfig.A06 = zA07;
        videoEditConfig.A03 = i;
        videoEditConfig.A02 = i2;
        videoEditConfig.A01 = 0;
        videoEditConfig.A07 = z2;
        videoEditConfig.A04 = rectF;
        videoEditConfig.A05 = immutableListA0c;
        videoEditConfig.A00 = 0.0f;
        videoTranscodeParameters.A02 = videoEditConfig;
        List list = this.A04;
        if (list.isEmpty()) {
            Uri uri2 = mediaResource.A0G;
            if (uri2 != null) {
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(this.A06, uri2, (Map<String, String>) null);
                    mediaExtractor.selectTrack(((C53894QiA) this.A0H.get()).A01(mediaExtractor).A00);
                    mediaExtractor.seekTo(1000L, 1);
                    long sampleTime = mediaExtractor.getSampleTime() / 1000;
                    if (sampleTime > 0) {
                        videoTranscodeParameters.A00 = Math.min((int) (((InterfaceC55713RnE) this.A0F.get()).AT6(uri2).A0D / Math.max(sampleTime, 6000L)), 10);
                    }
                } catch (Exception e) {
                    C18960nH.A08(NjL.class, "Failed to set number of segments hint", e, new Object[0]);
                }
            }
            C46857MTc c46857MTc = (C46857MTc) this.A0E.get();
            C24750yX.A0G(fbUserSession, 0);
            if (mediaItem == null) {
                throw AnonymousClass001.A0L("Must provide non null item to transcode");
            }
            C46897MVf c46897MVf = (C46897MVf) AbstractC93744aC.A0f(c46857MTc.A01, 132663);
            VideoEditConfig videoEditConfig2 = videoTranscodeParameters.A02;
            int i3 = -1;
            int i4 = -2;
            if (videoEditConfig2 != null) {
                if (videoEditConfig2.A06) {
                    i3 = videoEditConfig2.A03;
                    i4 = videoEditConfig2.A02;
                }
                z = videoEditConfig2.A07;
            } else {
                z = false;
            }
            int i5 = videoTranscodeParameters.A00;
            ArrayList arrayListA0t = null;
            try {
                efyAT6 = c46897MVf.A05.AT6(mediaItem.A00.A03());
            } catch (Exception unused) {
                efyAT6 = null;
            }
            if (efyAT6 != null) {
                long j2 = efyAT6.A0D;
                int i6 = efyAT6.A08;
                int i7 = (int) j2;
                if (i3 == -1) {
                    i3 = 0;
                } else if (i3 < 0) {
                    throw AnonymousClass001.A0P("Trim start time must be >= 0");
                }
                if (i4 != -2) {
                    if (i4 > j2) {
                        i4 = i7;
                    }
                    if (i4 > j2) {
                        throw AnonymousClass001.A0P("Trim endtime must be less than video Duration");
                    }
                    i7 = i4;
                }
                long j3 = i7 - i3;
                if (j3 >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                    int iMin = j3 >= 10000 ? 4 : 2;
                    if (i5 > 0) {
                        iMin = (int) Math.min((int) (r11 / 2500.0f), i5);
                    }
                    arrayListA0t = AnonymousClass001.A0t();
                    if (i6 > 0 && !z) {
                        iMin++;
                    }
                    if (0 < iMin) {
                        throw AnonymousClass001.A0O();
                    }
                } else {
                    arrayListA0t = null;
                }
            }
            Iterator it2 = arrayListA0t.iterator();
            if (it2.hasNext()) {
                it2.next();
                new C46765MOx().A00 = new AtomicInteger(0);
                Preconditions.checkNotNull(null);
                throw C0RU.createAndThrow();
            }
            C5RA c5ra = (C5RA) this.A07.get();
            C34895GhA c34895GhA = this.A0M;
            if (AbstractC29281Ij.A0A(this.A02)) {
                this.A02 = C18O.A0e();
            }
            String str2 = this.A02;
            C32668FUt c32668FUt = new C32668FUt();
            c32668FUt.A00 = mediaResource;
            c32668FUt.A01 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = (String) ((C1UK) c5ra.A01.get()).A05(A0N, c34895GhA, null, c32668FUt);
            countDownLatch = new CountDownLatch(list.size());
            this.A05 = false;
            it = list.iterator();
            while (it.hasNext()) {
            }
            C0M4 c0m4 = this.A0G;
            c0m4.get();
            int size = list.size();
            int i8 = videoTranscodeParameters.A00;
            mapA1D = AbstractC44812L6r.A1D();
            ECG.A1T("segment_count", mapA1D, size);
            ECG.A1T("segment_hint", mapA1D, i8);
            mapA1D.put("otd", mediaResource.A10);
            mapA1D.put("media_source", mediaResource.A01());
            mapA1D.put(TraceFieldType.Duration, String.valueOf(mediaResource.A08));
            c0m4.get();
            mapA1D.put("use_parallel_transcoding", "false");
            ((C117295fK) this.A0B.get()).A06(fbUserSession, mediaResource);
            if (0 >= list.size()) {
            }
        } else {
            countDownLatch = new CountDownLatch(list.size());
            this.A05 = false;
            it = list.iterator();
            while (it.hasNext()) {
                ((C46765MOx) it.next()).A00 = new AtomicInteger(0);
                this.A0K.clear();
                this.A0J.clear();
            }
            C0M4 c0m42 = this.A0G;
            c0m42.get();
            int size2 = list.size();
            int i82 = videoTranscodeParameters.A00;
            mapA1D = AbstractC44812L6r.A1D();
            ECG.A1T("segment_count", mapA1D, size2);
            ECG.A1T("segment_hint", mapA1D, i82);
            mapA1D.put("otd", mediaResource.A10);
            mapA1D.put("media_source", mediaResource.A01());
            mapA1D.put(TraceFieldType.Duration, String.valueOf(mediaResource.A08));
            c0m42.get();
            mapA1D.put("use_parallel_transcoding", "false");
            ((C117295fK) this.A0B.get()).A06(fbUserSession, mediaResource);
            if (0 >= list.size()) {
                list.get(0);
                list.get(0);
                try {
                    this.A0E.get();
                    if (AbstractC29281Ij.A0A(this.A02)) {
                        this.A02 = C18O.A0e();
                    }
                    String str3 = this.A02;
                    if (((C5fG) this.A0C.get()).A02(fbUserSession, mediaResource)) {
                        ((C48259MyB) this.A0D.get()).A00();
                    } else if (((MobileConfigUnsafeContext) AbstractC93744aC.A0L(((C117465fb) this.A0A.get()).A00)).Ac5(36310701495223559L, false)) {
                        this.A08.get();
                        new C46242Lua(fbUserSession, mediaResource);
                    }
                    C24750yX.A0G(fbUserSession, 0);
                    AbstractC22360AkL.A1N(str3, null);
                    throw C0RU.createAndThrow();
                } catch (Exception e2) {
                    C18960nH.A08(NjL.class, "Upload failed at transcoding stage with sessionId %s and streamId %s", e2, this.A02, this.A03);
                    c0m42.get();
                    throw AnonymousClass001.A0R("segmentIndex");
                }
            }
        }
        return ((ExecutorService) this.A09.get()).submit(new OHE(4, this, mapA1D, countDownLatch, fbUserSession));
    }

    public void finalize() {
        int iA03 = C0DX.A03(1140242307);
        try {
            Preconditions.checkNotNull(this.A03);
            if (!this.A05) {
                C18N.A14(this.A09).execute(new O8K(this));
                this.A05 = true;
            }
            C0DX.A09(910585199, iA03);
        } catch (Throwable th) {
            C0DX.A09(1191469728, iA03);
            throw th;
        }
    }
}
