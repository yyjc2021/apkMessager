package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.GJt */
/* loaded from: classes7.dex */
public final class C34358GJt {
    public final C273418w A01 = C273318u.A00(81982);
    public final C273418w A00 = C273318u.A00(99965);

    public static final void A00(FbUserSession fbUserSession, C34358GJt c34358GJt, BroadcastFlowMnetItem broadcastFlowMnetItem, String str, String str2, long j) throws NumberFormatException {
        ArrayList arrayListA0t;
        boolean z;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1806));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("bcf_session_id", broadcastFlowMnetItem.A0D);
            c62112rgA0A.A7f("media_type", broadcastFlowMnetItem.A0F);
            c62112rgA0A.A7f("query_session_id", broadcastFlowMnetItem.A0H);
            ImmutableMap immutableMap = broadcastFlowMnetItem.A07;
            if (immutableMap == null) {
                arrayListA0t = null;
            } else {
                arrayListA0t = AnonymousClass001.A0t();
                C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMap.entrySet());
                while (c4ggA0e.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
                    C24750yX.A0F(entryA13);
                    Long l = (Long) entryA13.getKey();
                    EnumC1079154t enumC1079154t = (EnumC1079154t) entryA13.getValue();
                    C30577ETe c30577ETe = new C30577ETe();
                    c30577ETe.A06("recipient_id", l);
                    c30577ETe.A01(enumC1079154t, "interop_user_type");
                    arrayListA0t.add(c30577ETe);
                }
            }
            c62112rgA0A.A7u("recipient_info", arrayListA0t);
            Long lA0l = C18N.A0l(broadcastFlowMnetItem.A02);
            c62112rgA0A.A6X("relative_position", lA0l);
            c62112rgA0A.A6X("absolute_position", C18N.A0l(broadcastFlowMnetItem.A00));
            String str3 = broadcastFlowMnetItem.A0I;
            c62112rgA0A.A7f(TraceFieldType.RequestID, str3);
            ECJ.A10(c62112rgA0A, broadcastFlowMnetItem, lA0l, j);
            c62112rgA0A.A7f("r", str3);
            FOT fotA00 = broadcastFlowMnetItem.A00();
            c62112rgA0A.A5q(fotA00, "rank_section");
            c62112rgA0A.A7f("target_type", broadcastFlowMnetItem.A0Q);
            c62112rgA0A.A7f("tile_badge", broadcastFlowMnetItem.A0R);
            c62112rgA0A.A6X("video_call_link_id", broadcastFlowMnetItem.A0B);
            c62112rgA0A.A6X("contact_share_id", broadcastFlowMnetItem.A0A);
            ECJ.A12(c62112rgA0A, TraceFieldType.TransportType, broadcastFlowMnetItem.A03);
            c62112rgA0A.A7f("author_id", broadcastFlowMnetItem.A0C);
            c62112rgA0A.A7f("post_id", null);
            c62112rgA0A.A7f("reshare_author_id", broadcastFlowMnetItem.A0J);
            c62112rgA0A.A7f("reshare_post_id", null);
            c62112rgA0A.A7f("target_id", str);
            c62112rgA0A.A7f("share_session_id", broadcastFlowMnetItem.A0M);
            c62112rgA0A.A7f("local_data_id", str2);
            c62112rgA0A.A5N("is_e2ee_share_eligible", broadcastFlowMnetItem.A08);
            int i = broadcastFlowMnetItem.A01;
            if (i != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "entry_point", i);
            } else {
                c62112rgA0A.A7f("entry_point", null);
            }
            c62112rgA0A.A6X("consistent_thread_fbid", broadcastFlowMnetItem.A09);
            C24750yX.A0C(fotA00);
            AbstractC33351Fo6 abstractC33351Fo6 = AbstractC33351Fo6.$redex_init_class;
            switch (fotA00.ordinal()) {
                case 0:
                case 4:
                case 5:
                case 6:
                case 8:
                case 9:
                case 15:
                    z = false;
                    break;
                default:
                    z = true;
                    break;
            }
            c62112rgA0A.A5N("is_search", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
        C81393qD c81393qD = (C81393qD) C273418w.A0D(c34358GJt.A01);
        long j2 = broadcastFlowMnetItem.A04;
        String str4 = broadcastFlowMnetItem.A0N;
        String str5 = broadcastFlowMnetItem.A0E;
        String str6 = broadcastFlowMnetItem.A0I;
        if (C18N.A1X(C273418w.A09(c81393qD.A01), 36315563400111999L) || ECJ.A1R(c81393qD)) {
            ImmutableMap.Builder builderA15 = ECF.A15();
            builderA15.put("surface", XplatRemoteAsset.UNKNOWN);
            builderA15.put("product", "bcf");
            builderA15.put("target_id", Long.valueOf(j2));
            builderA15.put("timestamp_ms", Long.valueOf(C273418w.A00(c81393qD.A00)));
            long j3 = 0;
            if (str6 != null) {
                try {
                    j3 = Long.parseLong(str6);
                } catch (NumberFormatException unused) {
                }
            }
            builderA15.put("ranking_request_id", Long.valueOf(j3));
            builderA15.put("share_source", str4);
            if (str5 == null) {
                str5 = "";
            }
            builderA15.put("share_type", str5);
            C81393qD.A03(fbUserSession, AbstractC93744aC.A0R(builderA15), 21);
        }
    }

    public final void A01(FbUserSession fbUserSession, BroadcastFlowMnetItem broadcastFlowMnetItem, String str) throws NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1T = AbstractC93754aD.A1T(broadcastFlowMnetItem.A03, 1);
        C0M4 c0m4 = this.A00.A00;
        C34126G8c c34126G8c = (C34126G8c) c0m4.get();
        ImmutableMap immutableMap = broadcastFlowMnetItem.A07;
        long j = broadcastFlowMnetItem.A04;
        Long lA00 = c34126G8c.A00(immutableMap, j, zA1T);
        if (lA00 == null) {
            C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new C35650Gwz(this, fbUserSession, broadcastFlowMnetItem, str, 7), j));
            return;
        }
        long jLongValue = lA00.longValue();
        C34126G8c c34126G8c2 = (C34126G8c) c0m4.get();
        String string = broadcastFlowMnetItem.A0P;
        if (zA1T) {
            string = (immutableMap != null && immutableMap.size() == 1 && C18N.A1X(C273418w.A09(c34126G8c2.A00), 36320412413673797L)) ? ((Map.Entry) ((ImmutableCollection) immutableMap.entrySet()).asList().get(0)).getKey().toString() : null;
        }
        A00(fbUserSession, this, broadcastFlowMnetItem, string, str, jLongValue);
    }
}
