package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Av2 */
/* loaded from: classes6.dex */
public final class C22991Av2 {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    public final void A00(FbUserSession fbUserSession, EA4 ea4, String str, String str2) throws Resources.NotFoundException {
        Context context = this.A00;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190152);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190021);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000f);
        C64352vo c64352vo = new C64352vo(28);
        String str3 = (String) AbstractC93744aC.A0f(this.A01, 66270);
        c64352vo.A08("page_id", str);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        if (str2 == null) {
            str2 = "";
        }
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(anonymousClass067, str2, "hashed_id"), c64352vo.A00, "chat_plugin_hashed_id_data");
        c64352vo.A09("cover_photo_height", dimensionPixelOffset);
        c64352vo.A09("cover_photo_width", dimensionPixelOffset2);
        c64352vo.A09("profile_image_size", dimensionPixelOffset3);
        c64352vo.A07("scaling_factor", Double.valueOf(Double.parseDouble(AbstractC84813wv.A01().serverValue)));
        c64352vo.A08("icebreaker_location", "ANDROID_WELCOME_PAGE");
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(170);
        c58472jeA0H.A0A("user_id", str3);
        c64352vo.A05(c58472jeA0H, "processed_message_params");
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A0C(3600L);
        c84793wtA00.A0B(3600L);
        ea4.CD1();
        C5LB c5lb = (C5LB) C273418w.A0D(this.A03);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 325978678454281L);
        c5lb.A04(new C22997Av8(ea4, this, 0), AbstractC119455kA.A00(c1obA02.A03(c84793wtA00)), "fetch_landing_page_task");
    }
}
