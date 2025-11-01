package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.ArrayList;

/* renamed from: X.GaS */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34494GaS implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View.OnClickListener A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ G38 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    public ViewOnClickListenerC34494GaS(View.OnClickListener onClickListener, FbUserSession fbUserSession, G38 g38, String str, String str2, String str3, String str4, String str5, int i, boolean z) {
        this.A05 = str;
        this.A07 = str2;
        this.A03 = g38;
        this.A02 = fbUserSession;
        this.A06 = str3;
        this.A00 = i;
        this.A09 = z;
        this.A04 = str4;
        this.A08 = str5;
        this.A01 = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(1360885524);
        String str = this.A05;
        String str2 = this.A07;
        if (str2 != null) {
            G38 g38 = this.A03;
            FbUserSession fbUserSession = this.A02;
            String str3 = this.A06;
            int i = this.A00;
            boolean z = this.A09;
            String str4 = this.A04;
            String str5 = this.A08;
            GraphQlCallInput ezi = new EZI(36);
            ezi.A0A("commerce_item_id", "");
            ezi.A0A("feedback_form_id", str);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(63);
            c58472jeA0H.A09(AbstractC36434HSp.A00(126), Integer.valueOf(i));
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(62);
            c58472jeA0H2.A0A("id", str2);
            c58472jeA0H2.A0A("payload", str4);
            if (z) {
                c58472jeA0H2.A0A("followup_payload", str5);
            }
            arrayListA0t2.add(c58472jeA0H2);
            c58472jeA0H.A0B("questions", arrayListA0t2);
            arrayListA0t.add(c58472jeA0H);
            ezi.A0B("screens", arrayListA0t);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            ((C5LB) g38.A02.get()).A04(new C37818Hy0(fbUserSession, g38, str3, str, 0), ECI.A0p(C1O9.A02(fbUserSession), AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(C30845Ecw.class, "FeedbackFormStateSet", null, "input", "fbandroid", 363581484, 384, 3885439684L, 3885439684L, false, true)), 359481278645728L), "customer_feedback_form_status_mutation");
        }
        this.A01.onClick(view);
        C0DX.A0B(-272674052, iA05);
    }
}
