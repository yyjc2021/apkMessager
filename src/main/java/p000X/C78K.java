package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.Executor;

/* renamed from: X.78K, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C78K implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;

    public C78K(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = C273518x.A00(82605);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Executor executor;
        Runnable runnableC1720881m;
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
            C0M4 c0m4 = this.A00.A00;
            C147386u9 c147386u9 = (C147386u9) c0m4.get();
            c0m4.get();
            String strA0z = this.A01.A0z();
            C24750yX.A0C(strA0z);
            String strA0Z = AbstractC10760Rg.A0Z("theme_background_video", strA0z);
            C24750yX.A0G(strA0Z, 0);
            executor = c147386u9.A00;
            runnableC1720881m = new C78L(strA0Z);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                throw C18P.A0c(str);
            }
            C0M4 c0m42 = this.A00.A00;
            C147386u9 c147386u92 = (C147386u9) c0m42.get();
            c0m42.get();
            String strA0z2 = this.A01.A0z();
            C24750yX.A0C(strA0z2);
            String strA0Z2 = AbstractC10760Rg.A0Z("theme_background_video", strA0z2);
            C24750yX.A0G(strA0Z2, 0);
            executor = c147386u92.A00;
            runnableC1720881m = new RunnableC1720881m(strA0Z2);
        }
        executor.execute(runnableC1720881m);
    }
}
