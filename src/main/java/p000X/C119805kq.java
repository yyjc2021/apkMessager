package p000X;

import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5kq */
/* loaded from: classes4.dex */
public final class C119805kq implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02 = C273518x.A00(65663);

    @NeverInline
    public C119805kq(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        ComponentActivity componentActivity;
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            throw C18P.A0c(str);
        }
        Context context = this.A00;
        if (!(context instanceof FragmentActivity) || (componentActivity = (ComponentActivity) context) == null) {
            return;
        }
        AbstractC119865kx.A00(new C8q5(this, null, 16), AbstractC43061un.A00(componentActivity, AbstractC43031uk.A04(false)), FlowExtKt.flowWithLifecycle(C5U6.A00((C4GJ) AbstractC29061Hl.A06(this.A01, 16585), "ActiveFeatureLimits"), componentActivity.getLifecycle(), Lifecycle.State.STARTED));
    }
}
