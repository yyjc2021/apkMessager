package p000X;

import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.AEq */
/* loaded from: classes5.dex */
public final class C21261AEq implements InterfaceC22008Ae5 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessengerCallLogProperties A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C205949pp A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ String A05;

    public C21261AEq(FbUserSession fbUserSession, MessengerCallLogProperties messengerCallLogProperties, ThreadKey threadKey, C205949pp c205949pp, MigColorScheme migColorScheme, String str) {
        this.A05 = str;
        this.A03 = c205949pp;
        this.A00 = fbUserSession;
        this.A01 = messengerCallLogProperties;
        this.A02 = threadKey;
        this.A04 = migColorScheme;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        C24750yX.A0G(c41681s6, 0);
        String str = this.A05;
        if (!C24750yX.areEqual(str, "JOIN")) {
            if (!C24750yX.areEqual(str, "CALL_AGAIN")) {
                throw AnonymousClass001.A0P("CTA not found");
            }
            C205949pp c205949pp = this.A03;
            FbUserSession fbUserSession = this.A00;
            Context contextA00 = C41681s6.A00(c41681s6);
            MessengerCallLogProperties messengerCallLogProperties = this.A01;
            ThreadKey threadKey = this.A02;
            C24750yX.A0G(threadKey, 3);
            ((C208709vs) C273418w.A0D(c205949pp.A00)).A00(contextA00, fbUserSession, messengerCallLogProperties, threadKey, "admin_message_group_ended", null);
            return;
        }
        C205949pp c205949pp2 = this.A03;
        FbUserSession fbUserSession2 = this.A00;
        Context contextA002 = C41681s6.A00(c41681s6);
        MessengerCallLogProperties messengerCallLogProperties2 = this.A01;
        ThreadKey threadKey2 = this.A02;
        C24750yX.A0G(threadKey2, 3);
        ComponentActivity componentActivity = (ComponentActivity) AnonymousClass039.A00(contextA002, FragmentActivity.class);
        if (componentActivity != null) {
            LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(threadKey2);
            liveDataAU7.observe(componentActivity, new C48891Ncn(2, contextA002, liveDataAU7, fbUserSession2, messengerCallLogProperties2, threadKey2, c205949pp2));
        }
    }
}
