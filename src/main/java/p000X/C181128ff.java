package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;

/* renamed from: X.8ff */
/* loaded from: classes5.dex */
public final class C181128ff implements InterfaceC30531Og {
    public C4BH A00;
    public final FbUserSession A01;
    public final InterfaceC164467mE A02;
    public final C4GJ A03;

    public C181128ff(FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE) {
        C24750yX.A0G(interfaceC164467mE, 1);
        this.A02 = interfaceC164467mE;
        this.A01 = fbUserSession;
        this.A03 = (C4GJ) C1C7.A02(null, fbUserSession, 16585);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C4GJ c4gj;
        MailboxCallback c187358rd;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
            C24750yX.A0G(onThreadVisible, 0);
            ThreadKey threadKey = onThreadVisible.A00;
            if (!ThreadKey.A0q(threadKey) || !threadKey.A1T()) {
                return;
            }
            c4gj = this.A03;
            c187358rd = new C187738sR(threadKey, this, 14);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                throw C18P.A0c(str);
            }
            OnThreadNoLongerVisible onThreadNoLongerVisible = (OnThreadNoLongerVisible) interfaceC872644c;
            C24750yX.A0G(onThreadNoLongerVisible, 0);
            ThreadKey threadKey2 = onThreadNoLongerVisible.A00;
            if (!ThreadKey.A0q(threadKey2) || !threadKey2.A1T()) {
                return;
            }
            c4gj = this.A03;
            c187358rd = new C187358rd(this, 5);
        }
        c4gj.A09(c187358rd);
    }
}
