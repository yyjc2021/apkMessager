package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.widget.text.BetterButton;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes8.dex */
public final class K00 implements View.OnClickListener {
    public final /* synthetic */ EnumC40003IyS A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C39223Ijg A02;
    public final /* synthetic */ C118265hN A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public K00(EnumC40003IyS enumC40003IyS, FbUserSession fbUserSession, C39223Ijg c39223Ijg, C118265hN c118265hN, String str, String str2, String str3) {
        this.A02 = c39223Ijg;
        this.A06 = str;
        this.A01 = fbUserSession;
        this.A03 = c118265hN;
        this.A00 = enumC40003IyS;
        this.A05 = str2;
        this.A04 = str3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int iA05 = C0DX.A05(916080613);
        C39223Ijg c39223Ijg = this.A02;
        CallerContext callerContext = C39223Ijg.A08;
        BetterButton betterButton = c39223Ijg.A07;
        String str2 = "actionButton";
        if (betterButton != null) {
            if (betterButton.getText() != null) {
                BetterButton betterButton2 = c39223Ijg.A07;
                if (betterButton2 != null) {
                    CharSequence text = betterButton2.getText();
                    String str3 = this.A06;
                    if (C24750yX.areEqual(text, str3)) {
                        if (C24750yX.areEqual(c39223Ijg.getResources().getString(2132023418), str3)) {
                            C39223Ijg.A00(c39223Ijg, this.A03);
                        }
                    }
                    C0DX.A0B(62361344, iA05);
                    return;
                }
            }
            EnumC40003IyS enumC40003IyS = EnumC40003IyS.CAN_JOIN;
            EnumC40003IyS enumC40003IyS2 = this.A00;
            if ((enumC40003IyS == enumC40003IyS2 || EnumC40003IyS.CAN_REQUEST == enumC40003IyS2) && (str = this.A05) != null) {
                FbUserSession fbUserSession = this.A01;
                String str4 = this.A04;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "group_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "messenger_group_attachment", Property.SYMBOL_Z_ORDER_SOURCE);
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C38027I4u.class, "GroupRequestToJoinMutation", null, "input", "fbandroid", 127692528, 384, 2911899329L, 2911899329L, false, true));
                Object obj = HTY.A01;
                UB1 ub1NewTreeBuilder = C58482jf.A00().newTreeBuilder("Group", C7H5.class, -829199722);
                C24750yX.A0C(ub1NewTreeBuilder);
                C7BM c7bm = (C7BM) ub1NewTreeBuilder;
                c7bm.setString("id", str);
                c7bm.A00(EnumC40003IyS.REQUESTED, AbstractC56223RyW.A00(235));
                c99824lLA02.A0B(c7bm);
                ListenableFuture listenableFutureA04 = C1O9.A02(fbUserSession).A04(c99824lLA02);
                C5LB c5lb = c39223Ijg.A06;
                if (c5lb == null) {
                    str2 = "tasksManager";
                } else {
                    c5lb.A04(new C37815Hxx(str4, c39223Ijg, 0), listenableFutureA04, EnumC39722Itr.A02);
                    BetterButton betterButton3 = c39223Ijg.A07;
                    if (betterButton3 != null) {
                        betterButton3.setText(this.A06);
                        BetterButton betterButton4 = c39223Ijg.A07;
                        if (betterButton4 != null) {
                            betterButton4.setEnabled(false);
                        }
                    }
                }
            }
            C0DX.A0B(62361344, iA05);
            return;
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
