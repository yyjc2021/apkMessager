package p000X;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qiv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53920Qiv {
    public final long A00;
    public final InterfaceC56076RvQ A01;
    public final Map A02;
    public final Map A03;

    public C53920Qiv(InterfaceC56076RvQ interfaceC56076RvQ, Map map) {
        C24750yX.A0G(interfaceC56076RvQ, 2);
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A02 = mapA0w;
        if (map != null) {
            mapA0w.putAll(map);
        }
        this.A01 = interfaceC56076RvQ;
        this.A00 = interfaceC56076RvQ.now();
        this.A03 = AnonymousClass001.A0w();
    }

    public static final void A00(C53920Qiv c53920Qiv, C53774Qan c53774Qan, String str, String str2, JSONObject jSONObject, int i) throws JSONException {
        C52815Ptt c52815Ptt = new C52815Ptt();
        c52815Ptt.A01 = str2;
        c52815Ptt.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        long jA0A = AbstractC93754aD.A0A(C18N.A0m(c52815Ptt, c53920Qiv.A03));
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put("target_bit_rate", String.valueOf(c53774Qan.A0I));
        mapA0w2.put("target_height", String.valueOf(c53774Qan.A0B));
        mapA0w2.put("target_width", String.valueOf(c53774Qan.A0D));
        mapA0w2.put("target_frame_rate", String.valueOf(c53774Qan.A0A));
        mapA0w2.put("transcode_file_size", String.valueOf(c53774Qan.A0G));
        mapA0w2.put("is_last_segment", String.valueOf(c53774Qan.A0O));
        mapA0w2.put("segment_duration", String.valueOf(c53774Qan.A0J));
        C53926Qj3 c53926Qj3 = c53774Qan.A0K;
        String str3 = c53926Qj3.A0N;
        if (str3 != null) {
            mapA0w2.put("target_codec_profile", str3);
        }
        String str4 = c53926Qj3.A0L;
        if (str4 != null) {
            mapA0w2.put("encoder_name", str4);
        }
        String str5 = c53926Qj3.A0K;
        if (str5 != null) {
            mapA0w2.put("decoder_name", str5);
        }
        mapA0w.putAll(mapA0w2);
        if (jSONObject != null) {
            AbstractC93744aC.A1M(jSONObject, "debug", mapA0w);
        }
        Q8H.A00(c53926Qj3, mapA0w);
        c53920Qiv.A01(c52815Ptt, null, str, mapA0w, InterfaceC56076RvQ.A00(c53920Qiv.A01, jA0A));
    }

    private final void A01(C52815Ptt c52815Ptt, Exception exc, String str, Map map, long j) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(this.A02);
        mapA0w.putAll(map);
        if (c52815Ptt != null) {
            mapA0w.put("segment_type", C24750yX.A04(c52815Ptt.A01));
            mapA0w.put("segment_id", String.valueOf(c52815Ptt.A00));
        }
        Q8G.A00(this.A01, exc, str, mapA0w, j);
    }

    public final synchronized void A02(C53926Qj3 c53926Qj3) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Q8H.A00(c53926Qj3, mapA0w);
        A01(null, null, "media_upload_segmented_transcode_cancel", mapA0w, InterfaceC56076RvQ.A00(this.A01, this.A00));
    }

    public final synchronized void A03(C53926Qj3 c53926Qj3, Exception exc) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Q8H.A00(c53926Qj3, mapA0w);
        A01(null, exc, C18M.A00(1559), mapA0w, InterfaceC56076RvQ.A00(this.A01, this.A00));
    }

    public final synchronized void A04(String str, JSONObject jSONObject, int i) {
        C24750yX.A0G(str, 0);
        C52815Ptt c52815Ptt = new C52815Ptt();
        c52815Ptt.A01 = str;
        c52815Ptt.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03.put(c52815Ptt, Long.valueOf(this.A01.now()));
        HashMap mapA0w = AnonymousClass001.A0w();
        if (jSONObject != null) {
            AbstractC93744aC.A1M(jSONObject, "debug", mapA0w);
        }
        A01(c52815Ptt, null, C18M.A00(1560), mapA0w, -1L);
    }
}
