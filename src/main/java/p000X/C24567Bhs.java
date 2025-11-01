package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bhs */
/* loaded from: classes6.dex */
public final class C24567Bhs extends C1H4 {
    public FbUserSession A00;
    public InterfaceC22207Ahi A01;
    public C206579qx A02;
    public ImmutableList A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29614DvV.A00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        c6g4A05.A2i(true);
        c6g4A05.A2W(this.A01.B8m(AbstractC480329m.A00(c2h4A0V)));
        c6g4A05.A2Y(C01882._name_removed__res_0x7f19009a);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC22360AkL.A0T(AbstractC22362AkN.A0e(C61682qx.A00(null, C0RG.A00, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f1900fb)), c2h4A0V, C01882._name_removed__res_0x7f190043, 0), 0, AbstractC480029j.A02(c2h4A0V));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        ImmutableList immutableList = this.A03;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            float f = i == AbstractC165627oS.A08(c2jgA00) ? 255.0f : 125.0f;
            String str = ((Reaction) immutableList.get(i)).A01;
            if (this.A04) {
                InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) AbstractC29061Hl.A06(this.A00, 66588);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                Context contextA00 = C41681s6.A00(c41681s63);
                Drawable drawableB8a = interfaceC22346Ak7.B8a(contextA00, (Reaction) AbstractC93744aC.A0g(immutableList, i));
                if (drawableB8a == null) {
                    drawableB8a = new C37089HiM(str, contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b));
                }
                drawableB8a.mutate().setAlpha((int) f);
                int dimensionPixelSize = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b);
                drawableB8a.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                C25366BvS c25366BvS = new C25366BvS();
                C24039BYm c24039BYm = new C24039BYm(c25366BvS, c41681s63, 0, 0);
                c24039BYm.A03 = new String[]{"drawable", "drawableHeight", "drawableWidth"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                c24039BYm.A02 = bitSetA1D;
                c24039BYm.A01 = c25366BvS;
                c24039BYm.A00 = c41681s63;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24039BYm.A0K();
                c25366BvS.A00 = dimensionPixelSize;
                bitSetA1D.set(1);
                c25366BvS.A01 = dimensionPixelSize;
                bitSetA1D.set(2);
                c25366BvS.A02 = drawableB8a;
                bitSetA1D.set(0);
                c24039BYm.A1t(AnonymousClass277.LEFT, 4.0f);
                c24039BYm.A1t(AnonymousClass277.RIGHT, 4.0f);
                c24039BYm.A2K(new Object[]{str}, 2132025841);
                c24039BYm.A2H(true);
                AbstractC22361AkM.A1D(c24039BYm, null, C0RG.A1G, new C22563Ani(i, 25, this, c2jgA00), 2);
                AbstractC88894Cm.A05(c24039BYm.A02, c24039BYm.A03, 3);
                c24039BYm.A0D();
                c1gbA2N = c24039BYm.A01;
            } else {
                C22527An5 c22527An5 = new C22527An5(c2h4A0V2.A00, new C22526An4());
                FbUserSession fbUserSession = this.A00;
                C22526An4 c22526An4 = c22527An5.A01;
                c22526An4.A01 = fbUserSession;
                BitSet bitSet = c22527An5.A02;
                bitSet.set(0);
                c22526An4.A02 = (Reaction) immutableList.get(i);
                bitSet.set(1);
                c22527An5.A0U(f);
                c22527An5.A0K();
                c22527An5.A1A(2132344901);
                c22527An5.A1K(2132344901);
                c22527An5.A1o(c28u);
                c22527An5.A12(0.0f);
                c22527An5.A1s(AnonymousClass277.ALL, 2.0f);
                c22527An5.A2K(new Object[]{str}, 2132025841);
                c22527An5.A2H(true);
                AbstractC22361AkM.A1D(c22527An5, null, C0RG.A1G, new C22563Ani(i, 26, this, c2jgA00), 2);
                c1gbA2N = c22527An5.A2N();
            }
            c2h4A0V2.A00(c1gbA2N);
            i++;
        }
        c6g4A05.A2d(C2H5.A0Z(c41681s62, c2h4A0V2, c29xA0T));
        c6g4A05.A2H(true);
        return AbstractC22355AkG.A0K(c6g4A05.A2N(), c41681s6, c2h4A0V);
    }
}
