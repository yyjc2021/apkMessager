package p000X;

import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38477IMw extends C1H4 {
    public WriteWithAICreationViewModel A00;
    public Function0 A01;
    public Function0 A02;
    public Function2 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        WriteWithAICreationViewModel writeWithAICreationViewModel = this.A00;
        C40959JZo c40959JZo = (C40959JZo) AbstractC51082Nu.A00(c479229a, writeWithAICreationViewModel.A0D);
        if (c40959JZo.A08) {
            return C2H5.A00(c479229a.A06);
        }
        C41681s6 c41681s6 = c479229a.A06;
        Object objA0M = c41681s6.A0M(JAC.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z = this.A04;
        AbstractC40255J6s abstractC40255J6s = c40959JZo.A01;
        C29X c29xA0i = (abstractC40255J6s.A00() && (abstractC40255J6s instanceof C39701ItT) && ((C39701ItT) abstractC40255J6s).A05) ? AbstractC36438HSt.A0i(null, 0, AbstractC165617oR.A07((int) (AbstractC22358AkJ.A0J(c2h4A0V.A00).heightPixels * 0.4d))) : c29y;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 1.0f, 1);
        if (c29xA0i == c29y) {
            c29xA0i = null;
        }
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA0i, c61672qwA0q);
        Integer num2 = C0RG.A0C;
        C29X c29xA0I = AbstractC22362AkN.A0I(C61672qw.A00(c29xA0d2, num2, 1.0f, 1), 12.0d, 0);
        C36488HVg c36488HVg = new C36488HVg(this, 19);
        C43982KoZ c43982KoZA00 = C43982KoZ.A00(this, 45);
        C36488HVg c36488HVg2 = new C36488HVg(this, 20);
        C22608AoS c22608AoS = new C22608AoS(47, c2h4A0V, this, objA0M);
        HZE hze = new HZE(5, this, c40959JZo);
        HZH hzh = new HZH(this, 7);
        C38491INk c38491INk = new C38491INk();
        c38491INk.A01 = c40959JZo;
        c38491INk.A07 = c36488HVg;
        c38491INk.A04 = c43982KoZA00;
        c38491INk.A06 = c36488HVg2;
        c38491INk.A05 = c22608AoS;
        c38491INk.A03 = hze;
        c38491INk.A02 = hzh;
        c38491INk.A08 = z;
        c38491INk.A00 = c29xA0I;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38491INk);
        HZH hzh2 = new HZH(this, 8);
        C43982KoZ c43982KoZA002 = C43982KoZ.A00(this, 46);
        C43982KoZ c43982KoZA003 = C43982KoZ.A00(this, 47);
        C43982KoZ c43982KoZA004 = C43982KoZ.A00(this, 44);
        HT6 ht6 = new HT6(this, 46);
        C29X c29xA0U = AbstractC22360AkL.A0U(null, num2, 1);
        boolean z2 = writeWithAICreationViewModel.A0G;
        IQL iql = new IQL();
        iql.A01 = c40959JZo;
        iql.A02 = hzh2;
        iql.A04 = c43982KoZA002;
        iql.A05 = c43982KoZA003;
        iql.A03 = c43982KoZA004;
        iql.A06 = ht6;
        iql.A07 = z;
        iql.A00 = c29xA0U;
        iql.A08 = z2;
        return AbstractC22358AkJ.A0S(iql, c41681s6, c2h4A0V, c29xA0d);
    }
}
