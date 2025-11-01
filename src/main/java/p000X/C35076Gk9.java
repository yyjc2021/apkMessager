package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gk9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35076Gk9 implements InterfaceC36287HMn {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC36265HLr A02;
    public final /* synthetic */ InterfaceC36290HMq A03;
    public final /* synthetic */ C135276Vx A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public C35076Gk9(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36265HLr interfaceC36265HLr, InterfaceC36290HMq interfaceC36290HMq, C135276Vx c135276Vx, ThreadKey threadKey, String str, String str2, String str3) {
        this.A04 = c135276Vx;
        this.A01 = fbUserSession;
        this.A05 = threadKey;
        this.A08 = str;
        this.A07 = str2;
        this.A06 = str3;
        this.A00 = c0x0;
        this.A02 = interfaceC36265HLr;
        this.A03 = interfaceC36290HMq;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        C135276Vx c135276Vx = this.A04;
        C113325Ti c113325Ti = (C113325Ti) AbstractC93744aC.A0f(c135276Vx.A01, 67969);
        FbUserSession fbUserSession = this.A01;
        EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession, threadSummary, C0RG.A00);
        if (threadSummary == null || enumC113335TjA00 == null) {
            return;
        }
        ThreadKey threadKey = this.A05;
        String strA0T = ThreadKey.A0T(threadKey);
        C24750yX.A0C(strA0T);
        c135276Vx.A06.A02(this.A00, fbUserSession, this.A02, this.A03, C135276Vx.A01(fbUserSession, enumC113335TjA00, c135276Vx, threadKey, threadSummary, ThreadKey.A0R(threadKey), EnumC113315Th.A0M, strA0T, this.A08, this.A07, this.A06));
    }
}
