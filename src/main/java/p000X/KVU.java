package p000X;

import android.content.Context;
import android.widget.LinearLayout;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.litho.LithoView;
import com.facebook.widget.RoundedCornersFrameLayout;

/* loaded from: classes8.dex */
public final class KVU implements Runnable {
    public static final String __redex_internal_original_name = "ZeroNativeTemplateDialogController$6$1";
    public final /* synthetic */ GraphQLResult A00;
    public final /* synthetic */ HXI A01;

    public KVU(GraphQLResult graphQLResult, HXI hxi) {
        this.A01 = hxi;
        this.A00 = graphQLResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        HXI hxi = this.A01;
        Context context = (Context) hxi.A01;
        C38393IJq c38393IJqA05 = C38677IUs.A05(AbstractC22352AkD.A0L(context));
        c38393IJqA05.A2P(AbstractC36438HSt.A0g(C18N.A0J((HT4) ((AbstractC1519679d) this.A00).A03, I7L.class, 1572945964, -1508355961)));
        C38677IUs c38677IUsA2N = c38393IJqA05.A2N();
        C42024Ju1 c42024Ju1 = (C42024Ju1) hxi.A00;
        if (c42024Ju1.A03 != null) {
            LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
            if (c42024Ju1.A00 == -1.0f) {
                c42024Ju1.A00 = AbstractC36435HSq.A02(context, 24.0f);
            }
            LithoView lithoViewA0h = AbstractC36438HSt.A0h(c38677IUsA2N, AbstractC22352AkD.A0L(context));
            lithoViewA0h.setLayoutParams(layoutParamsA0X);
            RoundedCornersFrameLayout roundedCornersFrameLayout = new RoundedCornersFrameLayout(context);
            float f = c42024Ju1.A00;
            roundedCornersFrameLayout.A0U(f, f, 0.0f, 0.0f);
            roundedCornersFrameLayout.setLayoutParams(layoutParamsA0X);
            c42024Ju1.A03.A0D(false);
            roundedCornersFrameLayout.addView(lithoViewA0h, layoutParamsA0X);
            c42024Ju1.A03.A08(K61.A00);
            c42024Ju1.A03.setCancelable(true);
            c42024Ju1.A03.setCanceledOnTouchOutside(true);
            c42024Ju1.A03.setContentView(roundedCornersFrameLayout, layoutParamsA0X);
            JWM jwm = (JWM) c42024Ju1.A0H.get();
            C0M4 c0m4 = jwm.A01.A00;
            AbstractC22355AkG.A0b(c0m4).flowMarkPoint(jwm.A00, "transition_bottomsheet_rendered");
            AbstractC22355AkG.A0b(c0m4).flowEndSuccess(jwm.A00);
            jwm.A00 = 0L;
        }
    }
}
