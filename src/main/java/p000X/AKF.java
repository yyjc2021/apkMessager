package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKF implements InterfaceC30531Og {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public AKF(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65700);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C37781kC c37781kC;
        long j;
        MailboxCallback mailboxCallback;
        C24750yX.A0I(interfaceC872644c, str);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
            OnThreadNoLongerVisible onThreadNoLongerVisible = (OnThreadNoLongerVisible) interfaceC872644c;
            C24750yX.A0G(onThreadNoLongerVisible, 0);
            c37781kC = (C37781kC) C273418w.A0D(this.A00);
            j = onThreadNoLongerVisible.A00.A01;
            mailboxCallback = AF8.A00;
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                throw C18P.A0c(str);
            }
            OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
            C24750yX.A0G(onThreadVisible, 0);
            c37781kC = (C37781kC) C273418w.A0D(this.A00);
            j = onThreadVisible.A00.A01;
            mailboxCallback = AF9.A00;
        }
        c37781kC.A0H(mailboxCallback, j);
    }
}
