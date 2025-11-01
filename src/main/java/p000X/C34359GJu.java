package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.GJu */
/* loaded from: classes7.dex */
public final class C34359GJu {
    public final C273418w A01 = C273318u.A00(81982);
    public final C273418w A00 = C273318u.A00(99965);

    public static final void A00(FbUserSession fbUserSession, C34359GJu c34359GJu, BroadcastFlowMnetItem broadcastFlowMnetItem, int i, long j) throws NumberFormatException {
        ArrayList arrayListA0t;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1807));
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
                    C30578ETf c30578ETf = new C30578ETf();
                    c30578ETf.A06("recipient_id", l);
                    c30578ETf.A01(enumC1079154t, "interop_user_type");
                    arrayListA0t.add(c30578ETf);
                }
            }
            c62112rgA0A.A7u("recipient_info", arrayListA0t);
            Long lA0l = C18N.A0l(broadcastFlowMnetItem.A02);
            c62112rgA0A.A6X("relative_position", lA0l);
            c62112rgA0A.A6X("absolute_position", C18N.A0l(broadcastFlowMnetItem.A00));
            ECJ.A10(c62112rgA0A, broadcastFlowMnetItem, lA0l, j);
            c62112rgA0A.A7f("r", broadcastFlowMnetItem.A0I);
            c62112rgA0A.A5q(broadcastFlowMnetItem.A00(), "rank_section");
            c62112rgA0A.A7f("target_type", broadcastFlowMnetItem.A0Q);
            c62112rgA0A.A7f("tile_badge", broadcastFlowMnetItem.A0R);
            c62112rgA0A.A6X("video_call_link_id", broadcastFlowMnetItem.A0B);
            ECJ.A12(c62112rgA0A, TraceFieldType.TransportType, i);
            c62112rgA0A.A7f("author_id", broadcastFlowMnetItem.A0C);
            c62112rgA0A.A7f("post_id", null);
            c62112rgA0A.A7f("reshare_author_id", broadcastFlowMnetItem.A0J);
            c62112rgA0A.A7f("reshare_post_id", null);
            c62112rgA0A.A7f("share_session_id", broadcastFlowMnetItem.A0M);
            c62112rgA0A.A5N("is_e2ee_share_eligible", broadcastFlowMnetItem.A08);
            int i2 = broadcastFlowMnetItem.A01;
            if (i2 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "entry_point", i2);
            } else {
                c62112rgA0A.A7f("entry_point", null);
            }
            c62112rgA0A.A6X("consistent_thread_fbid", broadcastFlowMnetItem.A09);
            c62112rgA0A.Beo();
        }
        C81393qD c81393qD = (C81393qD) C273418w.A0D(c34359GJu.A01);
        long j2 = broadcastFlowMnetItem.A04;
        String str = broadcastFlowMnetItem.A0N;
        String str2 = broadcastFlowMnetItem.A0E;
        String str3 = broadcastFlowMnetItem.A0I;
        if (C18N.A1X(C273418w.A09(c81393qD.A01), 36315563400111999L) || ECJ.A1R(c81393qD)) {
            ImmutableMap.Builder builderA15 = ECF.A15();
            builderA15.put("surface", XplatRemoteAsset.UNKNOWN);
            builderA15.put("product", "bcf");
            builderA15.put("target_id", Long.valueOf(j2));
            builderA15.put("timestamp_ms", Long.valueOf(C273418w.A00(c81393qD.A00)));
            long j3 = 0;
            if (str3 != null) {
                try {
                    j3 = Long.parseLong(str3);
                } catch (NumberFormatException unused) {
                }
            }
            builderA15.put("ranking_request_id", Long.valueOf(j3));
            builderA15.put("share_source", str);
            if (str2 == null) {
                str2 = "";
            }
            builderA15.put("share_type", str2);
            C81393qD.A03(fbUserSession, AbstractC93744aC.A0R(builderA15), 22);
        }
    }

    public final void A01(FbUserSession fbUserSession, BroadcastFlowMnetItem broadcastFlowMnetItem) throws NumberFormatException {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, broadcastFlowMnetItem);
        int i = broadcastFlowMnetItem.A03;
        boolean zA1P = AnonymousClass001.A1P(i, zA0Q ? 1 : 0);
        C34126G8c c34126G8c = (C34126G8c) C273418w.A0D(this.A00);
        ImmutableMap immutableMap = broadcastFlowMnetItem.A07;
        long j = broadcastFlowMnetItem.A04;
        Long lA00 = c34126G8c.A00(immutableMap, j, zA1P);
        if (lA00 == null) {
            C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new EG9(i, 0, fbUserSession, this, broadcastFlowMnetItem), j));
        } else {
            A00(fbUserSession, this, broadcastFlowMnetItem, i, lA00.longValue());
        }
    }
}
