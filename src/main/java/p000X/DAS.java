package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DAS {
    public Context A00;
    public C0X0 A01;
    public Pj8 A02;
    public FbUserSession A03;
    public C34820Gfu A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public EA6 A0E;
    public C26189CXi A0F;
    public D4Z A0G;
    public CommunityMessagingJoinFlowEntrypoint A0H;
    public String A0I;
    public Function1 A0J;

    @NeverInline
    public static final C84103vV A00(DAS das) {
        return (C84103vV) C273418w.A0D(das.A09);
    }

    public static final void A01(FbUserSession fbUserSession, DAS das, Long l, Long l2, String str, String str2) throws NumberFormatException {
        long jA00 = C1289065j.A00(Long.parseLong(str2), C18O.A0c(str));
        das.A04(fbUserSession, C18O.A0c(str2), new C55269ReL(1, jA00, das, fbUserSession, l, l2), null, null, Long.parseLong(str), 0L);
    }

    public static final void A02(FbUserSession fbUserSession, DAS das, Long l, Long l2, String str, boolean z) {
        A03(fbUserSession, das, str, new C29733DxR(0, fbUserSession, l, das, l2, z));
    }

    public static final void A03(FbUserSession fbUserSession, DAS das, String str, Function1 function1) {
        A00(das).A03("load_join_flow_data_start");
        ((F87) AbstractC29061Hl.A04(das.A00, fbUserSession, 82841)).A01(new C22570Anp(28, function1, das, fbUserSession), str);
    }

    private final void A04(FbUserSession fbUserSession, Long l, Function0 function0, Function0 function02, Function0 function03, long j, long j2) {
        C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(this.A08);
        c27849D9s.A00 = C273418w.A01(c27849D9s.A03);
        A00(this).A03("fetch_join_flow_data_with_community_id_start");
        C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A04(this.A00, fbUserSession, 65699);
        c52742Wq.A0C(new GxX(fbUserSession, c52742Wq, this, l, function0, function02, function03, j), j, j2);
    }

    public final void A05(FbUserSession fbUserSession, String str, String str2) {
        AbstractC93764aE.A13(fbUserSession, str, str2);
        A01(fbUserSession, this, null, null, str, str2);
    }

    public final void A06(FbUserSession fbUserSession, String str, String str2, String str3, boolean z) {
        C22592AoB c22592AoBA00;
        C24750yX.A0I(fbUserSession, str);
        C24750yX.A0G(str2, 2);
        if (z) {
            c22592AoBA00 = null;
        } else {
            this.A04.ABM();
            c22592AoBA00 = C22592AoB.A00(this, 23);
        }
        A04(fbUserSession, str3 != null ? C18O.A0c(str3) : null, new C29114DnN(fbUserSession, this, str2, 2, z), new C29114DnN(fbUserSession, this, str3, 3, z), c22592AoBA00, Long.parseLong(str), Long.parseLong(str2));
    }

    public final void A07(FbUserSession fbUserSession, Function0 function0, long j, long j2) {
        C24750yX.A0G(fbUserSession, 0);
        C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(this.A08);
        c27849D9s.A01 = C273418w.A01(c27849D9s.A03);
        A04(fbUserSession, null, new C43388Kea(1, j, j2, this, function0, fbUserSession), null, null, j, j2);
    }

    public final void A08(FbUserSession fbUserSession, boolean z, String str) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        if (z) {
            C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(this.A08);
            c27849D9s.A00 = C273418w.A01(c27849D9s.A03);
            A00(this).A03("fetch_event_details_data_with_link_hash_start");
            C26189CXi c26189CXi = this.A0F;
            C29969E3k c29969E3k = new C29969E3k(6, fbUserSession, this);
            C22408Al8 c22408Al8A08 = C22408Al8.A08(fbUserSession, this, 33);
            C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
            C28520DcA c28520DcA = new C28520DcA(3, c22408Al8A08, c26189CXi, c29969E3k);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06(AbstractC76793hO.A00(180), str);
            C1E6.A0D(c28520DcA, c1obA0M.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BBF.class, null, "MessengerCommunityEventInviteLinkQuery", null, "fbandroid", null, -1049146915, 0, 1227567628L, 1227567628L, false, zA0Q))));
            return;
        }
        C43376KeO c43376KeO = new C43376KeO(fbUserSession, this, str, 11);
        C27849D9s c27849D9s2 = (C27849D9s) C273418w.A0D(this.A08);
        c27849D9s2.A00 = C273418w.A01(c27849D9s2.A03);
        A00(this).A03("fetch_join_flow_data_with_link_hash_start");
        C26189CXi c26189CXi2 = this.A0F;
        C22496Ama c22496AmaA00 = C22496Ama.A00(c43376KeO, this, fbUserSession, 5);
        C22408Al8 c22408Al8A082 = C22408Al8.A08(fbUserSession, this, 34);
        ((F87) AbstractC29061Hl.A04(c26189CXi2.A00, fbUserSession, 82841)).A00(new C22570Anp(31, c22408Al8A082, c26189CXi2, c22496AmaA00), false, Integer.valueOf(((C5R1) C273418w.A0D(c26189CXi2.A06)).A07()), Integer.valueOf(((C5R1) C273418w.A0D(c26189CXi2.A06)).A07()), str);
    }
}
