package p000X;

import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OlU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51170OlU implements InterfaceC22248AiS {
    public static final InterfaceC55800Rpu A0G = new C51171OlV();
    public Handler A00;
    public Surface A01;
    public C8EC A02;
    public R7B A03;
    public R76 A04;
    public InterfaceC56161Rx0 A05;
    public Object A06;
    public boolean A07;
    public final Handler A09;
    public final InterfaceC22331Ajs A0A;
    public final InterfaceC22229Ai7 A0B;
    public final WeakReference A0D;
    public final C8E3 A0E;
    public volatile int A0F;
    public final C8EP A0C = new C8EP();
    public boolean A08 = true;

    public AbstractC51170OlU(Handler handler, InterfaceC55790Rpg interfaceC55790Rpg, InterfaceC22331Ajs interfaceC22331Ajs, C8E3 c8e3, InterfaceC22229Ai7 interfaceC22229Ai7) {
        this.A09 = handler;
        this.A0D = AbstractC93734aB.A1C(interfaceC55790Rpg);
        this.A0B = interfaceC22229Ai7;
        this.A0A = interfaceC22331Ajs;
        this.A0E = c8e3;
    }

    public Object A00(Surface surface, InterfaceC22202Aha interfaceC22202Aha, int i, int i2, int i3) {
        P3j p3j = new P3j(surface, false);
        p3j.A00 = interfaceC22202Aha;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p3j.A0A = 2;
        p3j.A07 = 0;
        return p3j;
    }

    public void A01(Object obj, boolean z) {
        C53777Qau c53777Qau = (C53777Qau) obj;
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    public boolean A02(Object obj) {
        return true;
    }

    @Override // p000X.InterfaceC22248AiS
    public Map Afm() {
        R76 r76 = this.A04;
        if (r76 == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("recording_video_encoder_config_bitrate", String.valueOf(r76.A02.A00));
        return map;
    }

    @Override // p000X.InterfaceC22248AiS
    public Map Ail() {
        HashMap map = new HashMap(2);
        map.put("recording_video_received_data", A02(this.A06) ? "True" : "False");
        map.put("recording_video_stop_progress", String.valueOf(this.A0F));
        return map;
    }

    @Override // p000X.InterfaceC22248AiS
    public InterfaceC22012AeA B3n() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22248AiS
    public HashMap B8M() {
        HashMap mapA0w = AnonymousClass001.A0w();
        C8EP c8ep = this.A0C;
        mapA0w.put("recording_video_encoder_mimetype", c8ep.A08);
        mapA0w.put("recording_video_encoder_config_bitrate", String.valueOf(c8ep.A00));
        mapA0w.put(AbstractC165597oP.A00(678), String.valueOf(c8ep.A03));
        mapA0w.put("recording_video_avg_fps", String.valueOf((int) (AbstractC22355AkG.A04(c8ep.A03) / (System.currentTimeMillis() - c8ep.A04))));
        mapA0w.put("frame_drop_count", String.valueOf(Long.valueOf(c8ep.A05)));
        mapA0w.put("frame_drop_count_per_bucket", c8ep.A09.toString());
        return mapA0w;
    }

    @Override // p000X.InterfaceC22248AiS
    public C8EM BLP() {
        return C8EM.VIDEO;
    }

    @Override // p000X.InterfaceC22248AiS
    public boolean BW2() {
        return this.A07;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22248AiS
    public void CiX(InterfaceC22086AfT interfaceC22086AfT, InterfaceC22014AeC interfaceC22014AeC) {
        R7D r7d;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(AbstractC165597oP.A00(703), interfaceC22014AeC.equals(this.A04) ? "true" : "false");
        InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0B;
        interfaceC22229Ai7.Bgm(null, "prepare_recording_video_started", "AbstractVideoRecordingTrack", "", null, mapA0w, AbstractC165607oQ.A06(this));
        if (interfaceC22014AeC.equals(this.A04)) {
            QSe.A00(this.A09, interfaceC22086AfT);
            return;
        }
        interfaceC22229Ai7.Bgh("recording_prepare_video_started");
        release();
        this.A08 = false;
        this.A04 = (R76) interfaceC22014AeC;
        this.A00 = C8E9.A00(null, C8E9.A02, "VideoRecordingThread", -10);
        R76 r76 = this.A04;
        this.A03 = new R7B(this);
        String str = r76.A03;
        C8EP c8ep = this.A0C;
        c8ep.A08 = str;
        c8ep.A00 = r76.A02.A00;
        c8ep.A04 = 0L;
        c8ep.A03 = 0;
        c8ep.A09.clear();
        c8ep.A05 = 0L;
        InterfaceC22331Ajs interfaceC22331Ajs = this.A0A;
        if (interfaceC22331Ajs.BXU(87)) {
            C53771Qak c53771Qak = r76.A02;
            R7B r7b = this.A03;
            Handler handler = this.A00;
            int iAgb = interfaceC22331Ajs.Agb(1006);
            boolean zBXU = interfaceC22331Ajs.BXU(117);
            R7C r7c = new R7C();
            r7c.A01 = new C51344Or8(r7c);
            r7c.A09 = c53771Qak;
            r7c.A0A = r7b;
            r7c.A04 = handler;
            r7c.A00 = iAgb;
            r7c.A08 = interfaceC22229Ai7;
            r7c.A0C = zBXU;
            r7c.A07 = interfaceC22331Ajs;
            r7c.A0E = C0RG.A0N;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            r7c.A0B = sbA0k;
            sbA0k.append(r7c.hashCode());
            sbA0k.append(" ctor, ");
            c53771Qak.toString();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r7d = r7c;
        } else {
            r7d = new R7D(this.A00, interfaceC22229Ai7, r76.A02, this.A03, interfaceC22331Ajs.Agb(1006));
        }
        this.A05 = r7d;
        r7d.CiZ(this.A09, new C54418R5a(6, r76, this, interfaceC22086AfT), str);
    }

    @Override // p000X.InterfaceC22248AiS
    public synchronized void D5h(C8EC c8ec) {
        this.A02 = c8ec;
    }

    @Override // p000X.InterfaceC22248AiS
    public void DBe(InterfaceC55800Rpu interfaceC55800Rpu, InterfaceC22202Aha interfaceC22202Aha) {
        InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0B;
        interfaceC22229Ai7.Bgh("recording_start_video_started");
        interfaceC22229Ai7.Bgm(null, "start_recording_video_started", "AbstractVideoRecordingTrack", "", null, null, AbstractC165607oQ.A06(this));
        InterfaceC56161Rx0 interfaceC56161Rx0 = this.A05;
        if (interfaceC56161Rx0 != null) {
            interfaceC56161Rx0.DBd(new C54418R5a(7, interfaceC55800Rpu, this, interfaceC22202Aha), this.A09);
            return;
        }
        C9TU c9tu = new C9TU(23000, "mVideoEncoder is null while starting");
        interfaceC22229Ai7.Bgm(c9tu, "start_recording_video_failed", "AbstractVideoRecordingTrack", "", "start", null, AbstractC165607oQ.A06(this));
        release();
        interfaceC55800Rpu.C3H(c9tu);
    }

    @Override // p000X.InterfaceC22248AiS
    public void DC5(InterfaceC22011Ae9 interfaceC22011Ae9) {
        R7B r7b = this.A03;
        if (r7b != null) {
            r7b.A00 = interfaceC22011Ae9;
        }
        A01(this.A06, true);
    }

    @Override // p000X.InterfaceC22248AiS
    public void DD9(InterfaceC55800Rpu interfaceC55800Rpu) {
        Object obj;
        Map mapA3s;
        MediaFormat mediaFormatB3m;
        this.A0F = 0;
        C9TU c9tu = null;
        if (!this.A08) {
            InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0B;
            interfaceC22229Ai7.Bgh("recording_stop_video_started");
            InterfaceC56161Rx0 interfaceC56161Rx0 = this.A05;
            if (interfaceC56161Rx0 == null || (mediaFormatB3m = interfaceC56161Rx0.B3m()) == null) {
                mapA3s = null;
            } else {
                mapA3s = interfaceC22229Ai7.Any().A3s();
                AbstractC53612QSx.A01(mediaFormatB3m, "first_frame_output", mapA3s);
            }
            interfaceC22229Ai7.Bgm(null, "stop_recording_video_started", "AbstractVideoRecordingTrack", "", null, mapA3s, AbstractC165607oQ.A06(this));
        }
        A01(this.A06, false);
        InterfaceC55790Rpg interfaceC55790Rpg = (InterfaceC55790Rpg) this.A0D.get();
        if (interfaceC55790Rpg != null && (obj = this.A06) != null) {
            interfaceC55790Rpg.CpL(obj);
        }
        this.A01 = null;
        this.A06 = null;
        this.A0F = 1;
        InterfaceC56161Rx0 interfaceC56161Rx02 = this.A05;
        if (interfaceC56161Rx02 != null) {
            interfaceC56161Rx02.DDA(new R5X(this, interfaceC55800Rpu, 7), this.A09);
            return;
        }
        if (!this.A08) {
            c9tu = new C9TU(23000, "mVideoEncoder is null while stopping");
            this.A0B.Bgm(c9tu, "stop_recording_video_failed", "AbstractVideoRecordingTrack", "", "stop", null, AbstractC165607oQ.A06(this));
        }
        release();
        if (c9tu != null) {
            interfaceC55800Rpu.C3H(c9tu);
        } else {
            interfaceC55800Rpu.onSuccess();
        }
    }

    @Override // p000X.InterfaceC22248AiS
    public void release() {
        Object obj;
        this.A0F = 3;
        this.A04 = null;
        this.A07 = false;
        InterfaceC55790Rpg interfaceC55790Rpg = (InterfaceC55790Rpg) this.A0D.get();
        if (interfaceC55790Rpg != null && (obj = this.A06) != null) {
            interfaceC55790Rpg.CpL(obj);
        }
        this.A01 = null;
        this.A06 = null;
        if (this.A03 != null) {
            this.A03 = null;
        }
        InterfaceC56161Rx0 interfaceC56161Rx0 = this.A05;
        if (interfaceC56161Rx0 != null) {
            interfaceC56161Rx0.DDA(A0G, this.A09);
            this.A05 = null;
        }
        this.A0F = 4;
        C8E9.A01(this.A00, true, false);
        this.A00 = null;
        this.A08 = true;
        this.A0F = 5;
    }
}
