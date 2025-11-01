package p000X;

/* renamed from: X.4PX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4PX extends MYP {

    /* renamed from: $t */
    public final int f369$t;

    public C4PX(int i) {
        this.f369$t = i;
    }

    @Override // p000X.MYP
    public void A00() {
    }

    @Override // p000X.MYP
    public void A01(Throwable th) {
        switch (this.f369$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("CommunityTabIntentHandlerDelegate", "Failed to launch Bloks action to turn off channel quiet mode", th);
                break;
            case 1:
                C18960nH.A0E("TAG", "Error while sending XMA from QP directly");
                break;
        }
    }
}
