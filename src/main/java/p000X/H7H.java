package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7H implements Function {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C140926iV A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ EnumC93794aH A06;

    public H7H(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        this.A03 = c140926iV;
        this.A04 = message;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = uri;
        this.A06 = enumC93794aH;
        this.A05 = threadKey;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        if (!AnonymousClass001.A1U(obj)) {
            return false;
        }
        C140926iV c140926iV = this.A03;
        C140926iV.A02(c140926iV).A0B(false);
        C140926iV.A02(c140926iV).A09(C0RG.A0C);
        C34421GQn c34421GQnA05 = C140926iV.A05(c140926iV);
        Message message = this.A04;
        c34421GQnA05.A06(message == null ? null : message.A1f, "iab_launch_reason", "different_user");
        ((GTB) C273418w.A0D(c140926iV.A0B)).A0C(this.A00, this.A01, this.A02, message, this.A05, this.A06);
        return AnonymousClass001.A0K();
    }
}
