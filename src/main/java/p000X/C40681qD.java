package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40681qD implements AnonymousClass475 {
    public C33881cw A00;
    public final C40691qE A03 = (C40691qE) C272118f.A01(16691);
    public final C273418w A01 = C273518x.A00(98397);
    public final C63532uC A02 = new C63532uC(this, 1);

    @Override // p000X.AnonymousClass475
    public void A6O(C33881cw c33881cw) {
        C24750yX.A0G(c33881cw, 0);
        this.A00 = c33881cw;
        ((AbstractC90794Lp) this.A01.A00.get()).A0K(this.A02);
    }

    @Override // p000X.AnonymousClass475
    public C62082rd ALw() {
        return new C37776HxH();
    }

    @Override // p000X.AnonymousClass475
    public void Cop() {
        this.A00 = null;
        ((AbstractC90794Lp) this.A01.A00.get()).A0L(this.A02);
    }

    @Override // p000X.AnonymousClass475
    public boolean D8n(FbUserSession fbUserSession) {
        return this.A03.A05("auto_messenger_banner");
    }
}
