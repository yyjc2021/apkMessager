package p000X;

import com.facebook.litho.ComponentTree;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BtR */
/* loaded from: classes6.dex */
public final class C25271BtR extends C4DG {
    public final C40832JUj A00;
    public final C1GB A01;
    public final C29X A02;
    public final Function2 A03;

    public C25271BtR(C1GB c1gb, C29X c29x, C40832JUj c40832JUj, Function2 function2) {
        C18P.A1I(c1gb, c40832JUj);
        this.A01 = c1gb;
        this.A00 = c40832JUj;
        this.A03 = function2;
        this.A02 = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        C2JG c2jgA00 = C2JB.A00(c49352Fl, C29675DwU.A00(c49352Fl, 15));
        ((ComponentTree) c2jgA00.A00()).A0L(this.A01);
        ComponentTree componentTree = (ComponentTree) c2jgA00.A00();
        Function2 function2 = this.A03;
        C18P.A1I(componentTree, function2);
        DVT dvt = new DVT();
        dvt.A00 = componentTree;
        dvt.A01 = function2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(this.A02, dvt, new C49402Fq(AbstractC22360AkL.A0h(DVB.A00), C29571Duo.A00, new C22477AmH(43, this, c2jgA00), c49352Fl.A02()));
    }
}
