package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.AFe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21275AFe implements InterfaceC22174Ah2 {
    public long A00;
    public InterfaceC22229Ai7 A01;
    public C8E6 A02;
    public C200739fk A03;
    public C8EC A04;
    public Map A05;

    @Override // p000X.InterfaceC22174Ah2
    public void ATv(Map map) {
        C200739fk c200739fk = this.A03;
        if (c200739fk != null) {
            map.put("av_synchronizer_type", "TimestampAVSynchronizer");
            long j = c200739fk.A06;
            if (j > 0) {
                map.put("synchronizer_tthd", String.valueOf(j - c200739fk.A07));
                map.put("synchronizer_have_data_ts_diff_ms", String.valueOf(c200739fk.A05));
                map.put("synchronizer_audio_catchup_amount_ms", String.valueOf(c200739fk.A00));
                map.put("synchronizer_video_catchup_amount_ms", String.valueOf(c200739fk.A08));
            } else {
                map.put("synchronizer_tthd", "no_data");
            }
            map.put("recording_sync_num_processed_audio", String.valueOf(c200739fk.A02));
            map.put("recording_sync_num_processed_video", String.valueOf(c200739fk.A0A));
            map.put("recording_sync_time_since_audio_heartbeat", String.valueOf(System.currentTimeMillis() - c200739fk.A01));
            map.put("recording_sync_time_since_video_heartbeat", String.valueOf(System.currentTimeMillis() - c200739fk.A09));
        }
    }

    @Override // p000X.InterfaceC22174Ah2
    public void CiY(C8E6 c8e6, C8EC c8ec, Map map) {
        AbstractC93764aE.A13(map, c8ec, c8e6);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (((InterfaceC22248AiS) entryA13.getValue()).BW2()) {
                AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
            }
        }
        this.A05 = linkedHashMapA10;
        this.A02 = c8e6;
        this.A04 = c8ec;
    }

    @Override // p000X.InterfaceC22174Ah2
    public void DCp(C209439xZ c209439xZ, InterfaceC22013AeB interfaceC22013AeB) {
        Collection<InterfaceC22248AiS> collectionValues;
        C03G c03g = new C03G();
        C03G c03g2 = new C03G();
        C0BN c0bn = new C0BN();
        C03G c03g3 = new C03G();
        C0BN c0bn2 = new C0BN();
        C0BN c0bn3 = new C0BN();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        InterfaceC22229Ai7 interfaceC22229Ai7 = this.A01;
        interfaceC22229Ai7.A8h("av_synchronizer_type", "TimestampAVSynchronizer");
        C200739fk c200739fk = new C200739fk();
        c200739fk.A0B = interfaceC22229Ai7;
        c200739fk.A04 = -1L;
        c200739fk.A03 = -1L;
        c200739fk.A07 = System.currentTimeMillis();
        c200739fk.A06 = -1L;
        c200739fk.A05 = -1L;
        c200739fk.A01 = -1L;
        c200739fk.A09 = -1L;
        c200739fk.A00 = -1L;
        c200739fk.A08 = -1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c200739fk;
        Map map = this.A05;
        if (map == null || (collectionValues = map.values()) == null) {
            return;
        }
        for (InterfaceC22248AiS interfaceC22248AiS : collectionValues) {
            if (interfaceC22248AiS.BW2()) {
                interfaceC22248AiS.DBe(c209439xZ.A00(), new C21274AFd(interfaceC22013AeB, interfaceC22248AiS, this, atomicBoolean, c0bn2, c0bn3, c0bn, c03g3, c03g, c03g2));
            }
        }
    }
}
