package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;

/* renamed from: X.R9e */
/* loaded from: classes10.dex */
public final class C54517R9e implements InterfaceC55977Rtd {
    public final /* synthetic */ C52789PtP A00;

    public C54517R9e(C52789PtP c52789PtP) {
        this.A00 = c52789PtP;
    }

    public static String A00(C0Ma c0Ma, C53860QhX c53860QhX, Double d, long j) {
        c0Ma.A00.A5g("playback_time", d);
        c0Ma.A00.A5g(AbstractC93724aA.A00(496), Double.valueOf(j));
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        if (enumC51000OiK == EnumC51000OiK.A1Z) {
            return "";
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s,%s", enumC51000OiK.toString(), c53860QhX.A02);
        C24750yX.A0F(strLocaleSafe);
        return strLocaleSafe;
    }

    @Override // p000X.InterfaceC55977Rtd
    public void CHc() {
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG != null) {
            c53900QiG.A06.schedule(new C55238RdA(c53900QiG), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        }
    }

    @Override // p000X.InterfaceC55977Rtd
    public void CKU() {
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG != null) {
            c53900QiG.A03(EnumC52199Pfh.A09);
        }
    }

    @Override // p000X.InterfaceC55977Rtd
    public void CL0() {
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG != null) {
            Iterator it = c53900QiG.A05.iterator();
            while (it.hasNext()) {
                C3Iq c3Iq = ((C53434QHd) it.next()).A01;
                C53898QiE c53898QiE = (C53898QiE) c3Iq.A0C.getValue();
                C130476Cb c130476Cb = c53898QiE.A00;
                c53898QiE.A00 = new C130476Cb(c130476Cb.A00, true, c130476Cb.A02, c130476Cb.A01);
                C53898QiE.A00(c53898QiE);
                C53672QWe c53672QWe = (C53672QWe) C273418w.A0D(c3Iq.A0A);
                C273418w.A0C(c53672QWe.A02).markerPoint(814286340, c53672QWe.A00, "player_ready");
                C273418w.A0C(c53672QWe.A02).markerEnd(814286340, (short) 2);
            }
        }
    }

    @Override // p000X.InterfaceC55977Rtd
    public void CbZ(String str) {
        BTH bth;
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG == null || (bth = (BTH) c53900QiG.A00.get(str)) == null) {
            return;
        }
        Iterator it = c53900QiG.A05.iterator();
        while (it.hasNext()) {
            C3Iq c3Iq = ((C53434QHd) it.next()).A01;
            C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c3Iq.A09);
            ThreadKey threadKey = c3Iq.A01;
            String strValueOf = String.valueOf(threadKey != null ? AbstractC22356AkH.A0k(threadKey) : null);
            C24750yX.A0G(strValueOf, 1);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(922));
            if (c62112rgA0A.isSampled()) {
                String strA0c = AnonymousClass001.A0c(strValueOf, c27574Cxs.A00);
                P1A p1a = (P1A) bth.A01;
                P1A p1a2 = (P1A) bth.A00;
                c62112rgA0A.A7f("transition_trigger", p1a2.A07);
                c62112rgA0A.A7f("transition_llm_action_name", p1a2.A02);
                c62112rgA0A.A7f("transition_llm_sentiment_name", p1a2.A04);
                c62112rgA0A.A7f("transition_llm_intensity_name", p1a2.A03);
                c62112rgA0A.A7f("transition_previous_state", p1a.A05);
                c62112rgA0A.A7f("transition_previous_action", p1a.A02);
                c62112rgA0A.A7f("transition_previous_sentiment", p1a.A04);
                c62112rgA0A.A7f("transition_previous_intensity", p1a.A03);
                c62112rgA0A.A7f("transition_policy", p1a2.A06);
                c62112rgA0A.A7f("thread_session_id", strA0c);
                c62112rgA0A.A7f("thread_id", strValueOf);
                c62112rgA0A.A7f(TraceFieldType.VideoId, bth.A04);
                c62112rgA0A.Beo();
            }
        }
    }

    @Override // p000X.InterfaceC55977Rtd
    public void CdV(C53860QhX c53860QhX, String str, String str2, int i, long j, long j2, long j3, long j4, boolean z) {
        String string;
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG != null) {
            BTH bth = (BTH) c53900QiG.A00.get(str2);
            Iterator it = c53900QiG.A05.iterator();
            while (it.hasNext()) {
                C3Iq c3Iq = ((C53434QHd) it.next()).A01;
                C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c3Iq.A09);
                ThreadKey threadKey = c3Iq.A01;
                if (threadKey == null || (string = AbstractC22356AkH.A0k(threadKey).toString()) == null) {
                    string = "";
                }
                C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), "ai_agent_embodiment_playback"), 1);
                if (C0JZ.A00(c56332fO)) {
                    P1A p1a = bth != null ? (P1A) bth.A00 : null;
                    String strA0c = AnonymousClass001.A0c(string, c27574Cxs.A00);
                    c56332fO.A0C(TraceFieldType.VideoId, str);
                    c56332fO.A00.A5g("playback_start_latency_ms", Double.valueOf(j));
                    c56332fO.A0B("playback_stall_count", Long.valueOf(j2));
                    c56332fO.A00.A5g("playback_stall_time_ms", Double.valueOf(i));
                    c56332fO.A0C("playback_error", A00(c56332fO, c53860QhX, Double.valueOf(j3), j4));
                    c56332fO.A0C("state_name", p1a != null ? p1a.A05 : null);
                    c56332fO.A0C(AbstractC165597oP.A00(16), p1a != null ? p1a.A02 : null);
                    c56332fO.A0C("sentiment_name", p1a != null ? p1a.A04 : null);
                    c56332fO.A0C("intensity_name", p1a != null ? p1a.A03 : null);
                    c56332fO.A0A("is_video_not_ready", Boolean.valueOf(!z));
                    c56332fO.A0C(AbstractC56223RyW.A00(3), bth != null ? bth.A02 : null);
                    c56332fO.A0C("thread_id", string);
                    c56332fO.A0C("thread_session_id", strA0c);
                    c56332fO.Beo();
                }
            }
        }
    }

    @Override // p000X.InterfaceC55977Rtd
    public void CdX(String str, String str2, long j, long j2, long j3, boolean z) {
        String string;
        C18O.A1O(str, 0, str2);
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG != null) {
            Iterator it = c53900QiG.A05.iterator();
            while (it.hasNext()) {
                C3Iq c3Iq = ((C53434QHd) it.next()).A01;
                C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c3Iq.A09);
                ThreadKey threadKey = c3Iq.A01;
                if (threadKey == null || (string = AbstractC22356AkH.A0k(threadKey).toString()) == null) {
                    string = "";
                }
                C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), "ai_agent_embodiment_download"), 0);
                if (C0JZ.A00(c56332fO)) {
                    String strA0c = AnonymousClass001.A0c(string, c27574Cxs.A00);
                    c56332fO.A0C(TraceFieldType.VideoId, str);
                    c56332fO.A00.A5g("fetched_time", Double.valueOf(j));
                    c56332fO.A0B(AnonymousClass000.A00(31), C18O.A0Z());
                    c56332fO.A0B(C18M.A00(73), Long.valueOf(j2));
                    c56332fO.A0B("total_media_bytes", Long.valueOf(j3));
                    c56332fO.A0A(C18M.A00(465), Boolean.valueOf(z));
                    c56332fO.A0C(AbstractC36434HSp.A00(303), str2);
                    c56332fO.A0C("agent_id", "");
                    c56332fO.A0C("thread_id", string);
                    c56332fO.A0C("thread_session_id", strA0c);
                    c56332fO.Beo();
                }
            }
        }
    }

    @Override // p000X.InterfaceC55977Rtd
    public void Cds() {
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG != null) {
            Iterator it = c53900QiG.A05.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // p000X.InterfaceC55977Rtd
    public void Ce7(C53860QhX c53860QhX, String str, String str2, int i, long j, long j2, long j3, long j4, boolean z) {
        String string;
        C53900QiG c53900QiG = this.A00.A03;
        if (c53900QiG != null) {
            BTH bth = (BTH) c53900QiG.A00.get(str2);
            Iterator it = c53900QiG.A05.iterator();
            while (it.hasNext()) {
                C3Iq c3Iq = ((C53434QHd) it.next()).A01;
                C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c3Iq.A09);
                ThreadKey threadKey = c3Iq.A01;
                if (threadKey == null || (string = AbstractC22356AkH.A0k(threadKey).toString()) == null) {
                    string = "";
                }
                C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), "ai_agent_embodiment_playback"), 1);
                if (C0JZ.A00(c56332fO)) {
                    P1A p1a = bth != null ? (P1A) bth.A00 : null;
                    String strA0c = AnonymousClass001.A0c(string, c27574Cxs.A00);
                    c56332fO.A0C(TraceFieldType.VideoId, str);
                    c56332fO.A00.A5g("playback_start_latency_ms", Double.valueOf(j));
                    c56332fO.A0B("playback_stall_count", Long.valueOf(j2));
                    c56332fO.A00.A5g("playback_stall_time_ms", Double.valueOf(i));
                    c56332fO.A0C("playback_error", A00(c56332fO, c53860QhX, Double.valueOf(j3), j4));
                    c56332fO.A0C("state_name", p1a != null ? p1a.A05 : null);
                    c56332fO.A0C(AbstractC165597oP.A00(16), p1a != null ? p1a.A02 : null);
                    c56332fO.A0C("sentiment_name", p1a != null ? p1a.A04 : null);
                    c56332fO.A0C("intensity_name", p1a != null ? p1a.A03 : null);
                    c56332fO.A0A("is_video_not_ready", Boolean.valueOf(!z));
                    c56332fO.A0C(AbstractC56223RyW.A00(3), bth != null ? bth.A02 : null);
                    c56332fO.A0C("thread_id", string);
                    c56332fO.A0C("thread_session_id", strA0c);
                    c56332fO.Beo();
                }
            }
        }
    }
}
