package p000X;

/* renamed from: X.415 */
/* loaded from: classes3.dex */
public final class AnonymousClass415 {
    public final AnonymousClass416 A00 = new AnonymousClass416();

    public AnonymousClass415(NCV ncv) {
        final C4X8 c4x8 = new C4X8(this);
        ncv.A00.A03(new InterfaceC163287kC() { // from class: X.4X7
            @Override // p000X.InterfaceC163287kC
            public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                ((C4X8) c4x8).A00.A00.A06();
            }
        }, C41O.A00);
    }

    public AnonymousClass416 A00() {
        return this.A00;
    }

    public void A01(Exception exc) {
        this.A00.A0C(exc);
    }

    public void A02(Object obj) {
        this.A00.A0D(obj);
    }

    public void A03(Object obj) {
        this.A00.A0G(obj);
    }

    public boolean A04(Exception exc) {
        AnonymousClass416 anonymousClass416 = this.A00;
        C1ZW.A03(exc, "Exception must not be null");
        synchronized (anonymousClass416.A04) {
            if (anonymousClass416.A02) {
                return false;
            }
            anonymousClass416.A02 = true;
            anonymousClass416.A00 = exc;
            anonymousClass416.A03.A01(anonymousClass416);
            return true;
        }
    }

    public AnonymousClass415() {
    }
}
