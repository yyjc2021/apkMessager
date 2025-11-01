package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class ACJ implements InterfaceC36295HMw {

    /* renamed from: $t */
    public final int f771$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public ACJ(int i, Object obj, Object obj2, Object obj3) {
        this.f771$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        int i = this.f771$t;
        Object obj = this.A00;
        if (i != 0) {
            C34234GDz c34234GDz = (C34234GDz) AbstractC165627oS.A12((Context) obj, 100213);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString(C18M.A00(12), EnumC28021Bz.A2M.toString());
            c34234GDz.A04(bundleA0G, (FbUserSession) this.A01, null, (User) this.A02);
            return;
        }
        User user = (User) obj;
        boolean zA0B = user.A0B();
        AnonymousClass846 anonymousClass846 = (AnonymousClass846) this.A02;
        C122035or c122035or = (C122035or) C273418w.A0D(anonymousClass846.A03);
        String str = user.A17;
        Uri uriA0H = zA0B ? AbstractC93734aB.A0H(StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(343), str)) : c122035or.A0A(str);
        C24750yX.A0F(uriA0H);
        ((C140926iV) C273418w.A0D(anonymousClass846.A02)).A0L(anonymousClass846.A00, uriA0H, anonymousClass846.A01, (EnumC93794aH) this.A01);
    }
}
