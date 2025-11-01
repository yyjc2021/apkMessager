package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes7.dex */
public final class H8Y implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C140926iV A04;
    public final /* synthetic */ Message A05;
    public final /* synthetic */ boolean A06;

    public H8Y(Context context, Intent intent, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, boolean z) {
        this.A06 = z;
        this.A04 = c140926iV;
        this.A05 = message;
        this.A02 = uri;
        this.A00 = context;
        this.A01 = intent;
        this.A03 = fbUserSession;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C140926iV c140926iV = this.A04;
        C140926iV.A03(c140926iV).A00("LinkHandlingHelper", AnonymousClass001.A0Z(th, "handleNonIABThirdPartyIntent launchSameKeyActivity: ", AnonymousClass001.A0k()));
        C140926iV.A02(c140926iV).A06();
        C34421GQn c34421GQnA05 = C140926iV.A05(c140926iV);
        Message message = this.A05;
        c34421GQnA05.A03(C0RG.A00, message == null ? null : message.A1f, "fb_deep_link_handle_failed", false);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        boolean zA1U = AnonymousClass001.A1U(obj);
        if (this.A06) {
            C140926iV c140926iV = this.A04;
            C5w7 c5w7A01 = C140926iV.A01(c140926iV);
            if (zA1U) {
                c5w7A01.A0G(this.A00, this.A01, this.A05);
                C140926iV.A02(c140926iV).A08();
            } else {
                c5w7A01.A0J(this.A00, this.A03, this.A05);
                C140926iV.A02(c140926iV).A06();
            }
        } else {
            str = zA1U ? null : "open_fb_url_when_user_matched_failed";
        }
        C140926iV c140926iV2 = this.A04;
        C34421GQn c34421GQnA05 = C140926iV.A05(c140926iV2);
        Message message = this.A05;
        c34421GQnA05.A03(C0RG.A00, message == null ? null : message.A1f, str, zA1U);
        C45651zZ c45651zZA02 = C140926iV.A02(c140926iV2);
        if (zA1U) {
            c45651zZA02.A08();
        } else {
            c45651zZA02.A06();
        }
        C140926iV.A03(c140926iV2).A00("LinkHandlingHelper", AbstractC10760Rg.A1D("handleNonIABThirdPartyIntent launchSameKeyActivity: ", zA1U));
    }
}
