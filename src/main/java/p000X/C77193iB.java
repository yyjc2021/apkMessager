package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3iB */
/* loaded from: classes3.dex */
public final class C77193iB implements InterfaceC76493fQ {
    public final C77203iC A02;
    public final C0M4 A01 = new C271818c(32770);
    public final C0M4 A00 = new C271818c(32771);

    /* JADX WARN: Type inference failed for: r0v4, types: [X.3iC] */
    public C77193iB() {
        final InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        this.A02 = new Object(interfaceC12540aG) { // from class: X.3iC
            public final InterfaceC12540aG A00;

            {
                this.A00 = interfaceC12540aG;
            }
        };
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean BVX() {
        return ((C77233iG) this.A00.get()).BVX();
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7d() {
        return ((C77233iG) this.A00.get()).D7d();
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7e() {
        return ((C77233iG) this.A00.get()).D7e();
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7g(FbUserSession fbUserSession) {
        return ((C77233iG) this.A00.get()).D7g(fbUserSession);
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8a() {
        return ((C77233iG) this.A00.get()).D8a();
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8b(FbUserSession fbUserSession) {
        return ((C77233iG) this.A00.get()).D8b(fbUserSession);
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8s() {
        return ((C77233iG) this.A00.get()).D8s();
    }
}
