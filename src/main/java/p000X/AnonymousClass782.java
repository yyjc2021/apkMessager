package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.782, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass782 implements InterfaceC30531Og {
    public InterfaceC112105Nb A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final InterfaceC89624Gb A05;
    public final HOW A06;
    public final MailboxThreadSourceKey A07;

    public AnonymousClass782(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC89624Gb interfaceC89624Gb, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(mailboxThreadSourceKey, 3);
        C24750yX.A0G(context, 4);
        C24750yX.A0G(fbUserSession, 5);
        this.A05 = interfaceC89624Gb;
        this.A04 = threadKey;
        this.A07 = mailboxThreadSourceKey;
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A06 = new C187278rV(this, 0);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean z = true;
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
            if (this.A01) {
                return;
            }
            InterfaceC112105Nb interfaceC112105NbA00 = this.A00;
            if (interfaceC112105NbA00 == null) {
                interfaceC112105NbA00 = ((C112095Na) AbstractC29061Hl.A04(this.A02, this.A03, 68019)).A00(this.A07);
                this.A00 = interfaceC112105NbA00;
            }
            interfaceC112105NbA00.A6p(this.A06);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                throw C18P.A0c(str);
            }
            if (!this.A01) {
                return;
            }
            InterfaceC112105Nb interfaceC112105NbA002 = this.A00;
            if (interfaceC112105NbA002 == null) {
                interfaceC112105NbA002 = ((C112095Na) AbstractC29061Hl.A04(this.A02, this.A03, 68019)).A00(this.A07);
                this.A00 = interfaceC112105NbA002;
            }
            interfaceC112105NbA002.Cp8(this.A06);
            z = false;
        }
        this.A01 = z;
    }
}
