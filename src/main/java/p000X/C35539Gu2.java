package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Gu2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35539Gu2 implements HPW {
    public Context A00;
    public FbUserSession A01;
    public C62082rd A02;
    public ThreadKey A03;
    public C7Zu A04;
    public C137236bs A05;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HPW
    public void CZY(int i, Bundle bundle) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra(AbstractC93724aA.A00(1640), this.A03);
        if (bundle != null) {
            intentA03.putExtras(bundle);
        }
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C62082rd c62082rd = this.A02;
        InterfaceC89624Gb interfaceC89624Gb = c62082rd instanceof InterfaceC89624Gb ? (InterfaceC89624Gb) c62082rd : null;
        C137236bs c137236bs = this.A05;
        View view = c62082rd.mView;
        boolean zA00 = AbstractC31971Xk.A00(context);
        C18O.A1O(fbUserSession, 0, c137236bs);
        if (context != null) {
            C7Zu.A00(context, intentA03, view, fbUserSession, interfaceC89624Gb, c137236bs, null, i, zA00);
        }
    }

    @Override // p000X.HPW
    public void CcD() {
        View view = this.A02.mView;
        boolean zA00 = AbstractC31971Xk.A00(this.A00);
        if (view == null || !zA00) {
            return;
        }
        AbstractC44921yC.A00(view).Coh("thread_settings_fragment");
    }
}
