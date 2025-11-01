package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class EDR extends C48Q {
    public InterfaceC76673fl A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public EDR(C45U c45u) {
        super(ECH.A17());
        this.A04 = ECF.A0W(null, 99381);
        this.A03 = AbstractC93744aC.A0G();
        this.A05 = ECF.A0W(null, 99382);
        this.A02 = C271818c.A00(16406);
        this.A00 = c45u.BBz();
        this.A01 = ECI.A0F(null);
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        return AbstractC100334mJ.A00();
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj) {
        return C2AA.A00(new InterfaceC878647k() { // from class: X.EDZ
            @Override // p000X.InterfaceC878647k
            public final ListenableFuture A8o(Object obj2) {
                return (ListenableFuture) obj2;
            }
        }, EDO.A00((AnonymousClass469) this.A02.get(), this, obj, 4), C1E5.A01);
    }
}
