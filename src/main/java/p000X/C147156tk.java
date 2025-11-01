package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.stickers.model.Sticker;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.6tk */
/* loaded from: classes4.dex */
public final class C147156tk implements EC8 {
    public final C273418w A00;
    public final ThreadKey A01;
    public final Context A02;
    public final boolean A03;

    public C147156tk(Context context, ThreadKey threadKey, boolean z) {
        this.A02 = context;
        this.A01 = threadKey;
        this.A03 = z;
        this.A00 = C273318u.A01(context, 65552);
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        long j;
        SettableFuture settableFutureA0f = C18N.A0f();
        Object objA05 = AbstractC272018e.A05(69420);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A00);
        ThreadKey threadKey = this.A01;
        boolean z = this.A03;
        C206609r0 c206609r0 = new C206609r0(settableFutureA0f);
        C24750yX.A0G(fbUserSessionA04, 0);
        C46259LvB c46259LvB = (C46259LvB) C1C7.A05(fbUserSessionA04, 66925);
        if (threadKey != null) {
            j = threadKey.A01;
            Integer num = threadKey.A15() ? 4096 : null;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46259LvB, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35683Gyg(mailboxFutureImplA04, c46259LvB, num, j, z), false);
            mailboxFutureImplA04.addResultCallback(new C188448uV(3, c206609r0, objA05, fbUserSessionA04));
            return settableFutureA0f;
        }
        j = 0;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c46259LvB, 0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C35683Gyg(mailboxFutureImplA042, c46259LvB, num, j, z), false);
        mailboxFutureImplA042.addResultCallback(new C188448uV(3, c206609r0, objA05, fbUserSessionA04));
        return settableFutureA0f;
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void Co0(Object obj) {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    @Override // p000X.EC8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void add(Object obj) {
        boolean z;
        Sticker sticker = (Sticker) obj;
        C24750yX.A0G(sticker, 0);
        Integer numA0V = AbstractC93764aE.A0V(sticker);
        N1d n1d = (N1d) AbstractC272018e.A05(67009);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A00);
        String str = sticker.A0D;
        ThreadKey threadKey = this.A01;
        if (threadKey != null) {
            z = threadKey.A19();
        }
        n1d.A01(fbUserSessionA04, null, numA0V, str, z);
    }
}
