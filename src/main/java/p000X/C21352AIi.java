package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;

/* renamed from: X.AIi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21352AIi implements InterfaceC22036AeY {
    public C0X0 A00;
    public FbUserSession A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C0X0 c0x0;
        Number number;
        C24750yX.A0I(context, interfaceC1519178w);
        if (interfaceC1519178w instanceof C9IC) {
            C9IC c9ic = (C9IC) interfaceC1519178w;
            if (c9ic.f679$t != 2 || (c0x0 = this.A00) == null || (number = (Number) c9ic.A01) == null) {
                return;
            }
            long jLongValue = number.longValue();
            C207109s3 c207109s3 = (C207109s3) AbstractC272018e.A05(67480);
            ThreadKey threadKey = this.A02;
            C24750yX.A0G(threadKey, 4);
            ((C22470AmA) C273418w.A0D(c207109s3.A00)).A09(threadKey, jLongValue);
            C273418w.A0E(c207109s3.A01).execute(new RunnableC21626ATy(context, c0x0, new SharedAlbumArgs(threadKey, C0RG.A01, null, jLongValue)));
        }
    }
}
