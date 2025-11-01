package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryHiddenThreadModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Beq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24379Beq extends C1H4 {
    public FbUserSession A00;
    public MemoryHiddenThreadModel A01;
    public MigColorScheme A02;
    public Function2 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29334Dqx.A00);
        FbUserSession fbUserSession = this.A00;
        MemoryHiddenThreadModel memoryHiddenThreadModel = this.A01;
        ThreadKey threadKeyA00 = AbstractC27695D0e.A00(memoryHiddenThreadModel.A00, memoryHiddenThreadModel.A03, memoryHiddenThreadModel.A02, AbstractC76803hP.A01(fbUserSession));
        if (threadKeyA00 == null) {
            return AbstractC22352AkD.A0P();
        }
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A05(this.A02);
        String str = memoryHiddenThreadModel.A06;
        if (str == null && (str = memoryHiddenThreadModel.A04) == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0c.A08(str);
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(this.A00, 16670);
        MemoryHiddenThreadModel memoryHiddenThreadModel2 = this.A01;
        String str2 = memoryHiddenThreadModel2.A05;
        Uri uriA04 = null;
        if (str2 != null) {
            try {
                uriA04 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        C2MQ c2mq = new C2MQ();
        c2mq.A0i = threadKeyA00;
        c2mq.A0c = EnumC28011By.A0M;
        c2mq.A0D(memoryHiddenThreadModel2.A01);
        c2mq.A0S = uriA04;
        c1083656wA0c.A08 = c36571hz.A0J(new ThreadSummary(c2mq), false);
        c1083656wA0c.A06(AbstractC93734aB.A0y(AbstractC22770ArN.A00(new DS7(9, threadKeyA00, c2jgA00, this), this.A02, AbstractC480029j.A08(c479229a, AbstractC165627oS.A1Y(c2jgA00) ? 2132034831 : 2132023526), null)));
        C58G c58gA0R = AbstractC22359AkK.A0R(c479229a.A06, AbstractC22353AkE.A0W(c1083656wA0c));
        C24750yX.A0F(c58gA0R);
        return c58gA0R;
    }
}
