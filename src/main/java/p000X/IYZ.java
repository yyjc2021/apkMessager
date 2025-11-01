package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes8.dex */
public final class IYZ extends AbstractC40724JPt {

    /* renamed from: $t */
    public final int f2256$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IYZ(FbUserSession fbUserSession, JX5 jx5, ThreadSummary threadSummary, String str, int i) {
        super(jx5, str);
        this.f2256$t = i;
        this.A02 = jx5;
        this.A00 = fbUserSession;
        this.A01 = threadSummary;
        C24750yX.A0F(str);
    }
}
