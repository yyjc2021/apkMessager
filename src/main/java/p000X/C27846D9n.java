package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.reels.data.fetch.C0174xdb699d7b;
import com.facebook.messaging.reels.data.fetch.C0175x29459f1e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.D9n */
/* loaded from: classes6.dex */
public final class C27846D9n {
    public final InterfaceC17960lN A00;
    public final C273418w A01;
    public final C0WC A02;
    public final C0WC A03;
    public final C0WC A04;
    public final C0WF A05;

    public C27846D9n(int i) {
        C0VW c0vwA00 = AbstractC07270Ab.A00(C17700kr.A00);
        this.A04 = c0vwA00;
        this.A05 = c0vwA00;
    }

    private final void A00(FbUserSession fbUserSession, Integer num, String str, int i, boolean z) {
        C27167Cpy c27167Cpy = (C27167Cpy) AbstractC29061Hl.A06(fbUserSession, 83146);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("request_type", "NORMAL");
        graphQlQueryParamSetA0U.A05("section_component_count", 10);
        graphQlQueryParamSetA0U.A06("render_location", "fb_shorts_tab");
        graphQlQueryParamSetA0U.A06("section_component_after_cursor", str);
        graphQlQueryParamSetA0U.A04("section_component_at_stream_enabled", Boolean.valueOf(z));
        graphQlQueryParamSetA0U.A05("section_component_at_stream_initial_count", Integer.valueOf(i));
        GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(110);
        graphQlCallInputA0H.A0A("referral_source", "fb_shorts_tab");
        graphQlCallInputA0H.A0A("surface_type", "TAB");
        GraphQlCallInput graphQlCallInputA0H2 = AbstractC22352AkD.A0H(87);
        Map map = c27167Cpy.A01;
        Collection<C26155CUl> collectionValues = map.values();
        ArrayList arrayListA1S = AnonymousClass177.A1S(collectionValues);
        for (C26155CUl c26155CUl : collectionValues) {
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(88);
            c58472jeA0H.A0A("objid", c26155CUl.A04);
            c58472jeA0H.A0A("qid", c26155CUl.A03);
            c58472jeA0H.A0A("feed_backend_data_serialized_payloads", c26155CUl.A02);
            c58472jeA0H.A09("timestamp", Integer.valueOf(c26155CUl.A00));
            c58472jeA0H.A09("vvt", Integer.valueOf(c26155CUl.A01));
            arrayListA1S.add(c58472jeA0H);
        }
        map.clear();
        graphQlCallInputA0H2.A0B("recent_vpvs_v2", arrayListA1S);
        graphQlCallInputA0H2.A09(AbstractC93724aA.A00(133), Integer.valueOf((int) AbstractC93734aB.A07(this.A00.now())));
        graphQlCallInputA0H.A06(graphQlCallInputA0H2, "real_time_ranking_context_data");
        C23923BRa c23923BRa = (C23923BRa) AbstractC12100Xa.A0a((List) this.A05.getValue(), 0);
        String str2 = c23923BRa != null ? c23923BRa.A03 : null;
        if (num == C0RG.A00 && str2 != null) {
            graphQlCallInputA0H.A0B("dedup_video_ids", C24750yX.A07(str2));
        }
        graphQlQueryParamSetA0U.A01(graphQlCallInputA0H, "video_feed_context_data");
        graphQlQueryParamSetA0U.A05("first_frame_thumbnail_width", Integer.valueOf((int) (AbstractC22356AkH.A0D().widthPixels * 0.5f)));
        graphQlQueryParamSetA0U.A05("first_frame_thumbnail_height", Integer.valueOf((int) (AbstractC22356AkH.A0D().heightPixels * 0.5f)));
        graphQlQueryParamSetA0U.A05("scale", Double.valueOf(2.0d));
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84783ws c84783ws = new C84783ws(BK2.class, null, "MessengerReelsChainingQuery", null, "fbandroid", null, 870113938, 0, 2870599909L, 2870599909L, false, true);
        AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        c84793wtA07.A04 = 0L;
        ((AbstractC91064Mx) c84793wtA07).A03 = 0L;
        C273418w.A0J(this.A01, C28534DcO.A00(this, 63), c1obA02.A06(c84793wtA07));
    }

    public static final void A01(C27846D9n c27846D9n, CUA cua) {
        FbUserSession fbUserSession = cua.A00;
        CSj cSj = (CSj) AbstractC29061Hl.A06(fbUserSession, 81942);
        Integer num = C0RG.A00;
        C273418w.A0G(cSj.A01);
        c27846D9n.A00(fbUserSession, num, null, C18N.A08(AbstractC165617oR.A0Q(cSj.A01), 72622901928723642L), C18N.A1X(C1CO.A05(cSj.A00), 72341426951953296L));
    }

    public void A02(Context context, CUA cua) {
        InterfaceC09530Lf c0175x29459f1e;
        int i;
        C0WC c0wc = this.A02;
        if (AbstractC22359AkK.A1a(c0wc)) {
            return;
        }
        C0VW.A00(null, true, (C0VW) c0wc);
        FbUserSession fbUserSession = cua.A00;
        CSj cSj = (CSj) AbstractC29061Hl.A06(fbUserSession, 81942);
        Integer num = cua.A01;
        int iIntValue = num.intValue();
        if (iIntValue != 2) {
            if (iIntValue == 0) {
                A01(this, cua);
                return;
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                HT4 ht4 = (HT4) this.A03.getValue();
                String strA0t = ht4 != null ? ht4.A0t(-77796550) : null;
                C273418w.A0G(cSj.A01);
                A00(fbUserSession, num, strA0t, C18N.A08(AbstractC165617oR.A0Q(cSj.A01), 72622901928789179L), C18N.A1X(AbstractC93734aB.A0o(cSj.A00, 0), 72341426951953296L));
                return;
            }
        }
        AbstractC93754aD.A13(context);
        boolean z = cua.A03;
        C43081up c43081upA10 = AbstractC93754aD.A10();
        if (z) {
            c0175x29459f1e = new C0174xdb699d7b(CoroutineExceptionHandler.Key, this);
            i = 4;
        } else {
            c0175x29459f1e = new C0175x29459f1e(CoroutineExceptionHandler.Key, this);
            i = 5;
        }
        AbstractC42681u7.A02(null, c0175x29459f1e, new C22471AmB(cua, context, this, null, i), c43081upA10, 2);
    }

    public C27846D9n() {
        this(0);
        this.A03 = AbstractC07270Ab.A00(null);
        this.A02 = AbstractC22357AkI.A16(false);
        this.A01 = AbstractC22354AkF.A0A();
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A00 = c17980lP;
    }
}
