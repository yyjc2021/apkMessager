package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.2Al */
/* loaded from: classes2.dex */
public final class C48212Al {
    public final C273418w A02 = C273518x.A00(16518);
    public final C273418w A01 = C273518x.A00(65824);
    public final C273418w A03 = C273518x.A00(16750);
    public final C273418w A00 = C273518x.A00(131160);

    public final void A00(C31768EsK c31768EsK, EnumC36231hP enumC36231hP, String str, String str2) {
        C24750yX.A0G(c31768EsK, 1);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A02.A00.get()), C1OD.A02, "messaging_search_client_latency_debug");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("query_id", c31768EsK.A05);
            c62112rgA00.A6X("query_length", Long.valueOf(c31768EsK.A03));
            c62112rgA00.A7f("surface_type", c31768EsK.A06);
            c62112rgA00.A7f("data_source", c31768EsK.A04.AxF());
            c62112rgA00.A7f("marker_name", str);
            c62112rgA00.A6X("item_count", Long.valueOf(c31768EsK.A00));
            c62112rgA00.A7u("rank_type", c31768EsK.A01);
            c62112rgA00.A6X("timestamp", Long.valueOf(((InterfaceC17960lN) this.A00.A00.get()).now()));
            String str3 = enumC36231hP != null ? enumC36231hP.loggingName : null;
            if (str3 == null) {
                str3 = "";
            }
            c62112rgA00.A7f("score_type", str3);
            c62112rgA00.A5N("is_value_model_ranking", Boolean.valueOf(c31768EsK.A02));
            c62112rgA00.A7f("search_session_id", c31768EsK.A07);
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA00.A7f("score_source", str2);
            c62112rgA00.A7f(TraceFieldType.NetworkType, ((FbNetworkManager) this.A01.A00.get()).A0J());
            c62112rgA00.A7f("mqtt_connection_status", ((C27U) this.A03.A00.get()).A01().toString());
            c62112rgA00.Beo();
        }
    }

    public final void A01(C31768EsK c31768EsK, String str) {
        if (c31768EsK != null) {
            A00(c31768EsK, null, str, null);
        }
    }
}
