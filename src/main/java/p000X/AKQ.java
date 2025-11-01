package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.jumppill.events.JumpToMessageEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* loaded from: classes5.dex */
public final class AKQ implements InterfaceC30531Og {
    public final C144986pj A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final InterfaceC112105Nb A04;
    public final MailboxThreadSourceKey A05;
    public final C61Y A06;

    public AKQ(Context context, FbUserSession fbUserSession, ThreadKey threadKey, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C18Q.A0J(1, context, fbUserSession, threadKey, mailboxThreadSourceKey);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = threadKey;
        this.A05 = mailboxThreadSourceKey;
        InterfaceC112105Nb interfaceC112105NbA00 = ((C112095Na) C1C7.A05(fbUserSession, 68019)).A00(mailboxThreadSourceKey);
        this.A04 = interfaceC112105NbA00;
        C61Y c61y = ((C1279761b) C1C7.A05(fbUserSession, 68552)).Aid(threadKey).A01;
        this.A06 = c61y;
        this.A00 = new C144986pj(fbUserSession, threadKey, interfaceC112105NbA00, c61y);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0U = C24750yX.A0U(interfaceC872644c, str);
        if (!str.equals(AbstractC93724aA.A00(1052))) {
            throw C18P.A0c(str);
        }
        JumpToMessageEvent jumpToMessageEvent = (JumpToMessageEvent) interfaceC872644c;
        C24750yX.A0G(jumpToMessageEvent, zA0U ? 1 : 0);
        C144986pj c144986pj = this.A00;
        String str2 = jumpToMessageEvent.A00;
        C24750yX.A0G(str2, zA0U ? 1 : 0);
        ThreadKey threadKey = c144986pj.A01;
        if (threadKey.A19()) {
            C144986pj.A00(c144986pj, str2);
            return;
        }
        C21270AEz c21270AEz = new C21270AEz(str2, c144986pj, 4);
        ((C2S9) AbstractC29061Hl.A06(c144986pj.A00, 65705)).A02(c21270AEz, Integer.valueOf(ThreadKey.A00(threadKey.A06)), str2, threadKey.A0x());
    }
}
