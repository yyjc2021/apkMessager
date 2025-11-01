package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnOldMessagesRendered;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.7z7 */
/* loaded from: classes5.dex */
public final class C171297z7 implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final AtomicLong A03;
    public final InterfaceC90084Ig A04;

    public C171297z7(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(interfaceC90084Ig, 4);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A04 = interfaceC90084Ig;
        this.A03 = new AtomicLong(0L);
    }

    public static final boolean A00(C171297z7 c171297z7) {
        ThreadKey threadKey = c171297z7.A02;
        if (threadKey.A1P()) {
            return false;
        }
        C144536oz c144536ozA0D = ((C186188pa) AbstractC272018e.A05(167)).A0D(c171297z7.A01, threadKey.A0z());
        C24750yX.A0D(Bundle.EMPTY);
        return c144536ozA0D.A02().A02.get() == EnumC171237yz.A03;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        int i;
        List<InterfaceC164647mX> list;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    i = 0;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    list = onNewMessagesRendered.A00;
                    break;
                }
                throw C18P.A0c(str);
            case 1363271361:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnOldMessagesRendered")) {
                    OnOldMessagesRendered onOldMessagesRendered = (OnOldMessagesRendered) interfaceC872644c;
                    i = 0;
                    C24750yX.A0G(onOldMessagesRendered, 0);
                    list = onOldMessagesRendered.A00;
                    break;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    AbstractC171637zj.A00(this.A01, this.A02, 1127);
                    return;
                }
                throw C18P.A0c(str);
            case 2077481310:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                    i = 0;
                    C24750yX.A0G(onInitialMessagesRendered, 0);
                    list = onInitialMessagesRendered.A00;
                    break;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        FbUserSession fbUserSession = this.A01;
        C4A5 c4a5A03 = C1CO.A03();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
        if (!mobileConfigUnsafeContext.Ac4(2378184384625974135L) || A00(this)) {
            return;
        }
        long time = new Date().getTime();
        AtomicLong atomicLong = this.A03;
        if (time - atomicLong.get() >= mobileConfigUnsafeContext.AxI(72622850389116082L)) {
            atomicLong.set(time);
            AbstractC29061Hl.A06(fbUserSession, 68535);
            String strBGD = ((MobileConfigUnsafeContext) C1CO.A03()).BGD(72902714754465940L);
            C24750yX.A0C(strBGD);
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            for (InterfaceC164647mX interfaceC164647mX : list) {
                if (interfaceC164647mX instanceof C130856Dp) {
                    InterfaceC1519178w interfaceC1519178w = ((C130856Dp) interfaceC164647mX).A00;
                    if (interfaceC1519178w.AX7() == C6FS.A2C && (interfaceC1519178w instanceof C7JY) && C24750yX.areEqual(((C7JY) interfaceC1519178w).A02, strBGD)) {
                        AbstractC140736iB.A01(this.A00, new C21184ABo(c4a5A03, this, i), this.A02);
                        return;
                    }
                }
            }
        }
    }
}
