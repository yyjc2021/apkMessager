package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.7ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165717ob implements InterfaceC30531Og {
    public final Context A00;
    public final C273418w A01;
    public final C5Rw A02;
    public final ThreadKey A03;
    public final FbUserSession A04;

    @NeverInline
    public C165717ob(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(fbUserSession, context, threadKey);
        this.A04 = fbUserSession;
        this.A00 = context;
        this.A03 = threadKey;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68329);
        this.A02 = (C5Rw) AbstractC272018e.A07(context, 99300);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        List list;
        boolean z = false;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1991585123:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                    AbstractC42681u7.A02(null, null, new C22411AlB(this, null, 40), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                    return;
                }
                throw C18P.A0c(str);
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    list = onNewMessagesRendered.A00;
                    break;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    C144916pb.A02((C144916pb) this.A01.A00.get());
                    return;
                }
                throw C18P.A0c(str);
            case 2077481310:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onInitialMessagesRendered, 0);
                    list = onInitialMessagesRendered.A00;
                    break;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) AbstractC12100Xa.A0V(list);
        if (interfaceC164647mX != null) {
            if (((AbstractC187088rA) interfaceC164647mX).B09(C1296768s.A00) != null) {
                z = true;
            }
        }
        ((C144916pb) this.A01.A00.get()).A06(z);
    }
}
