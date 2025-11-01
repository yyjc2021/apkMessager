package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bitmaps.exceptions.ImageResizingBadParamException;
import com.facebook.bitmaps.exceptions.ImageResizingInputFileException;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.ffmpeg.FFMpegBadDataException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Throwables;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fK */
/* loaded from: classes4.dex */
public final class C117295fK {
    public final InterfaceC50553OYf A00;
    public final Context A01;
    public final C117305fL A06;
    public final InterfaceC55713RnE A07;
    public final C0M4 A05 = new C271818c(65723);
    public final FbDataConnectionManager A02 = (FbDataConnectionManager) C272118f.A01(16831);
    public final FbNetworkManager A03 = (FbNetworkManager) C272118f.A01(65824);
    public final C0M4 A04 = new C271818c(65727);

    public C117295fK() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A06 = (C117305fL) C272118f.A01(100833);
        this.A07 = (InterfaceC55713RnE) C272118f.A01(114781);
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(2073600000L, TimeUnit.MILLISECONDS);
        this.A00 = c31701Wa.A02();
    }

    public static C7Qi A00(C117295fK c117295fK, MediaResource mediaResource) {
        return (C7Qi) c117295fK.A00.AsH(GC9.A00(mediaResource));
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "success";
            case 1:
                return "failure";
            case 2:
                return "cancelation";
            default:
                return ECE.A00(28);
        }
    }

    private void A02(C2R7 c2r7, FbUserSession fbUserSession, GC9 gc9) {
        C35291fi c35291fi = (C35291fi) this.A05.get();
        if (C7CT.A00 == null) {
            synchronized (C7CT.class) {
                if (C7CT.A00 == null) {
                    C7CT.A00 = new C7CT(c35291fi);
                }
            }
        }
        C7CT.A00.A03(c2r7);
        this.A00.BUV(gc9);
        C117305fL c117305fL = this.A06;
        c117305fL.A01 = c2r7;
        C24750yX.A0G(fbUserSession, 0);
        c117305fL.A07.post(new OBY(fbUserSession, c117305fL));
    }

    public static void A03(C2R7 c2r7, Stopwatch stopwatch, String str) {
        c2r7.A0D(str, TimeUnit.MILLISECONDS.convert(stopwatch.isRunning ? stopwatch.ticker.read() - stopwatch.startTick : 0L, TimeUnit.NANOSECONDS));
    }

    private void A04(C2R7 c2r7, Throwable th) {
        if (th != null) {
            c2r7.A0E("exception_info", AbstractC156087Tu.A00(th.toString()));
            try {
                c2r7.A0A(((th instanceof FileNotFoundException) || AbstractC18130li.A0V(th.toString(), "The file is not present", false)) ? CKT.A05 : th instanceof NullPointerException ? CKT.A0A : th instanceof ImageResizingInputFileException ? CKT.A07 : ((th instanceof RuntimeException) && th.getCause() != null && (th.getCause() instanceof FFMpegBadDataException)) ? CKT.A04 : th instanceof TimeoutException ? CKT.A03 : AbstractC18130li.A0V(th.toString(), "HttpNetworkException", false) ? CKT.A09 : th instanceof ImageResizingBadParamException ? CKT.A06 : AbstractC18130li.A0V(th.toString(), "avformat_open_input failed", false) ? CKT.A02 : CKT.A0C, TraceFieldType.ErrorCode);
            } catch (Exception e) {
                C18N.A0I(this.A04).DBH(new C09D(C09D.A01("MediaUploadPreparationLogger", e.toString())));
            }
        }
    }

    public void A05(Uri uri, MediaResource mediaResource) {
        C7Qi c7QiA00 = A00(this, mediaResource);
        if (c7QiA00 != null) {
            C2R7 c2r7 = c7QiA00.A01;
            A03(c2r7, c7QiA00.A02, "compression_finish");
            if (uri != null) {
                try {
                    EFY efyAT6 = this.A07.AT6(uri);
                    c2r7.A0C("downsized_height", efyAT6.A0A);
                    c2r7.A0C("downsized_width", efyAT6.A0C);
                    c2r7.A0C("transcoded_bitrate", efyAT6.A09);
                    c2r7.A0D("data_size", efyAT6.A0E);
                } catch (IOException e) {
                    C18960nH.A05(C117295fK.class, "Extract metadate of video failed", e);
                }
            }
        }
    }

    public void A06(FbUserSession fbUserSession, MediaResource mediaResource) {
        GC9 gc9A00 = GC9.A00(mediaResource);
        C7Qi c7Qi = (C7Qi) this.A00.AsH(gc9A00);
        if (c7Qi != null) {
            C2R7 c2r7 = c7Qi.A01;
            A03(c2r7, c7Qi.A02, "preparation_finish");
            c2r7.A0E("completion_status", A01(C0RG.A0N));
            A02(c2r7, fbUserSession, gc9A00);
        }
    }

    public void A07(FbUserSession fbUserSession, MediaResource mediaResource) {
        GC9 gc9A00 = GC9.A00(mediaResource);
        C7Qi c7Qi = (C7Qi) this.A00.AsH(gc9A00);
        if (c7Qi != null) {
            C2R7 c2r7 = c7Qi.A01;
            A03(c2r7, c7Qi.A02, "preparation_finish");
            c2r7.A0E("completion_status", A01(C0RG.A00));
            A02(c2r7, fbUserSession, gc9A00);
        }
    }

    public void A08(FbUserSession fbUserSession, MediaResource mediaResource, Throwable th) {
        GC9 gc9A00 = GC9.A00(mediaResource);
        C7Qi c7Qi = (C7Qi) this.A00.AsH(gc9A00);
        if (c7Qi != null) {
            C2R7 c2r7 = c7Qi.A01;
            A03(c2r7, c7Qi.A02, "preparation_finish");
            c2r7.A0E("completion_status", A01(C0RG.A0C));
            c2r7.A0E("failure_exception", AbstractC156087Tu.A00(th.toString()));
            A02(c2r7, fbUserSession, gc9A00);
        }
    }

    public void A09(FbUserSession fbUserSession, MediaResource mediaResource, Throwable th) {
        GC9 gc9A00 = GC9.A00(mediaResource);
        C7Qi c7Qi = (C7Qi) this.A00.AsH(gc9A00);
        if (c7Qi != null) {
            C2R7 c2r7 = c7Qi.A01;
            A03(c2r7, c7Qi.A02, "preparation_finish");
            c2r7.A0E("completion_status", A01(C0RG.A01));
            c2r7.A0E("failure_exception", AbstractC156087Tu.A00(th.toString()));
            A02(c2r7, fbUserSession, gc9A00);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(MediaResource mediaResource) {
        C7Qi c7QiA00;
        int iA01;
        if (mediaResource.A02() != null || (c7QiA00 = A00(this, mediaResource)) == null) {
            return;
        }
        C2R7 c2r7 = c7QiA00.A01;
        A03(c2r7, c7QiA00.A02, AbstractC50862Ofx.A00(StringTreeSet.OFFSET_BASE_ENCODING));
        FbNetworkManager fbNetworkManager = this.A03;
        String strA0J = fbNetworkManager.A0J();
        FbDataConnectionManager fbDataConnectionManager = this.A02;
        double dA03 = fbDataConnectionManager.A03();
        double dA02 = fbDataConnectionManager.A02();
        String strName = fbDataConnectionManager.A04().name();
        c2r7.A0D("data_size", mediaResource.A07);
        c2r7.A0E("connection_type", strA0J);
        c2r7.A0B("current_rtt", dA03);
        c2r7.A0B("upload_bandwidth", dA02);
        c2r7.A0E("upload_connection_quality", strName);
        c2r7.A0A(fbNetworkManager.A0D(), "time_since_network_changed");
        NetworkInfo networkInfoA0A = fbNetworkManager.A0A();
        if (networkInfoA0A != null) {
            int type = networkInfoA0A.getType();
            iA01 = type == 0 ? AbstractC112905Ra.A01(type, networkInfoA0A.getSubtype()) : 0;
        }
        c2r7.A0C(AbstractC76793hO.A00(529), iA01);
        c2r7.A0C("is_metered", fbNetworkManager.A0Q() ? 1 : 0);
        c2r7.A0E("detailed_network_state", fbNetworkManager.A0K());
        c2r7.A0E("network_sub_type", fbNetworkManager.A0I());
        c2r7.A0E("telephone_operator", fbNetworkManager.A0L());
        String networkCountryIso = ((TelephonyManager) C273418w.A0D(fbNetworkManager.A0K)).getNetworkCountryIso();
        C24750yX.A0C(networkCountryIso);
        c2r7.A0E("country_iso", networkCountryIso);
        c2r7.A0C("wifi_strength", WifiManager.calculateSignalLevel(fbNetworkManager.A08(), 5));
        c2r7.A0C("on_wifi", fbNetworkManager.A0P() ? 1 : 0);
        c2r7.A0C("on_mobile", fbNetworkManager.A0S() ? 1 : 0);
        c2r7.A0C("is_air_plane_mode_on", C3DD.A00(this.A01) ? 1 : 0);
        c2r7.A0E("guessed_connection_quality", fbDataConnectionManager.A06().name());
    }

    public void A0B(MediaResource mediaResource, long j) {
        long j2;
        GC9 gc9A00 = GC9.A00(mediaResource);
        InterfaceC50553OYf interfaceC50553OYf = this.A00;
        C7Qi c7Qi = (C7Qi) interfaceC50553OYf.AsH(gc9A00);
        if (c7Qi != null) {
            c7Qi.A00++;
            C2R7 c2r7 = c7Qi.A01;
            A03(c2r7, c7Qi.A02, "preparation_latest_start");
            c2r7.A0C("preparation_retry_count", c7Qi.A00);
            return;
        }
        Stopwatch stopwatch = new Stopwatch();
        boolean z = !stopwatch.isRunning;
        if (!z) {
            Preconditions.checkState(z, "This stopwatch is already running.");
            throw C0RU.createAndThrow();
        }
        stopwatch.isRunning = true;
        stopwatch.startTick = stopwatch.ticker.read();
        C2R7 c2r72 = new C2R7(C18M.A00(1530));
        A03(c2r72, stopwatch, "preparation_start");
        A03(c2r72, stopwatch, "preparation_latest_start");
        c2r72.A0E("pigeon_reserved_keyword_module", "attachment_preparation");
        c2r72.A0E("message_offline_id", mediaResource.A10);
        c2r72.A0E("offline_id", mediaResource.A0G.getPath());
        c2r72.A0D("attempt_id", j);
        c2r72.A0E("media_type", mediaResource.A0R.name().toLowerCase(Locale.US));
        c2r72.A0E("mime_type", mediaResource.A0y);
        c2r72.A0E("media_send_source", mediaResource.A01());
        c2r72.A0D(TraceFieldType.Duration, mediaResource.A08);
        c2r72.A0D("original_size", mediaResource.A07);
        c2r72.A0C("original_width", mediaResource.A04);
        c2r72.A0C("original_height", mediaResource.A00);
        c2r72.A0C("original_video_bitrate", mediaResource.A03);
        c2r72.A0G("has_overlay", AnonymousClass001.A1S(mediaResource.A0E));
        c2r72.A0A(mediaResource.A0Q, "hd_photo_option");
        ThreadKey threadKey = mediaResource.A0K;
        if (threadKey != null) {
            c2r72.A0A(threadKey.A06, "thread_type");
            if (ThreadKey.A0q(threadKey)) {
                j2 = threadKey.A02;
            } else if (threadKey.A1L() || threadKey.A1P() || threadKey.A18()) {
                j2 = threadKey.A04;
            }
            c2r72.A0D("message_thread_id", j2);
        }
        C7Qi c7Qi2 = new C7Qi();
        c7Qi2.A01 = c2r72;
        c7Qi2.A02 = stopwatch;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC50553OYf.Cju(gc9A00, c7Qi2);
    }

    public void A0C(MediaResource mediaResource, MediaUploadResult mediaUploadResult, String str, Map map, int i) {
        C7Qi c7QiA00 = A00(this, mediaResource);
        if (c7QiA00 != null) {
            C2R7 c2r7 = c7QiA00.A01;
            A03(c2r7, c7QiA00.A02, "upload_finish");
            c2r7.A0E("unpublished_media_fbid", str);
            c2r7.A0C("upload_retry_count", i);
            c2r7.A0G("is_message_sent_by_server", mediaUploadResult.A0F);
            c2r7.A0G("is_message_sent_by_server_successful", mediaUploadResult.A0G);
            c2r7.A0E("message_id", mediaUploadResult.A09);
            c2r7.A0C("message_sent_by_server_err_code", mediaUploadResult.A03);
            c2r7.A0E("message_sent_by_server_err_message", mediaUploadResult.A06);
            c2r7.A0G("message_sent_by_server_err_is_retryable", mediaUploadResult.A0E);
            if (map != null) {
                C2R7.A03(c2r7, map, false);
            }
        }
    }

    public void A0D(MediaResource mediaResource, MediaUploadResult mediaUploadResult, Throwable th, Map map, int i) {
        boolean zA06;
        boolean z;
        boolean z2;
        int i2;
        String strA00;
        ApiErrorResult apiErrorResultAnZ;
        C7Qi c7QiA00 = A00(this, mediaResource);
        if (c7QiA00 != null) {
            C2R7 c2r7 = c7QiA00.A01;
            A03(c2r7, c7QiA00.A02, "upload_finish");
            c2r7.A0C("upload_retry_count", i);
            A04(c2r7, th);
            Iterator it = Throwables.getCausalChain(th).iterator();
            while (true) {
                if (!it.hasNext()) {
                    zA06 = false;
                    break;
                }
                Throwable th2 = (Throwable) it.next();
                if ((th2 instanceof C79183m8) && (apiErrorResultAnZ = ((C79183m8) th2).AnZ()) != null) {
                    zA06 = apiErrorResultAnZ.A06();
                    break;
                }
            }
            c2r7.A0G("is_transient_api_error", zA06);
            if (map != null) {
                C2R7.A03(c2r7, map, false);
            }
            c2r7.A0E("failed_stage", AbstractC47210MeJ.A00(C0RG.A01));
            c2r7.A0E("media_uri", AbstractC156087Tu.A00(String.valueOf(mediaResource.A0G)));
            boolean z3 = false;
            if (mediaUploadResult == null) {
                z = false;
                z2 = false;
                i2 = 0;
                strA00 = C18M.A00(2078);
            } else {
                z = mediaUploadResult.A0F;
                z2 = mediaUploadResult.A0G;
                i2 = mediaUploadResult.A03;
                strA00 = mediaUploadResult.A06;
                z3 = mediaUploadResult.A0E;
            }
            c2r7.A0G("is_message_sent_by_server", z);
            c2r7.A0G("is_message_sent_by_server_successful", z2);
            c2r7.A0E("message_id", mediaUploadResult == null ? null : mediaUploadResult.A09);
            c2r7.A0C("message_sent_by_server_err_code", i2);
            c2r7.A0E("message_sent_by_server_err_message", strA00);
            c2r7.A0G("message_sent_by_server_err_is_retryable", z3);
        }
    }

    public void A0E(MediaResource mediaResource, String str, Throwable th) {
        C7Qi c7QiA00 = A00(this, mediaResource);
        if (c7QiA00 != null) {
            C2R7 c2r7 = c7QiA00.A01;
            A03(c2r7, c7QiA00.A02, "dedup_query_finish");
            A04(c2r7, th);
            c2r7.A0E("dedup_status", str);
            c2r7.A0E("failed_stage", AbstractC47210MeJ.A00(C0RG.A0C));
        }
    }

    public void A0F(MediaResource mediaResource, String str, Throwable th, int i, int i2) {
        C7Qi c7QiA00;
        if (i2 == 2 || (c7QiA00 = A00(this, mediaResource)) == null) {
            return;
        }
        C2R7 c2r7 = c7QiA00.A01;
        A03(c2r7, c7QiA00.A02, "compression_finish");
        A04(c2r7, th);
        c2r7.A0E("media_uri", AbstractC156087Tu.A00(String.valueOf(mediaResource.A0G)));
        c2r7.A0C(AbstractC44809L6o.A00(563), i);
        c2r7.A0E("resize_strategy", str);
        c2r7.A0E("failed_stage", AbstractC47210MeJ.A00(C0RG.A00));
    }

    public void A0G(MediaResource mediaResource, Throwable th, int i, boolean z) {
        C7Qi c7QiA00;
        String strA00;
        String str;
        if (i == 2 || (c7QiA00 = A00(this, mediaResource)) == null) {
            return;
        }
        C2R7 c2r7 = c7QiA00.A01;
        A03(c2r7, c7QiA00.A02, "compression_finish");
        c2r7.A0E("media_uri", AbstractC156087Tu.A00(String.valueOf(mediaResource.A0G)));
        if (z) {
            c2r7.A0A(th, "skipped_exception_info");
            strA00 = AbstractC47210MeJ.A00(C0RG.A00);
            str = "skipped_stage";
        } else {
            A04(c2r7, th);
            strA00 = AbstractC47210MeJ.A00(C0RG.A00);
            str = "failed_stage";
        }
        c2r7.A0E(str, strA00);
    }

    public void A0H(MediaResource mediaResource, Map map, int i) {
        C7Qi c7QiA00 = A00(this, mediaResource);
        if (c7QiA00 != null) {
            C2R7 c2r7 = c7QiA00.A01;
            A03(c2r7, c7QiA00.A02, "upload_finish");
            c2r7.A0C("upload_retry_count", i);
            if (map != null) {
                C2R7.A03(c2r7, map, false);
            }
            c2r7.A0E("canceled_stage", AbstractC47210MeJ.A00(C0RG.A01));
        }
    }
}
