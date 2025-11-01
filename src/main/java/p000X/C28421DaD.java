package p000X;

import android.app.Activity;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.threadview.events.OnNewLoaderResult;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.DaD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28421DaD implements InterfaceC30531Og {
    public final C273418w A00;
    public final InterfaceC164467mE A01;

    @NeverInline
    public C28421DaD(InterfaceC164467mE interfaceC164467mE) {
        C24750yX.A0G(interfaceC164467mE, 1);
        this.A01 = interfaceC164467mE;
        this.A00 = C273518x.A00(99854);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Integer num;
        AuthLockChatState authLockChatState;
        C24Z c24z;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            Activity activityAXY = this.A01.AXY();
            if (activityAXY == null) {
                throw AnonymousClass001.A0O();
            }
            C3ED.A00(activityAXY, false);
            authLockChatState = (AuthLockChatState) C273418w.A0D(this.A00);
            c24z = C24Z.A04;
        } else {
            if (!str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
                throw C18P.A0c(str);
            }
            OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
            C24750yX.A0G(onNewLoaderResult, 0);
            ThreadSummary threadSummary = onNewLoaderResult.A00.A03;
            if (threadSummary == null || (num = threadSummary.A1R) == null || num.intValue() != zA0Q) {
                return;
            }
            Activity activityAXY2 = this.A01.AXY();
            if (activityAXY2 == null) {
                throw AnonymousClass001.A0O();
            }
            C3ED.A00(activityAXY2, zA0Q);
            authLockChatState = (AuthLockChatState) C273418w.A0D(this.A00);
            c24z = C24Z.A02;
        }
        authLockChatState.A02.set(c24z);
    }
}
