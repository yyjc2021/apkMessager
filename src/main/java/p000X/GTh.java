package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class GTh implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ EnumC28011By A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public GTh(Context context, FbUserSession fbUserSession, C273418w c273418w, EnumC28011By enumC28011By, String str, String str2, String str3) {
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = str;
        this.A06 = str2;
        this.A03 = enumC28011By;
        this.A04 = str3;
        this.A02 = c273418w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            C33770FvR c33770FvR = (C33770FvR) C273418w.A0D(this.A02);
            FbUserSession fbUserSession = this.A01;
            Context context = this.A00;
            String str = this.A05;
            String str2 = this.A06;
            C24750yX.A0J(str, str2);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "group_id");
            C06T.A00(c06tA0Q, str2, "thread_id");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "", "message");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            ListenableFuture listenableFutureA05 = C1O9.A02(fbUserSession).A05(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C30999EfQ.class, "ReportChatToGroupAdminMutation", null, "input", "fbandroid", -992131323, 384, 872103242L, 872103242L, false, true)), C1081055s.A01);
            C273418w.A0J(c33770FvR.A00, ED8.A00(C273318u.A01(context, 100134), context, 21), listenableFutureA05);
            EnumC28011By enumC28011By = this.A03;
            String str3 = this.A04;
            if (enumC28011By == EnumC28011By.A0E) {
                C22724AqU.A01(AbstractC165627oS.A0a(), new CommunityMessagingLoggerModel(null, null, str3, str, str2, null, "thread_details", "messenger", "user_report_thread_to_admin", null, null, null), "long_press");
            }
            dialogInterface.dismiss();
        }
    }
}
