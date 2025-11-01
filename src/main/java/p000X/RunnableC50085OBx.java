package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;

/* renamed from: X.OBx */
/* loaded from: classes9.dex */
public final class RunnableC50085OBx implements Runnable {
    public static final String __redex_internal_original_name = "ConsentPromptActionLauncher$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ N3N A01;

    public RunnableC50085OBx(FbUserSession fbUserSession, N3N n3n) {
        this.A01 = n3n;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x011b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String str;
        String str2;
        N3N n3n = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (n3n.A00.isShowing() || n3n.A04.isShowing()) {
            return;
        }
        if (n3n.A0E) {
            Context context = n3n.A01;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    n3n.A01();
                    return;
                }
            }
            n3n.A04.show();
            return;
        }
        if (n3n.A05 != null) {
            N3N.A00(fbUserSession, n3n);
            return;
        }
        Context context2 = n3n.A01;
        if (context2 instanceof Activity) {
            Activity activity2 = (Activity) context2;
            if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context2);
                IS9 is9 = new IS9();
                LrD lrD = new LrD(is9, c41681s6A0L, 0, 0);
                lrD.A01 = is9;
                lrD.A00 = c41681s6A0L;
                lrD.A0D();
                LithoView lithoViewA01 = LithoView.A01(context2, lrD.A01);
                Dialog dialog = n3n.A00;
                dialog.setContentView(lithoViewA01);
                dialog.show();
            }
        }
        if (n3n.A0C == null) {
            C47964MrF c47964MrF = (C47964MrF) n3n.A06.get();
            Either either = n3n.A03;
            MRB mrb = n3n.A0B;
            C48317MzB c48317MzB = new C48317MzB(fbUserSession, n3n);
            Context context3 = n3n.A01;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC165637oT.A11(1, either, mrb, context3);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, c47964MrF.A00);
            if (either.A02) {
                graphQlQueryParamSetA0U.A03("should_use_consent_flow_name");
                Preconditions.checkState(either.A02);
                str = (String) either.A00;
                str2 = "consent_flow_name";
            } else {
                graphQlQueryParamSetA0U.A04("should_use_consent_flow_name", false);
                Preconditions.checkState(!either.A02);
                str = (String) either.A01;
                str2 = "consent_prompt_config_enum";
            }
            graphQlQueryParamSetA0U.A06(str2, str);
            graphQlQueryParamSetA0U.A06(Property.SYMBOL_Z_ORDER_SOURCE, mrb.A00);
            Map map = mrb.A01;
            graphQlQueryParamSetA0U.A06("extra_params_json", map == null ? null : C0FA.A0D(map).toString());
            C84783ws c84783ws = new C84783ws(C45709Lip.class, null, "ConsentPromptActionQuery", null, "fbandroid", null, -272368830, 0, 1662999049L, 1662999049L, false, true);
            AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
            C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
            AbstractC93754aD.A1B(c84793wtA07, false);
            L9u l9uA00 = L9u.A00(either, c48317MzB, 33);
            C24750yX.A0C(AbstractC10760Rg.A0Z("fetch_consent_prompt_action_", (String) (either.A02 ? either.A00 : either.A01)));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c84793wtA07, 238113511187444L);
            SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA07);
            C273418w.A0J(c47964MrF.A01, l9uA00, settableFutureA06);
            C24750yX.A0F(settableFutureA06);
            n3n.A0C = settableFutureA06;
        }
    }
}
