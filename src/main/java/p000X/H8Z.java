package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes7.dex */
public final class H8Z implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C140926iV A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ EnumC93794aH A05;
    public final /* synthetic */ String A06;

    public H8Z(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, EnumC93794aH enumC93794aH, String str) {
        this.A03 = c140926iV;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = uri;
        this.A05 = enumC93794aH;
        this.A04 = message;
        this.A06 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C140926iV c140926iV = this.A03;
        FbUserSession fbUserSession = this.A02;
        C140926iV.A0D(this.A00, this.A01, fbUserSession, c140926iV, this.A04, this.A05, this.A06);
        C140926iV.A02(c140926iV).A06();
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            return;
        }
        C140926iV c140926iV = this.A03;
        FbUserSession fbUserSession = this.A02;
        C140926iV.A0D(this.A00, this.A01, fbUserSession, c140926iV, this.A04, this.A05, this.A06);
    }
}
