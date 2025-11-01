package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ANa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21446ANa implements InterfaceC165467o1 {
    public final ThreadKey A00;
    public final C149226xN A01;
    public final EnumC149266xR A02;
    public final C145766rE A03;
    public final InterfaceC22278Aiy A04;
    public final InterfaceC22348Ak9 A05;
    public final C167157ro A06;
    public final InterfaceC165467o1 A07;

    @NeverInline
    public C21446ANa(ThreadKey threadKey, C149226xN c149226xN, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22348Ak9 interfaceC22348Ak9, InterfaceC165467o1 interfaceC165467o1) {
        C18Q.A0W(threadKey, interfaceC22348Ak9, interfaceC22278Aiy);
        this.A00 = threadKey;
        this.A05 = interfaceC22348Ak9;
        this.A04 = interfaceC22278Aiy;
        this.A07 = interfaceC165467o1;
        this.A01 = c149226xN;
        this.A02 = EnumC149266xR.A0Z;
        this.A06 = new C167157ro(threadKey);
        this.A03 = new C145766rE(EnumC145746rC.A02);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        ImmutableList immutableList;
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C6EC c6ec = (C6EC) interfaceC164647mX.B09(C1296068l.A00);
        if (c6ec == null || !this.A06.BZY(interfaceC21908AcS, i) || (immutableList = c6ec.A02) == null || immutableList.isEmpty()) {
            return c1gb;
        }
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
        C145766rE c145766rE = this.A03;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str = abstractC187088rA.A0A;
        if (str == null || str.length() == 0) {
            str = abstractC187088rA.A08;
        }
        C207189sQ c207189sQ = (C207189sQ) c145766rE.A00(AbstractC10760Rg.A0Z("callback_key_", str), new C188018sx(17, fbUserSessionA09, this), new Object[]{interfaceC164647mX});
        C2GO c2goA00 = C2GL.A00(c44101wk);
        InterfaceC22348Ak9 interfaceC22348Ak9 = this.A05;
        InterfaceC22278Aiy interfaceC22278Aiy = this.A04;
        InterfaceC165467o1 interfaceC165467o1 = this.A07;
        C18O.A1P(fbUserSessionA09, 1, c207189sQ);
        C9MD c9md = new C9MD();
        c9md.A00 = fbUserSessionA09;
        c9md.A01 = c1gb;
        c9md.A06 = immutableList;
        c9md.A03 = interfaceC22348Ak9;
        c9md.A02 = interfaceC22278Aiy;
        c9md.A05 = interfaceC165467o1;
        c9md.A04 = c207189sQ;
        c9md.A07 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2goA00.A2P(c9md);
        c2goA00.A1l(AbstractC165607oQ.A0b(new C22394Aku(38, fbUserSessionA09, this, interfaceC164647mX)));
        return c2goA00.A2N();
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A02;
    }
}
