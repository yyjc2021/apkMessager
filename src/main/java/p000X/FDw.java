package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class FDw extends AbstractC49534NqB {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ReshareHubTabModel A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;
    public FE3 A03;

    public static FDw create(C46135Lrp c46135Lrp, FE3 fe3) {
        FDw fDw = new FDw();
        fDw.A03 = fe3;
        fDw.A02 = fe3.A02;
        fDw.A00 = fe3.A00;
        fDw.A01 = fe3.A01;
        return fDw;
    }

    @Override // p000X.AbstractC49534NqB
    public C1GB A00(C46135Lrp c46135Lrp) {
        C32065EyP c32065EyP = (C32065EyP) super.A01;
        ReshareHubTabModel reshareHubTabModel = this.A01;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A02;
        AbstractC93764aE.A0k(1, reshareHubTabModel, migColorScheme, c32065EyP.A00);
        return AbstractC33148Fkl.A00(AbstractC165637oT.A0G(c46135Lrp.A0C), reshareHubTabModel, migColorScheme, c46135Lrp, ENZ.A00(), i);
    }

    @Override // p000X.AbstractC49534NqB
    public /* bridge */ /* synthetic */ C1GB A01(C46135Lrp c46135Lrp, Object obj) {
        ENZ enz = (ENZ) obj;
        C32065EyP c32065EyP = (C32065EyP) super.A01;
        ReshareHubTabModel reshareHubTabModel = this.A01;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C145286qN c145286qN = c32065EyP.A00;
        AbstractC165637oT.A1P(enz, reshareHubTabModel, migColorScheme);
        C24750yX.A0G(c145286qN, 5);
        return AbstractC33148Fkl.A00(AbstractC165637oT.A0G(c46135Lrp.A0C), reshareHubTabModel, migColorScheme, c46135Lrp, enz, i);
    }

    @Override // p000X.AbstractC49534NqB
    public /* bridge */ /* synthetic */ AbstractC64162vT A03() {
        return new C32065EyP();
    }

    @Override // p000X.AbstractC49534NqB
    public void A0A(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C32065EyP) abstractC64162vT2).A00 = ((C32065EyP) abstractC64162vT).A00;
    }
}
