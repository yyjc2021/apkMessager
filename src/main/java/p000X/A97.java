package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class A97 implements OW7 {
    public final /* synthetic */ C53710QYr A00;
    public final /* synthetic */ C9YP A01;
    public final /* synthetic */ InterfaceC22104Afm A02;
    public final /* synthetic */ C175698Hy A03;
    public final /* synthetic */ EffectItem A04;
    public final /* synthetic */ String A05;

    public A97(C53710QYr c53710QYr, C9YP c9yp, InterfaceC22104Afm interfaceC22104Afm, C175698Hy c175698Hy, EffectItem effectItem, String str) {
        this.A04 = effectItem;
        this.A03 = c175698Hy;
        this.A05 = str;
        this.A00 = c53710QYr;
        this.A01 = c9yp;
        this.A02 = interfaceC22104Afm;
    }

    @Override // p000X.OW7
    public void C4T(MMH mmh) {
        C24750yX.A0G(mmh, 0);
        this.A02.C2X(mmh.toString());
    }

    @Override // p000X.OW7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        NjK njK;
        C44896LAu c44896LAu = new C44896LAu(this.A04);
        c44896LAu.A0F = (C52788PtO) obj;
        EffectItem effectItem = new EffectItem(c44896LAu);
        C175698Hy c175698Hy = this.A03;
        String str = this.A05;
        C53710QYr c53710QYr = this.A00;
        C9YP c9yp = this.A01;
        C48015Ms7 c48015Ms7 = ((C40290J8l) C273418w.A0D(c175698Hy.A05)).A06;
        if (c48015Ms7 == null || (njK = c48015Ms7.A01) == null) {
            throw AnonymousClass001.A0P("CameraCoreEffectManager should have been initialized.");
        }
        C209529xi c209529xiA00 = C175698Hy.A00(new Ni9(njK), c53710QYr, c9yp, c175698Hy, effectItem, str);
        InterfaceC22104Afm interfaceC22104Afm = this.A02;
        if (c209529xiA00 != null) {
            interfaceC22104Afm.C2Z(effectItem, c209529xiA00);
        } else {
            interfaceC22104Afm.C2X("MsqrdConfig is not created.");
        }
    }
}
