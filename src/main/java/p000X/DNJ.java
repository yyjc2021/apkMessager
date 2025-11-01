package p000X;

import android.view.View;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DNJ implements E9U {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ InterfaceC881248q A04;
    public final /* synthetic */ C2JG A05;
    public final /* synthetic */ C21D A06;
    public final /* synthetic */ C26151CUg A07;
    public final /* synthetic */ String A08;

    public DNJ(View view, C273418w c273418w, C273418w c273418w2, InterfaceC881248q interfaceC881248q, C2JG c2jg, C21D c21d, C26151CUg c26151CUg, String str, int i) {
        this.A04 = interfaceC881248q;
        this.A08 = str;
        this.A07 = c26151CUg;
        this.A01 = view;
        this.A02 = c273418w;
        this.A06 = c21d;
        this.A05 = c2jg;
        this.A03 = c273418w2;
        this.A00 = i;
    }

    @Override // p000X.E9U
    public void AE7(C22614AoY c22614AoY) {
        ((C477828k) C273418w.A0D(this.A02)).A05(AbstractC480329m.A00(this.A04), c22614AoY.A06, "PYMK_MESSENGER_STORY", null, null);
        C26151CUg c26151CUg = this.A07;
        View view = this.A01;
        C23963BVc c23963BVc = new C23963BVc();
        c23963BVc.A00 = view;
        c23963BVc.A01 = c22614AoY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22353AkE.A0I(c26151CUg.A03).postValue(c23963BVc);
    }

    @Override // p000X.E9U
    public void Cv2(C22614AoY c22614AoY, C22614AoY c22614AoY2) {
        C477828k c477828k = (C477828k) C273418w.A0D(this.A02);
        AbstractC480329m.A00(this.A04);
        c477828k.A08("PYMK_MESSENGER_STORY", this.A08, null, null, C24750yX.A07(c22614AoY.A06), new C29678DwX(29, this, c22614AoY2), new C29678DwX(30, this, c22614AoY2));
        C26151CUg c26151CUg = this.A07;
        View view = this.A01;
        C23963BVc c23963BVc = new C23963BVc();
        c23963BVc.A00 = view;
        c23963BVc.A01 = c22614AoY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22353AkE.A0I(c26151CUg.A03).postValue(c23963BVc);
    }
}
