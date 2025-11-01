package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class DaR implements InterfaceC30531Og {
    public final LifecycleOwner A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final Context A04;

    @NeverInline
    public DaR(Context context, LifecycleOwner lifecycleOwner, ThreadKey threadKey) {
        C18P.A1I(context, threadKey);
        this.A04 = context;
        this.A03 = threadKey;
        this.A00 = lifecycleOwner;
        this.A01 = C273518x.A00(65725);
        this.A02 = C273518x.A00(99854);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0I(interfaceC872644c, str);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated")) {
            Activity activityA0D = ((C1GO) C273418w.A0D(this.A01)).A0D();
            if (activityA0D != null) {
                AbstractC22359AkK.A0Z().AU7(this.A03).observe(this.A00, new HUD(C22383Akj.A0B(activityA0D, this, 33), 18));
                return;
            }
            return;
        }
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        Activity activityA0D2 = ((C1GO) C273418w.A0D(this.A01)).A0D();
        if (activityA0D2 != null) {
            C3ED.A00(activityA0D2, false);
            AuthLockChatState authLockChatState = (AuthLockChatState) C273418w.A0D(this.A02);
            authLockChatState.A02.set(C24Z.A04);
        }
    }
}
