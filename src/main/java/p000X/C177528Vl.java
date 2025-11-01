package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.8Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177528Vl implements InterfaceC22243AiN {
    public final C273418w A00 = C273518x.A00(67835);
    public final InterfaceC22243AiN A01;

    public C177528Vl(ThreadSummary threadSummary, Capabilities capabilities, MessageReactionsCount messageReactionsCount, C4G6 c4g6) {
        this.A01 = ((C24750yX.areEqual(capabilities, C5TL.A01) || !C177538Vm.A00((C177538Vm) this.A00.A00.get(), threadSummary, capabilities)) && (!C2TH.A04(threadSummary) || (threadSummary != null && threadSummary.A2W))) ? new C177548Vn(c4g6) : new C21215ACw(messageReactionsCount);
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean AOI(InterfaceC12750aj interfaceC12750aj) {
        return this.A01.AOI(interfaceC12750aj);
    }

    @Override // p000X.InterfaceC22243AiN
    public int Ago(String str) {
        return this.A01.Ago(str);
    }

    @Override // p000X.InterfaceC22243AiN
    public Set B8h() {
        return this.A01.B8h();
    }

    @Override // p000X.InterfaceC22243AiN
    public ArrayList B8i() {
        return this.A01.B8i();
    }

    @Override // p000X.InterfaceC22243AiN
    public ReactionsSet BOB(InterfaceC12750aj interfaceC12750aj) {
        return this.A01.BOB(interfaceC12750aj);
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BRK() {
        return this.A01.BRK();
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BaM() {
        return this.A01.BaM();
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BaN() {
        return this.A01.BaN();
    }

    @Override // p000X.InterfaceC22243AiN
    public int Bms() {
        return this.A01.Bms();
    }

    @Override // p000X.InterfaceC22243AiN
    public int Bmt() {
        return this.A01.Bmt();
    }
}
