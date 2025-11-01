package p000X;

import androidx.lifecycle.LiveData;

/* renamed from: X.OFo */
/* loaded from: classes9.dex */
public final class RunnableC50180OFo implements Runnable {
    public static final String __redex_internal_original_name = "AuthByBioViewModel$3";
    public final /* synthetic */ C58563TSr A00;
    public final /* synthetic */ C46754MOi A01;
    public final /* synthetic */ LLs A02;
    public final /* synthetic */ OXA A03;
    public final /* synthetic */ MPX A04;
    public final /* synthetic */ C48643NDz A05;

    public RunnableC50180OFo(C58563TSr c58563TSr, C46754MOi c46754MOi, LLs lLs, OXA oxa, MPX mpx, C48643NDz c48643NDz) {
        this.A02 = lLs;
        this.A01 = c46754MOi;
        this.A04 = mpx;
        this.A03 = oxa;
        this.A00 = c58563TSr;
        this.A05 = c48643NDz;
    }

    @Override // java.lang.Runnable
    public void run() {
        LLs lLs = this.A02;
        LiveData liveDataA00 = C50238OHy.A00(lLs.A05.A04(this.A01, NHS.A00(this.A04.A00)), lLs, 6);
        liveDataA00.observeForever(new C48897Nct(liveDataA00, this, 6));
    }
}
