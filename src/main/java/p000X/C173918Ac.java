package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.8Ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C173918Ac implements InterfaceC165467o1 {
    public final ThreadKey A00;
    public final C167107rj A01;

    @NeverInline
    public C173918Ac(ThreadKey threadKey, InterfaceC22178Ah7 interfaceC22178Ah7, InterfaceC22033AeV interfaceC22033AeV, InterfaceC22133AgJ interfaceC22133AgJ) {
        C24750yX.A0G(interfaceC22178Ah7, 1);
        C24750yX.A0G(interfaceC22033AeV, 2);
        C24750yX.A0G(interfaceC22133AgJ, 6);
        C24750yX.A0G(threadKey, 7);
        this.A00 = threadKey;
        this.A01 = new C167107rj(interfaceC22178Ah7, interfaceC22033AeV, interfaceC22133AgJ, false);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        if (((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A04 == C2ZY.A04) {
            return c1gb;
        }
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return new C173928Ad(C1BN.A06(interfaceC90234Iy), c1gb, this.A00, c6ba, this.A01, interfaceC21908AcS);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return EnumC149266xR.A02;
    }
}
