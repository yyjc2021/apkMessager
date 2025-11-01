package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;

/* renamed from: X.GTe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34450GTe implements DialogInterface.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ C34666GdK A02;
    public final /* synthetic */ C135186Vo A03;
    public final /* synthetic */ User A04;
    public final /* synthetic */ String A05;

    public DialogInterfaceOnClickListenerC34450GTe(FbUserSession fbUserSession, ThreadSummary threadSummary, C34666GdK c34666GdK, C135186Vo c135186Vo, User user, String str) {
        this.A02 = c34666GdK;
        this.A00 = fbUserSession;
        this.A04 = user;
        this.A01 = threadSummary;
        this.A03 = c135186Vo;
        this.A05 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C135176Vn c135176Vn;
        User user;
        WeakReference weakReference;
        C34666GdK c34666GdK = this.A02;
        GDP gdp = c34666GdK.A06;
        FbUserSession fbUserSession = this.A00;
        if (C18P.A1Q(98344)) {
            long j = gdp.A00;
            if (j != 0) {
                gdp.A01.flowMarkPoint(j, "ban_confirm_click");
            }
        }
        User user2 = this.A04;
        ThreadSummary threadSummary = this.A01;
        c34666GdK.A01(fbUserSession, threadSummary, user2);
        C135186Vo c135186Vo = this.A03;
        if (c135186Vo != null && (user = (c135176Vn = c135186Vo.A00).A01) != null && (weakReference = c135176Vn.A02) != null && weakReference.get() != null) {
            C1CP c1cpA0j = ECH.A0j(user);
            c1cpA0j.A1p = !c135176Vn.A01.A1u;
            ThreadSummary threadSummary2 = c135176Vn.A00;
            if (threadSummary2 != null && C2P5.A0D(threadSummary2)) {
                c1cpA0j.A2A = !c135176Vn.A01.A1u;
            }
            c135176Vn.A01 = ECF.A11(c1cpA0j);
            c135176Vn.A06(fbUserSession);
            ((C6SV) c135176Vn.A02.get()).A00();
        }
        String str = this.A05;
        if (C18N.A1X(C18N.A0N(C34666GdK.A07), 18308870057250935L)) {
            ((AbstractC32837Fd4) C1C7.A03(c34666GdK.A05, fbUserSession, 100629)).A01(fbUserSession, AbstractC33420FpL.A00(ECI.A0O(threadSummary), FNA.A0c, user2.A17, str.equals("BAN")), new GvR(c34666GdK));
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "ban_action");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, user2.A17, "user_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(C31231EjD.class, "BusinessInboxBanFromPageMutation", null, null, "fbandroid", 1919129657, 0, 460379679L, 460379679L, false, true)), 367103207806489L);
        InterfaceC76673fl interfaceC76673fl = c34666GdK.A05;
        Integer num = C1C7.A00;
        C1E6.A0C(c34666GdK.A04, new C35940H8e(new C29931Lm(interfaceC76673fl, fbUserSession, 67903), fbUserSession, c34666GdK, threadSummary, user2, str, 2), listenableFutureA0p);
    }
}
