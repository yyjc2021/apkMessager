package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.H6h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35895H6h implements InterfaceC164637mW {
    public final Context A00;
    public final AbstractC90674Kz A01;
    public final C7Zu A02;
    public final G8D A03;
    public final C137236bs A04;

    public C35895H6h(Context context, AbstractC90674Kz abstractC90674Kz, C7Zu c7Zu, G8D g8d, C137236bs c137236bs) {
        AbstractC22360AkL.A1N(c7Zu, g8d);
        this.A02 = c7Zu;
        this.A00 = context;
        this.A04 = c137236bs;
        this.A03 = g8d;
        this.A01 = abstractC90674Kz;
    }

    @Override // p000X.InterfaceC164637mW
    public /* synthetic */ void BdS(Fragment fragment, ThreadKey threadKey) {
        BdT(fragment, threadKey, 0);
    }

    @Override // p000X.InterfaceC164637mW
    public /* synthetic */ void BdT(Fragment fragment, ThreadKey threadKey, int i) {
        C24750yX.A0G(fragment, 2);
        BdU(fragment, threadKey, null, i, false);
    }

    @Override // p000X.InterfaceC164637mW
    public void BdU(Fragment fragment, ThreadKey threadKey, String str, int i, boolean z) {
        UUID uuid;
        C24750yX.A0G(fragment, 1);
        if (threadKey != null) {
            AbstractC90674Kz abstractC90674Kz = this.A01;
            String string = null;
            if (abstractC90674Kz != null && (uuid = ((C6XG) abstractC90674Kz.A00(68549)).A00) != null) {
                string = uuid.toString();
            }
            View view = fragment.mView;
            if (view != null) {
                AbstractC1072652a.A01(view);
                GPV.A01(threadKey, (GPV) C272118f.A01(101330), C0RG.A01);
                AbstractC44921yC.A00(view).DA5(this.A03.A00(threadKey, string, i), "thread_settings_fragment");
            }
        }
    }

    @Override // p000X.InterfaceC164637mW
    public /* synthetic */ void BdV(Fragment fragment, ThreadKey threadKey, String str) {
        BdU(fragment, threadKey, str, 0, false);
    }

    @Override // p000X.InterfaceC164637mW
    public void BjA(Fragment fragment, FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey) {
        if (fragment instanceof EVN) {
            C7Zu c7Zu = this.A02;
            Context context = this.A00;
            C137236bs c137236bs = this.A04;
            C35539Gu2 c35539Gu2 = new C35539Gu2();
            c35539Gu2.A01 = fbUserSession;
            c35539Gu2.A02 = c62082rd;
            c35539Gu2.A04 = c7Zu;
            c35539Gu2.A03 = threadKey;
            c35539Gu2.A00 = context;
            c35539Gu2.A05 = c137236bs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C30446ENl c30446ENl = (C30446ENl) ((EVN) fragment);
            c30446ENl.A03 = c35539Gu2;
            C30446ENl.A01(c30446ENl);
        }
    }
}
