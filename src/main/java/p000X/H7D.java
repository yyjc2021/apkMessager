package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7D implements Function {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C140926iV A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ String A05;

    public H7D(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, String str) {
        this.A03 = c140926iV;
        this.A04 = message;
        this.A01 = uri;
        this.A00 = context;
        this.A05 = str;
        this.A02 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        C140926iV c140926iV = this.A03;
        C34421GQn c34421GQnA05 = C140926iV.A05(c140926iV);
        Message message = this.A04;
        String str = message == null ? null : message.A1f;
        c34421GQnA05.A07(str, "is_auto_login_eligible", zA1U);
        boolean z = true;
        C140926iV.A02(c140926iV).A0A(true);
        if (zA1U) {
            C45651zZ c45651zZA02 = C140926iV.A02(c140926iV);
            Integer num = C0RG.A00;
            c45651zZA02.A09(num);
            Intent intentA0D = AbstractC93734aB.A0D(GJO.A00(this.A01, num));
            Context context = this.A00;
            boolean zA01 = GPM.A01(context, intentA0D);
            C140926iV.A05(c140926iV).A07(str, "is_auto_login_intent_resolvable_to_one_component", zA01);
            C140926iV.A02(c140926iV).A09(C0RG.A01);
            if (zA01) {
                String str2 = this.A05;
                if (str2 != null) {
                    C7Zk.A01(intentA0D, str2);
                }
                boolean zA0A = AbstractC10200Or.A0A(context, intentA0D);
                C140926iV.A03(c140926iV).A00("LinkHandlingHelper", AbstractC10760Rg.A1D("tryHandleWebUrlAutoLogin launchSameKeyActivity result: ", zA0A));
                C140926iV.A05(c140926iV).A03(num, str, null, zA0A);
                C140926iV.A02(c140926iV).A08();
            } else {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
