package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.8v0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188748v0 implements InterfaceC22152Agc {
    public final LifecycleOwner A00;
    public final FbUserSession A01;
    public final AnonymousClass709 A02;
    public final InterfaceC21904AcO A03;
    public final InterfaceC22290AjA A04;
    public final InterfaceC22151Agb A05;
    public final InterfaceC22189AhI A06;
    public final InterfaceC22076AfC A07;
    public final InterfaceC147926v3 A08;
    public final C08Q A09;
    public final boolean A0A;
    public final boolean A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final boolean A0E;

    public C188748v0(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC21904AcO interfaceC21904AcO, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22151Agb interfaceC22151Agb, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, InterfaceC147926v3 interfaceC147926v3, C08Q c08q, boolean z, boolean z2, boolean z3) {
        C18Q.A0J(1, lifecycleOwner, interfaceC22290AjA, fbUserSession, interfaceC147926v3);
        C24750yX.A0G(interfaceC21904AcO, 10);
        this.A00 = lifecycleOwner;
        this.A04 = interfaceC22290AjA;
        this.A01 = fbUserSession;
        this.A08 = interfaceC147926v3;
        this.A05 = interfaceC22151Agb;
        this.A0B = z;
        this.A0E = z2;
        this.A06 = interfaceC22189AhI;
        this.A07 = interfaceC22076AfC;
        this.A03 = interfaceC21904AcO;
        this.A0A = z3;
        this.A09 = c08q;
        this.A02 = AnonymousClass709.A0Y;
        Integer num = C0RG.A01;
        this.A0D = AnonymousClass016.A00(num, new C187728sQ(this, 37));
        this.A0C = AnonymousClass016.A00(num, new C187728sQ(this, 36));
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        return (C24750yX.areEqual(((C6EA) ((C131016Ek) interfaceC21908AcS).A00).A00.A0F, "text/json") && this.A0E) ? ((C21433AMn) this.A0C.getValue()).Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i) : ((C188768v2) this.A0D.getValue()).Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i);
    }
}
