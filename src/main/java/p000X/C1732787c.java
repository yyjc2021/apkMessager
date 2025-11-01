package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;

/* renamed from: X.87c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1732787c implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;

    public C1732787c(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(67840);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        int i;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        C24750yX.A0I(interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode == -1991585123) {
            if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                i = 0;
                C24750yX.A0G(onThreadOpened, 0);
                C113065Rv c113065Rv = (C113065Rv) C273418w.A0D(this.A02);
                fbUserSession = this.A01;
                c113065Rv.A01(fbUserSession);
                threadKey = onThreadOpened.A01;
                Context context = this.A00;
                ((C2BR) C273318u.A05(context, 66826)).A00(context, fbUserSession, AbstractC93744aC.A0P(threadKey.A02)).A02(new C90O(this, i));
                return;
            }
            throw C18P.A0c(str);
        }
        if (iHashCode != 120335550) {
            if (iHashCode == 1956440992 && str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                C8AU c8au = (C8AU) AbstractC29061Hl.A06(this.A01, 67360);
                ((C113065Rv) C273418w.A0D(this.A02)).A00();
                C8AU.A00(c8au);
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
            i = 0;
            C24750yX.A0G(onThreadVisible, 0);
            C113065Rv c113065Rv2 = (C113065Rv) C273418w.A0D(this.A02);
            fbUserSession = this.A01;
            c113065Rv2.A01(fbUserSession);
            threadKey = onThreadVisible.A00;
            Context context2 = this.A00;
            ((C2BR) C273318u.A05(context2, 66826)).A00(context2, fbUserSession, AbstractC93744aC.A0P(threadKey.A02)).A02(new C90O(this, i));
            return;
        }
        throw C18P.A0c(str);
    }
}
