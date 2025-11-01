package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.GTm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34457GTm implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34119G7u A02;
    public final /* synthetic */ EnumC28011By A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public DialogInterfaceOnClickListenerC34457GTm(Context context, FbUserSession fbUserSession, C34119G7u c34119G7u, EnumC28011By enumC28011By, String str, String str2, String str3, String str4) {
        this.A02 = c34119G7u;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = str;
        this.A07 = str2;
        this.A06 = str3;
        this.A03 = enumC28011By;
        this.A04 = str4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C24750yX.A0G(dialogInterface, 0);
        C33771FvS c33771FvS = (C33771FvS) C273418w.A0D(this.A02.A00);
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        String str = this.A05;
        String str2 = this.A07;
        String str3 = this.A06;
        boolean zA1Z = AbstractC22357AkI.A1Z(str);
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C272118f.A01(100024);
        abstractC63092tJ.A09(455617538);
        ECI.A1O(abstractC63092tJ);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "group_id");
        C06T.A00(c06tA0Q, str2, "thread_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str3, "message_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        ListenableFuture listenableFutureA05 = C1O9.A02(fbUserSession).A05(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31000EfR.class, "ReportMessageToGroupAdminMutation", null, "input", "fbandroid", -1055661953, 384, 2936066215L, 2936066215L, false, zA1Z)), C1081055s.A01);
        C273418w.A0J(c33771FvS.A00, new EGA(7, fbUserSession, abstractC63092tJ, context), listenableFutureA05);
        EnumC28011By enumC28011By = this.A03;
        String str4 = this.A04;
        if (enumC28011By == EnumC28011By.A0E) {
            C22724AqU.A01(AbstractC165627oS.A0a(), new CommunityMessagingLoggerModel(null, null, str4, str, str2, null, "thread", "messenger", "user_report_message_to_admin", null, str3, null), "long_press");
        }
        dialogInterface.dismiss();
    }
}
