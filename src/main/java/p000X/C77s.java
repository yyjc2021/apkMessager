package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.77s, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77s implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final InterfaceC90084Ig A02;
    public final Context A03;

    public C77s(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(interfaceC90084Ig, 4);
        this.A01 = threadKey;
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A02 = interfaceC90084Ig;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            throw C18P.A0c(str);
        }
        FbUserSession fbUserSession = this.A00;
        C462321o c462321o = (C462321o) AbstractC29061Hl.A06(fbUserSession, 67918);
        if (!c462321o.A00) {
            c462321o.A00 = true;
        }
        C21u c21u = (C21u) AbstractC29061Hl.A06(fbUserSession, 67924);
        if (C21u.A00(c21u) || !C24750yX.areEqual(((C462121l) c21u.A01.A00.get()).A02(), true)) {
            return;
        }
        C0M4 c0m4 = c21u.A04.A00;
        if (((AnonymousClass223) c0m4.get()).A0K(fbUserSession)) {
            ThreadKey threadKey = this.A01;
            C26863Ckn c26863Ckn = new C26863Ckn(this);
            C273418w c273418wA02 = AbstractC29061Hl.A02(c21u.A00, 65700);
            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(c0m4);
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            C273418w.A0E(c21u.A05).execute(new RunnableC28875DiC(c273418wA02, c26863Ckn, c21u, threadKey, C273418w.A00(c21u.A02) - (C18N.A0A(c1do, interfaceC90164IoA01, 36597201596780259L) * 86400000)));
        }
    }
}
