package p000X;

import android.os.SystemClock;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.AFa */
/* loaded from: classes5.dex */
public final class C21271AFa implements InterfaceC22228Ai6 {
    public final /* synthetic */ InterfaceC22228Ai6 A00;
    public final /* synthetic */ C8E8 A01;
    public final /* synthetic */ String A02;

    public C21271AFa(InterfaceC22228Ai6 interfaceC22228Ai6, C8E8 c8e8, String str) {
        this.A01 = c8e8;
        this.A00 = interfaceC22228Ai6;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC22228Ai6
    public void BtX(C9TU c9tu) {
        C8E8 c8e8 = this.A01;
        HashMap mapA05 = c8e8.A0B.A05();
        InterfaceC22010Ae8 interfaceC22010Ae8 = c8e8.A05;
        if (interfaceC22010Ae8 != null) {
            interfaceC22010Ae8.ATw(mapA05);
        }
        c9tu.A05(mapA05);
        InterfaceC56158Rwx interfaceC56158RwxAny = c8e8.A0A.Any();
        long jA06 = AbstractC165607oQ.A06(this);
        String str = this.A02;
        AbstractC93754aD.A1L(interfaceC56158RwxAny, str);
        String str2 = c9tu.mErrorSeverity;
        if (str2 == null) {
            str2 = SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
        }
        interfaceC56158RwxAny.Bgo(c9tu, "recording_failed", "RecordingControllerImpl", str, str2, "RecordingControllerImpl", jA06);
        String message = c9tu.getMessage();
        if (message == null) {
            message = "Recording error";
        }
        interfaceC56158RwxAny.BpH(19, AbstractC93724aA.A00(9), message);
        interfaceC56158RwxAny.C3c(19);
        c8e8.DDN(true);
        c8e8.A0C.set(false);
        this.A00.BtX(c9tu);
        c8e8.A03 = 0L;
        c8e8.A01 = 0L;
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Bta() {
        C8E8 c8e8 = this.A01;
        InterfaceC56158Rwx interfaceC56158RwxAny = c8e8.A0A.Any();
        long jA06 = AbstractC165607oQ.A06(this);
        String str = this.A02;
        C8E4 c8e4 = c8e8.A0B;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA0u = C18O.A0u(c8e4.A06);
        while (itA0u.hasNext()) {
            mapA0w.putAll(((InterfaceC22248AiS) itA0u.next()).B8M());
        }
        AbstractC93754aD.A1L(interfaceC56158RwxAny, str);
        String strA17 = AbstractC93734aB.A17("recording_audio_system_audio_buffer_size_ms", mapA0w);
        if (strA17 == null) {
            strA17 = "";
        }
        interfaceC56158RwxAny.BpH(19, "recording_audio_system_audio_buffer_size_ms", strA17);
        String strA172 = AbstractC93734aB.A17("recording_audio_fallback_to_system_time_enabled", mapA0w);
        if (strA172 == null) {
            strA172 = "";
        }
        interfaceC56158RwxAny.BpH(19, "recording_audio_fallback_to_system_time_enabled", strA172);
        String strA173 = AbstractC93734aB.A17("recording_audio_first_frame_ts_diff_ms", mapA0w);
        if (strA173 == null) {
            strA173 = "";
        }
        interfaceC56158RwxAny.BpH(19, "recording_audio_first_frame_ts_diff_ms", strA173);
        String strA174 = AbstractC93734aB.A17("recording_audio_first_frame_interpolated_ts_diff_ms", mapA0w);
        interfaceC56158RwxAny.BpH(19, "recording_audio_first_frame_interpolated_ts_diff_ms", strA174 != null ? strA174 : "");
        String strA175 = AbstractC93734aB.A17("recording_audio_first_frame_ts_frame_position", mapA0w);
        if (strA175 == null) {
            strA175 = StrictModeDI.empty;
        }
        interfaceC56158RwxAny.BpH(19, "recording_audio_first_frame_ts_frame_position", strA175);
        interfaceC56158RwxAny.Bgp("recording_finished", "RecordingControllerImpl", str, mapA0w, jA06);
        interfaceC56158RwxAny.C3d(19);
        c8e8.A0C.set(false);
        this.A00.Bta();
        c8e8.A03 = 0L;
        c8e8.A01 = 0L;
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Btg(long j) {
        this.A00.Btg(j);
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Bth(long j) {
        this.A00.Bth(j);
    }

    @Override // p000X.InterfaceC22228Ai6
    public void Bti(long j) {
        C8E8 c8e8 = this.A01;
        InterfaceC56158Rwx interfaceC56158RwxAny = c8e8.A0A.Any();
        long jA06 = AbstractC165607oQ.A06(this);
        String str = this.A02;
        C8E4 c8e4 = c8e8.A0B;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA0u = C18O.A0u(c8e4.A06);
        while (itA0u.hasNext()) {
            Map mapAfm = ((InterfaceC22248AiS) itA0u.next()).Afm();
            if (mapAfm != null) {
                mapA0w.putAll(mapAfm);
            }
        }
        AbstractC93754aD.A1L(interfaceC56158RwxAny, str);
        interfaceC56158RwxAny.Bgp("recording_started", "RecordingControllerImpl", str, mapA0w, jA06);
        this.A00.Bti(j);
        c8e8.A02 = SystemClock.elapsedRealtime();
    }

    @Override // p000X.InterfaceC22228Ai6
    public void CMq(double d) {
        this.A00.CMq(d);
    }

    @Override // p000X.InterfaceC22228Ai6
    public long now() {
        return this.A00.now();
    }
}
