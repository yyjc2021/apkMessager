package p000X;

import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;

/* renamed from: X.Igd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39105Igd extends AH3 {
    public final /* synthetic */ C38818IaX A00;

    public C39105Igd(C38818IaX c38818IaX) {
        this.A00 = c38818IaX;
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void CXI(C6IQ c6iq) {
        C38818IaX c38818IaX = this.A00;
        CowatchPlayerApi cowatchPlayerApi = (CowatchPlayerApi) C273318u.A05(c38818IaX.A05, 66760);
        if (cowatchPlayerApi != null) {
            cowatchPlayerApi.updatePlaybackState(3, 0L);
        }
        C38818IaX.A04(c38818IaX);
    }
}
