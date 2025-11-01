package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import org.json.JSONException;

/* renamed from: X.H8m, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35948H8m implements C4LW {

    /* renamed from: $t */
    public final int f2047$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;

    public C35948H8m(Context context, Uri uri, FbUserSession fbUserSession, C140926iV c140926iV, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH, String str, int i) {
        this.f2047$t = i;
        this.A01 = c140926iV;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A06 = uri;
        this.A04 = enumC93794aH;
        this.A03 = message;
        this.A05 = threadKey;
        this.A07 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws JSONException, PackageManager.NameNotFoundException {
        if (this.f2047$t != 0) {
            C140926iV c140926iV = (C140926iV) this.A01;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            C140926iV.A0C((Context) this.A00, (Uri) this.A06, fbUserSession, c140926iV, (Message) this.A03, (ThreadKey) this.A05, (EnumC93794aH) this.A04, this.A07);
            return;
        }
        C24750yX.A0G(th, 0);
        C140926iV c140926iV2 = (C140926iV) this.A01;
        C140926iV.A03(c140926iV2).A00("LinkHandlingHelper", AnonymousClass001.A0Z(th, "tryHandleWebUrl failed: ", AnonymousClass001.A0k()));
        FbUserSession fbUserSession2 = (FbUserSession) this.A02;
        C140926iV.A0B((Context) this.A00, (Uri) this.A06, fbUserSession2, c140926iV2, (Message) this.A03, (ThreadKey) this.A05, (EnumC93794aH) this.A04, this.A07);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException, PackageManager.NameNotFoundException {
        if (this.f2047$t != 0) {
            boolean zA1U = AnonymousClass001.A1U(obj);
            C140926iV c140926iV = (C140926iV) this.A01;
            if (zA1U) {
                C140926iV.A02(c140926iV).A09(C0RG.A01);
                return;
            }
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            C140926iV.A0C((Context) this.A00, (Uri) this.A06, fbUserSession, c140926iV, (Message) this.A03, (ThreadKey) this.A05, (EnumC93794aH) this.A04, this.A07);
            return;
        }
        boolean zA1U2 = AnonymousClass001.A1U(obj);
        C140926iV c140926iV2 = (C140926iV) this.A01;
        C140926iV.A03(c140926iV2).A00("LinkHandlingHelper", AbstractC10760Rg.A1D("tryHandleWebUrl result: ", zA1U2));
        if (zA1U2) {
            return;
        }
        FbUserSession fbUserSession2 = (FbUserSession) this.A02;
        C140926iV.A0B((Context) this.A00, (Uri) this.A06, fbUserSession2, c140926iV2, (Message) this.A03, (ThreadKey) this.A05, (EnumC93794aH) this.A04, this.A07);
    }
}
