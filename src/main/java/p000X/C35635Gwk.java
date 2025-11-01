package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Gwk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35635Gwk implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C56308S0a A02;
    public final /* synthetic */ String A03;

    public C35635Gwk(C56308S0a c56308S0a, String str, int i, long j) {
        this.A02 = c56308S0a;
        this.A01 = j;
        this.A03 = str;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        GxB gxB;
        ECS ecs = (ECS) ((MailboxNullable) obj).value;
        if (ecs == null || C18N.A04(ecs) == 0) {
            C56308S0a c56308S0a = this.A02;
            String strValueOf = String.valueOf(this.A01);
            String str = this.A03;
            int i = this.A00;
            z = false;
            interfaceExecutorC879147rARm = c56308S0a.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            gxB = new GxB(c56308S0a, mailboxFutureImplA04, str, strValueOf, i, 0);
        } else {
            C56308S0a c56308S0a2 = this.A02;
            String strValueOf2 = String.valueOf(this.A01);
            String str2 = this.A03;
            int i2 = this.A00;
            z = false;
            interfaceExecutorC879147rARm = c56308S0a2.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            gxB = new GxB(c56308S0a2, mailboxFutureImplA04, str2, strValueOf2, i2, 1);
        }
        if (interfaceExecutorC879147rARm.CtE(gxB)) {
            return;
        }
        mailboxFutureImplA04.cancel(z);
    }
}
