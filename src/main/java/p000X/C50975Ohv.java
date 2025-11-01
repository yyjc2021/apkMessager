package p000X;

import android.os.SystemClock;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ohv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50975Ohv implements InterfaceC55705Rn6 {
    public final C52598Pq5 A00;
    public final InterfaceC12540aG A01;

    public C50975Ohv(InterfaceC12540aG interfaceC12540aG, C52598Pq5 c52598Pq5) {
        this.A00 = c52598Pq5;
        this.A01 = interfaceC12540aG;
    }

    public static void A00(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, List list) {
        c62112rg.A7u("events", list);
        C51610OwG c51610OwG = new C51610OwG();
        c51610OwG.A06("sequence", 1L);
        c62112rg.A7h(c51610OwG, "operational_metadata");
        c62112rg.A7h(abstractC09640Lv, "dsp_correlation_metadata");
        c62112rg.A6X("client_high_res_packaging_time_ms", Long.valueOf(SystemClock.elapsedRealtime()));
        c62112rg.Beo();
    }

    @Override // p000X.InterfaceC55705Rn6
    public void Cr4(List list, long j) {
        String strAgm;
        C6Jh c6Jh;
        C24750yX.A0G(list, 0);
        C52598Pq5 c52598Pq5 = this.A00;
        InterfaceC12540aG interfaceC12540aG = this.A01;
        if (list.isEmpty()) {
            return;
        }
        C50965Ohl.A00(interfaceC12540aG, c52598Pq5.A00, c52598Pq5.A02, "client_compound_event_on_send", c52598Pq5.A01.A01(c52598Pq5.A00, j));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (true) {
            C51609OwF c51609OwF = null;
            if (!it.hasNext()) {
                break;
            }
            QLD qld = (QLD) it.next();
            if (qld != null) {
                String str = qld.A0G;
                C51609OwF c51609OwF2 = new C51609OwF();
                c51609OwF2.A06("client_time_ms", Long.valueOf(qld.A01));
                c51609OwF2.A07(TraceFieldType.AdhocEventName, str);
                c51609OwF2.A06("media_time_ms", Long.valueOf(qld.A03));
                if (str == "paused" || str == "completed" || str == "started_playing" || str == "reset") {
                    c51609OwF2.A06("video_client_duration", Long.valueOf(qld.A02));
                }
                if (str == "completed" || str == "started_playing") {
                    c51609OwF2.A03("is_looping", Boolean.valueOf(qld.A0L));
                }
                Long l = qld.A0E;
                if (l != null) {
                    c51609OwF2.A06("player_instance_id", l);
                }
                String str2 = qld.A0H;
                if (str2 != null) {
                    c51609OwF2.A07("player_instance_key", str2);
                    c51609OwF2.A07("playback_session_id", str2);
                }
                if (str == "tags_changed" && (c6Jh = qld.A05) != null) {
                    c51609OwF2.A02(c6Jh, "tag_metadata");
                }
                c51609OwF2.A07(AbstractC93724aA.A00(1577), qld.A0J);
                String str3 = qld.A0K;
                if (str3 != null) {
                    c51609OwF2.A07("start_state", str3);
                }
                String str4 = qld.A0F;
                if (str4 != null) {
                    c51609OwF2.A07("callsite_context", str4);
                }
                String str5 = qld.A0I;
                if (str5 != null) {
                    c51609OwF2.A07("reason", str5);
                }
                C51608OwE c51608OwE = qld.A04;
                if (c51608OwE != null) {
                    c51609OwF2.A02(c51608OwE, "error_metadata");
                }
                Boolean bool = qld.A06;
                if (bool != null) {
                    c51609OwF2.A03(AbstractC93724aA.A00(1232), bool);
                }
                Boolean bool2 = qld.A08;
                if (bool2 != null) {
                    c51609OwF2.A03("is_stalling", bool2);
                }
                Long l2 = qld.A0A;
                if (l2 != null) {
                    c51609OwF2.A06(AbstractC93724aA.A00(128), l2);
                }
                Long l3 = qld.A0D;
                if (l3 != null) {
                    c51609OwF2.A06("induced_start_stall_latency_ms", l3);
                } else {
                    c51609OwF2.A06("induced_start_stall_latency_ms", null);
                }
                Long l4 = qld.A0B;
                Long l5 = qld.A0C;
                if (l4 != null && l5 != null) {
                    c51609OwF2.A06(AbstractC93724aA.A00(1217), l4);
                    c51609OwF2.A06(AbstractC93724aA.A00(1218), l5);
                }
                Boolean bool3 = qld.A07;
                if (bool3 != null) {
                    c51609OwF2.A03(AbstractC44809L6o.A00(452), bool3);
                }
                Boolean bool4 = qld.A09;
                if (bool4 != null) {
                    c51609OwF2.A03("is_surface_valid", bool4);
                }
                c51609OwF = c51609OwF2;
            }
            arrayListA0t.add(c51609OwF);
        }
        C51611OwH c51611OwH = c52598Pq5.A00;
        InterfaceC90244Iz interfaceC90244Iz = c52598Pq5.A03;
        if (interfaceC90244Iz == null || (strAgm = interfaceC90244Iz.Agm()) == null) {
            strAgm = "";
        }
        C1NF c1nf = (C1NF) interfaceC12540aG;
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "media_playback_compound");
        C51588Ovu c51588Ovu = new C51588Ovu();
        c51588Ovu.A07("correlation_id", strAgm);
        if (c62112rgA00.isSampled() && c51611OwH != null) {
            c62112rgA00.A7h(c51611OwH, "required_metadata");
            A00(c51588Ovu, c62112rgA00, arrayListA0t);
        }
        if (c52598Pq5.A02.mEnableMediaPlaybackCompoundFast) {
            C62112rg c62112rgA002 = C1NF.A00(c1nf, c1od, "media_playback_compound_fast");
            C51589Ovv c51589Ovv = new C51589Ovv();
            c51589Ovv.A07("correlation_id", strAgm);
            if (!c62112rgA002.isSampled() || c51611OwH == null) {
                return;
            }
            c62112rgA002.A7h(c51611OwH, "required_metadata");
            A00(c51589Ovv, c62112rgA002, arrayListA0t);
        }
    }
}
