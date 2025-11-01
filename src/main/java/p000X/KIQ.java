package p000X;

import com.facebook.zero.protocol.results.FetchZeroInterstitialContentResult;

/* loaded from: classes8.dex */
public final class KIQ implements InterfaceC44476KxI {
    public final /* synthetic */ C37778HxJ A00;

    public KIQ(C37778HxJ c37778HxJ) {
        this.A00 = c37778HxJ;
    }

    @Override // p000X.InterfaceC44476KxI
    public void C5V() {
        C18960nH.A0F(C37778HxJ.__redex_internal_original_name, "Failed to send optin request for free messenger campaign");
    }

    @Override // p000X.InterfaceC44476KxI
    public void C5W(FetchZeroInterstitialContentResult fetchZeroInterstitialContentResult) {
        C37778HxJ c37778HxJ = this.A00;
        if (c37778HxJ.A03 != null) {
            ((C41771sF) c37778HxJ.A07.get()).A0M(c37778HxJ.A03);
        }
        ((C41771sF) c37778HxJ.A07.get()).A0O(C1O2.NORMAL, "optin");
    }
}
