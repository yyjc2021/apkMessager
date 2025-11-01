package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* renamed from: X.GgS */
/* loaded from: classes7.dex */
public final class C34851GgS implements InterfaceC76313ew {
    public final C0M4 A00 = AbstractC165607oQ.A0O();
    public final C273418w A01 = AbstractC22354AkF.A0A();

    @Override // p000X.InterfaceC76313ew
    public C4LW AJg(FbUserSession fbUserSession, C1081455w c1081455w) {
        return EDM.A00(this, 34);
    }

    @Override // p000X.InterfaceC76313ew
    public Executor AnC() {
        return C273418w.A0E(this.A01);
    }

    @Override // p000X.InterfaceC76313ew
    public boolean Bl2(C1081455w c1081455w) {
        C24750yX.A0G(c1081455w, 0);
        return C24750yX.areEqual(c1081455w.A07, C7H1.class);
    }
}
