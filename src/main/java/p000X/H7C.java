package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7C implements Function {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C140926iV A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ EnumC93794aH A05;

    public H7C(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, EnumC93794aH enumC93794aH) {
        this.A03 = c140926iV;
        this.A02 = fbUserSession;
        this.A04 = message;
        this.A05 = enumC93794aH;
        this.A00 = context;
        this.A01 = uri;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        boolean zA0E;
        if (AnonymousClass001.A1U(obj)) {
            C140926iV c140926iV = this.A03;
            C34421GQn c34421GQnA05 = C140926iV.A05(c140926iV);
            FbUserSession fbUserSession = this.A02;
            Message message = this.A04;
            zA0E = true;
            c34421GQnA05.A03(C0RG.A01, message == null ? null : message.A1f, null, true);
            if (C140926iV.A0I(this.A05)) {
                C140926iV.A01(c140926iV).A0J(this.A00, fbUserSession, message);
            }
        } else {
            C140926iV c140926iV2 = this.A03;
            Context context = this.A00;
            Uri uri = this.A01;
            Message message2 = this.A04;
            zA0E = C140926iV.A0E(context, uri, c140926iV2, message2, this.A05);
            if (zA0E) {
                C140926iV.A05(c140926iV2).A03(C0RG.A03, message2 == null ? null : message2.A1f, null, true);
            }
        }
        return Boolean.valueOf(zA0E);
    }
}
