package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Gdq */
/* loaded from: classes7.dex */
public final class C34698Gdq implements C4EX {
    public C4G2 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public C40631JLz A06;
    public ListenableFuture A07;

    @Override // p000X.C4EX
    /* renamed from: A00 */
    public void DCN(LocalMediaLoaderParams localMediaLoaderParams) {
        AEA();
        this.A07 = ((AnonymousClass469) this.A02.get()).submit(new HGA(this, localMediaLoaderParams));
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A05);
        ListenableFuture listenableFuture = this.A07;
        C1E6.A0C(this.A03, new C30617EWj(fbUserSessionA0F, this, localMediaLoaderParams), listenableFuture);
        ListenableFuture listenableFuture2 = this.A07;
        G0Q g0q = (G0Q) this.A04.get();
        g0q.A00 = false;
        g0q.A01.markerStart(5505085);
        C4G2 c4g2 = this.A00;
        if (c4g2 != null) {
            c4g2.CD3(listenableFuture2, localMediaLoaderParams);
        }
    }

    @Override // p000X.C4EX
    public void AEA() {
        ListenableFuture listenableFuture = this.A07;
        if (listenableFuture == null || listenableFuture.isDone()) {
            return;
        }
        C1BN.A0G(AbstractC272018e.A09(this.A05, 65552));
        ((G0Q) this.A04.get()).A01.markerDrop(5505085);
        this.A07.cancel(true);
        this.A07 = null;
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A00 = c4g2;
    }
}
