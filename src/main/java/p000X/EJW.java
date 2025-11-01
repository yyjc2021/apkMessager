package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class EJW implements CallerContextable {
    public static final String A0A;
    public static final String __redex_internal_original_name = "MontageViewerFollowerSeenCountSubscription";
    public int A00;
    public C118805ie A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public final C95214d3 A04;
    public final C1Ae A05;
    public final C273418w A06;
    public final C273418w A07;
    public final ExecutorService A08;
    public final Context A09;

    static {
        String name = EJW.class.getName();
        C24750yX.A0C(name);
        A0A = name;
    }

    public EJW(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A09 = AbstractC165607oQ.A07(interfaceC76673fl);
        this.A04 = (C95214d3) AbstractC272018e.A09(interfaceC76673fl, 49455);
        this.A07 = AbstractC165607oQ.A0J();
        this.A08 = ECI.A19();
        this.A06 = C273318u.A03(interfaceC76673fl, 65947);
    }

    public static final ImmutableList A00(C58462jc c58462jc) {
        if (c58462jc != null) {
            ImmutableList immutableListA0a = c58462jc.A0a(-1460929019, C58462jc.class);
            if (!immutableListA0a.isEmpty()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(immutableListA0a);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4 = (HT4) c4ggA0e.next();
                    HT4 ht42 = (HT4) ht4.A0L(266399994, C58462jc.class, -1551541261);
                    String strA0t = ht42 != null ? ht42.A0t(3373707) : null;
                    String strA0t2 = ht4.A0t(3355);
                    if (strA0t2 != null && strA0t != null) {
                        builder.add((Object) new MontageUser(new UserKey(EnumC27841Bf.FACEBOOK, strA0t2), strA0t, 0L));
                    }
                }
                return builder.build();
            }
        }
        return null;
    }

    public static final void A01(FbUserSession fbUserSession, C30355EJn c30355EJn, EJX ejx, EJW ejw) {
        if (c30355EJn != null) {
            ejw.A00 = c30355EJn.getIntValue(-1562837835);
            ejw.A02 = AbstractC30356EJo.A0C(AbstractC165607oQ.A0x(AbstractC165647oU.A0K(c30355EJn, C58462jc.class, -80658447, -608186141), C30361EJt.class, 2050018379, -715080091));
            ejw.A03 = A00(C18N.A0K(AbstractC165647oU.A0K(c30355EJn, C58462jc.class, -678271974, -942313021), -1443070655, 1986364547));
        }
        A03(fbUserSession, ejx, ejw);
    }

    public static final void A02(FbUserSession fbUserSession, EGJ egj, EJX ejx, EJW ejw) {
        String str = ejx.A00;
        if (AbstractC18140lj.A0d(str, "sent", false)) {
            return;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("story_id", str);
        graphQlQueryParamSetA0U.A04("include_participants", false);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84783ws c84783ws = new C84783ws(C30353EJl.class, null, "FollowerSeenCountQuery", null, "fbandroid", null, -1853566911, 0, 3964367243L, 3964367243L, false, true);
        AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A04 = 0L;
        AbstractC93734aB.A1N(c84793wtA00, 1567251216773138L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA00);
        C273418w.A0J(ejw.A07, new C30357EJp(10, fbUserSession, ejw, ejx, egj), c85303yDA03);
    }

    public static final void A03(FbUserSession fbUserSession, EJX ejx, EJW ejw) {
        if (C0DB.A01(ejw.A02)) {
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("messageId", ejx.A00);
        bundleA0G.putParcelableArrayList("overlays", AnonymousClass001.A0v(ejw.A02));
        C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(EJW.class), ECH.A0A(ejw.A06), "update_montage_interactive_feedback_overlays", 2018352128);
        C24750yX.A0C(c1erA00);
        C1ER.A00(c1erA00, true);
    }

    @NeverInline
    public final void A04() {
        C118805ie c118805ie = this.A01;
        if (c118805ie != null) {
            c118805ie.A00();
            this.A01 = null;
        }
        this.A04.A0C();
        this.A02 = null;
        this.A03 = null;
    }
}
