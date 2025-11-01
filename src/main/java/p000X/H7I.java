package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7I implements Function {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C140926iV A04;
    public final /* synthetic */ Message A05;
    public final /* synthetic */ ThreadKey A06;
    public final /* synthetic */ EnumC93794aH A07;
    public final /* synthetic */ String A08;

    public H7I(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH, String str, long j) {
        this.A04 = c140926iV;
        this.A00 = j;
        this.A05 = message;
        this.A03 = fbUserSession;
        this.A01 = context;
        this.A02 = uri;
        this.A07 = enumC93794aH;
        this.A06 = threadKey;
        this.A08 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        C140926iV c140926iV;
        C34421GQn c34421GQnA05;
        Message message;
        String str;
        String str2;
        String strA0t;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d != null) {
            ht4 = (HT4) abstractC1519679d.A03;
            if (ht4 != null) {
                ht4A0J = C18N.A0J(ht4, C30982Ef9.class, -1691312188, 1312034096);
            }
            if (ht4 != null || ht4A0J == null) {
                c140926iV = this.A04;
                C140926iV.A04(c140926iV).A01(C0RG.A15, this.A00);
                c34421GQnA05 = C140926iV.A05(c140926iV);
                message = this.A05;
                str = message != null ? message.A1f : null;
                str2 = "invalid_response";
            } else {
                HT4 ht4A0J2 = C18N.A0J(ht4A0J, C30981Ef8.class, -793235045, -188836676);
                if (ht4A0J2 == null || (strA0t = ht4A0J2.A0t(-861391249)) == null || !ht4A0J.getBooleanValue(-366859794)) {
                    c140926iV = this.A04;
                    C140926iV.A04(c140926iV).A01(C0RG.A1G, this.A00);
                    c34421GQnA05 = C140926iV.A05(c140926iV);
                    message = this.A05;
                    str = message != null ? message.A1f : null;
                    str2 = "no_app_found";
                } else {
                    Intent intentA0C = AbstractC93734aB.A0C();
                    String strA0Z = AbstractC10760Rg.A0Z(C33651cP.A1C, strA0t);
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0Z);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    intentA0C.setData(uriA04);
                    intentA0C.setPackage(this.A08);
                    if (uriA04 != null) {
                        C140926iV c140926iV2 = this.A04;
                        C34421GQn c34421GQnA052 = C140926iV.A05(c140926iV2);
                        Message message2 = this.A05;
                        c34421GQnA052.A06(message2 != null ? message2.A1f : null, "iab_launch_reason", "launch_same_key_instead");
                        C140926iV.A02(c140926iV2).A09(C0RG.A0C);
                        C140926iV.A04(c140926iV2).A00(this.A00, true);
                        C140926iV.A03(c140926iV2).A00("LinkHandlingHelper", "launchSameKeyActivity: launch_same_key_instead");
                        AbstractC10200Or.A0A(this.A01, intentA0C);
                        return true;
                    }
                    c140926iV = this.A04;
                    C140926iV.A04(c140926iV).A01(C0RG.A0u, this.A00);
                    c34421GQnA05 = C140926iV.A05(c140926iV);
                    message = this.A05;
                    str = message != null ? message.A1f : null;
                    str2 = "invalid_applink";
                }
            }
            c34421GQnA05.A06(str, "iab_launch_reason", str2);
            C140926iV.A02(c140926iV).A09(C0RG.A0C);
            ((GTB) C273418w.A0D(c140926iV.A0B)).A0C(this.A01, this.A02, this.A03, message, this.A06, this.A07);
            return true;
        }
        ht4 = null;
        ht4A0J = null;
        if (ht4 != null) {
            c140926iV = this.A04;
            C140926iV.A04(c140926iV).A01(C0RG.A15, this.A00);
            c34421GQnA05 = C140926iV.A05(c140926iV);
            message = this.A05;
            if (message != null) {
            }
            str2 = "invalid_response";
            c34421GQnA05.A06(str, "iab_launch_reason", str2);
            C140926iV.A02(c140926iV).A09(C0RG.A0C);
            ((GTB) C273418w.A0D(c140926iV.A0B)).A0C(this.A01, this.A02, this.A03, message, this.A06, this.A07);
        }
        return true;
    }
}
