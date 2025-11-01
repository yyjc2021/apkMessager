package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes8.dex */
public final class IYY extends AbstractC40724JPt {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JX5 A02;
    public final /* synthetic */ ThreadSummary A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IYY(C0X0 c0x0, FbUserSession fbUserSession, JX5 jx5, ThreadSummary threadSummary, String str) {
        super(jx5, str);
        this.A02 = jx5;
        this.A01 = fbUserSession;
        this.A03 = threadSummary;
        this.A00 = c0x0;
        C24750yX.A0F(str);
    }
}
