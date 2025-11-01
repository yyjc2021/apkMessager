package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;
import java.util.List;

/* renamed from: X.6sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146466sc implements InterfaceC30531Og {
    public int A00;
    public final FbUserSession A01;
    public final MailboxThreadSourceKey A02;
    public final C0K4 A03;
    public final Context A04;

    public C146466sc(Context context, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(mailboxThreadSourceKey, 3);
        this.A04 = context;
        this.A01 = fbUserSession;
        this.A02 = mailboxThreadSourceKey;
        this.A03 = AnonymousClass016.A00(C0RG.A0C, new C186568qF(this, 27));
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        String str2;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -1098378507) {
            if (iHashCode != -798010397) {
                str2 = iHashCode == 1956440992 ? "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed" : "com.facebook.messaging.msys.thread.chatheads.events.OnChatHeadContentHiddenEvent";
            } else if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart")) {
                OnDataFetchRenderStart onDataFetchRenderStart = (OnDataFetchRenderStart) interfaceC872644c;
                C24750yX.A0G(onDataFetchRenderStart, 0);
                List listB9h = onDataFetchRenderStart.A00.B9h();
                this.A00 = listB9h != null ? listB9h.size() : 0;
                return;
            }
            throw C18P.A0c(str);
        }
        if (str.equals(str2)) {
            if (this.A00 > 20) {
                ((InterfaceC22134AgK) this.A03.getValue()).AFN(true);
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
