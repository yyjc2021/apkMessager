package p000X;

import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import org.apache.http.client.HttpResponseException;

/* renamed from: X.2w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64482w2 implements InterfaceC22258Aie {
    public static void A00(Uri uri, AnonymousClass088 anonymousClass088, C62112rg c62112rg) {
        String queryParameter;
        c62112rg.A5N("has_access_token", Boolean.valueOf((uri == null || (queryParameter = uri.getQueryParameter("access_token")) == null || queryParameter.length() == 0) ? false : true));
        c62112rg.A5q(anonymousClass088, "thread_type");
        c62112rg.Beo();
    }

    public static void A01(C62112rg c62112rg, long j) {
        c62112rg.A6X(TraceFieldType.Duration, Long.valueOf(j));
    }

    public static void A02(C62112rg c62112rg, long j, long j2) {
        c62112rg.A6X("position", Long.valueOf(j));
        c62112rg.A6X(TraceFieldType.Duration, Long.valueOf(j2));
    }

    public abstract InterfaceC12540aG A03();

    public void A04(long j, String str, boolean z, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_send");
        if (c62112rgA0A.isSampled()) {
            A01(c62112rgA0A, j);
            c62112rgA0A.A0E("with_captions");
            if (str != null) {
                c62112rgA0A.A7f("entry_point", str);
            }
            if (str2 != null) {
                c62112rgA0A.A7f("rtc_call_type", str2);
            }
            c62112rgA0A.A5N("has_avatar", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
    }

    public void A05(Uri uri, String str, Throwable th, long j, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_download_error");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, Long.valueOf(th instanceof HttpResponseException ? ((HttpResponseException) th).getStatusCode() : -1L));
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f(AnonymousClass000.A00(122), str);
            String queryParameter = uri.getQueryParameter("access_token");
            c62112rgA0A.A5N("has_access_token", Boolean.valueOf((queryParameter == null || queryParameter.length() == 0) ? false : true));
            c62112rgA0A.A7f("is_prefetch", String.valueOf(z));
            A01(c62112rgA0A, j);
            c62112rgA0A.Beo();
        }
    }

    public void A06(String str, String str2, long j, long j2, boolean z, boolean z2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_add_avatar_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("entry_point", str);
            A02(c62112rgA0A, j, j2);
            c62112rgA0A.A7f("open_thread_id", str2);
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(z));
            c62112rgA0A.A5q(z2 ? C83W.LONG_CLICK : C83W.CLICK, AbstractC36434HSp.A00(9));
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void BgR(Uri uri, EnumC77263iL enumC77263iL, long j) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_playback_completed");
        if (c62112rgA0A.isSampled()) {
            A01(c62112rgA0A, j);
            A00(uri, enumC77263iL, c62112rgA0A);
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void BgS(Uri uri, EnumC77263iL enumC77263iL, long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_playback_error");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            A00(uri, enumC77263iL, c62112rgA0A);
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void BgT(Uri uri, EnumC77263iL enumC77263iL, long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_playback_pause");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            A00(uri, enumC77263iL, c62112rgA0A);
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void BgU(Uri uri, EnumC77263iL enumC77263iL, long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_playback_resume");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            A00(uri, enumC77263iL, c62112rgA0A);
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void BgV(EnumC77263iL enumC77263iL, long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_playback_scrub");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            c62112rgA0A.A5N("has_access_token", C18N.A0g());
            c62112rgA0A.A5q(enumC77263iL, "thread_type");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void BgX(Uri uri, EnumC77263iL enumC77263iL, C9ZR c9zr, long j, long j2) {
        String queryParameter;
        C24750yX.A0G(c9zr, 3);
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_playback_speed_click");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            c62112rgA0A.A5N("has_access_token", Boolean.valueOf((uri == null || (queryParameter = uri.getQueryParameter("access_token")) == null || queryParameter.length() == 0) ? false : true));
            c62112rgA0A.A5q(c9zr, AbstractC93724aA.A00(1486));
            c62112rgA0A.A5q(enumC77263iL, "thread_type");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void BgY(Uri uri, EnumC77263iL enumC77263iL, long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_playback_start");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            A00(uri, enumC77263iL, c62112rgA0A);
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgk(long j) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_cancelled_by_user");
        if (c62112rgA0A.isSampled()) {
            A01(c62112rgA0A, j);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgl(C83W c83w, String str) {
        C24750yX.A0G(c83w, 0);
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_start_recording_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c83w, AbstractC36434HSp.A00(9));
            if (str != null) {
                c62112rgA0A.A7f("rtc_call_type", str);
            }
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgn(Throwable th) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_creation_failed");
        if (c62112rgA0A.isSampled()) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            c62112rgA0A.A7f("error_message", message);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgq() {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_preview_dismiss");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgr() {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_preview_open");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgs(long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_preview_pause");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgt(long j) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_preview_play");
        if (c62112rgA0A.isSampled()) {
            A01(c62112rgA0A, j);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgu() {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_preview_recording_resume");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgv() {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_preview_restart");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgw(long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_preview_resume");
        if (c62112rgA0A.isSampled()) {
            A02(c62112rgA0A, j, j2);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgx(long j) {
        A04(j, null, false, null);
    }

    @Override // p000X.InterfaceC22258Aie
    public void Bgy(long j) {
        C62112rg c62112rgA0A = C18O.A0A(A03(), "audio_clips_recording_stop");
        if (c62112rgA0A.isSampled()) {
            A01(c62112rgA0A, j);
            c62112rgA0A.Beo();
        }
    }
}
