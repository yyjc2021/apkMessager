package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadDestroyed;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;

/* loaded from: classes5.dex */
public final class AKI implements InterfaceC30531Og {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public AKI(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 69091);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0V = C24750yX.A0V(interfaceC872644c, str);
        switch (str.hashCode()) {
            case -397510512:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged")) {
                    OnMessageListViewPortChanged onMessageListViewPortChanged = (OnMessageListViewPortChanged) interfaceC872644c;
                    C24750yX.A0G(onMessageListViewPortChanged, 0);
                    List list = onMessageListViewPortChanged.A03;
                    if (list.isEmpty()) {
                        return;
                    }
                    List listA0v = AbstractC12100Xa.A0v(list, new C066307b(onMessageListViewPortChanged.A00, onMessageListViewPortChanged.A01));
                    A10 a10 = (A10) C273418w.A0D(this.A00);
                    ThreadKey threadKey = onMessageListViewPortChanged.A02;
                    C24750yX.A0G(listA0v, zA0V ? 1 : 0);
                    if (C24750yX.areEqual(a10.A00, threadKey)) {
                        A10.A00(a10, listA0v);
                    }
                    a10.A02.put(threadKey, listA0v);
                    return;
                }
                break;
            case -198709403:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadDestroyed")) {
                    OnThreadDestroyed onThreadDestroyed = (OnThreadDestroyed) interfaceC872644c;
                    C24750yX.A0G(onThreadDestroyed, 0);
                    ThreadKey threadKey2 = onThreadDestroyed.A00;
                    if (threadKey2 != null) {
                        A10 a102 = (A10) C273418w.A0D(this.A00);
                        a102.A02.remove(threadKey2);
                        a102.A01.remove(threadKey2);
                        return;
                    }
                    return;
                }
                break;
            case 120335550:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                    OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
                    C24750yX.A0G(onThreadVisible, 0);
                    A10 a103 = (A10) C273418w.A0D(this.A00);
                    ThreadKey threadKey3 = onThreadVisible.A00;
                    a103.A00 = threadKey3;
                    Collection collection = (Collection) a103.A02.get(threadKey3);
                    if (collection == null) {
                        collection = C17700kr.A00;
                    }
                    A10.A00(a103, collection);
                    return;
                }
                break;
            case 875530260:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                    OnThreadNoLongerVisible onThreadNoLongerVisible = (OnThreadNoLongerVisible) interfaceC872644c;
                    C24750yX.A0G(onThreadNoLongerVisible, 0);
                    A10 a104 = (A10) C273418w.A0D(this.A00);
                    ThreadKey threadKey4 = onThreadNoLongerVisible.A00;
                    if (C24750yX.areEqual(a104.A00, threadKey4)) {
                        a104.A00 = null;
                        a104.A01.remove(threadKey4);
                        a104.A03.D60(C18170lm.A00);
                        return;
                    }
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
