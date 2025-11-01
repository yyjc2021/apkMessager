package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.model.MontageCard;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class EH3 {
    public final C273418w A00;
    public final C273418w A01;
    public final C30291EGv A02;
    public final Context A03;
    public final Executor A04;
    public final Executor A05;

    public EH3(Context context, C30291EGv c30291EGv) {
        this.A02 = c30291EGv;
        this.A03 = context;
        C27791Ba.A00(context, 68048);
        this.A00 = C273518x.A00(99625);
        this.A05 = ECI.A17();
        this.A04 = AbstractC93734aB.A1F(16445);
        this.A01 = C273318u.A01(context, 101134);
    }

    public final void A00(FbUserSession fbUserSession, MontageCard montageCard) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, montageCard);
        String str = montageCard.A0G;
        C24750yX.A0C(str);
        if (C24750yX.A0W("sent", zA0Q ? 1 : 0, str) || montageCard.A0N) {
            return;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("story_id", str);
        graphQlQueryParamSetA0U.A03("include_participants");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84783ws c84783ws = new C84783ws(C30353EJl.class, null, "FollowerSeenCountQuery", null, "fbandroid", null, -1853566911, 0, 3964367243L, 3964367243L, false, zA0Q);
        AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A04 = 0L;
        AbstractC93734aB.A1N(c84793wtA00, 1567251216773138L);
        C1E6.A0E(new EGA(20, montageCard, this, fbUserSession), c1obA02.A03(c84793wtA00), this.A05);
    }
}
