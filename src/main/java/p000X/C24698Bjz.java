package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjz */
/* loaded from: classes6.dex */
public final class C24698Bjz extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public AbstractC26194CXw A02;
    public BQU A03;
    public MigColorScheme A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        int i;
        Object[] objArr;
        String strA00;
        C24699Bk0 c24699Bk0;
        FbUserSession fbUserSession;
        MigColorScheme migColorScheme;
        List listA07;
        C1GB c1gbA0P;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29475DtE.A00);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22608AoS(26, c479229a, this, c2jgA00));
        C29Y c29y = C29X.A02;
        int iBHB = this.A04.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iBHB), 2), num, C22540AnK.A01(this, 42));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession2 = this.A00;
        if (this.A05) {
            int size = ((Collection) c2jgA00.A00()).size();
            MigColorScheme migColorScheme2 = this.A04;
            C22371AkX c22371AkX = new C22371AkX(1, c2jgA00, this);
            C24750yX.A0G(fbUserSession2, 1);
            C24750yX.A0G(migColorScheme2, 2);
            C24424BfZ c24424BfZ = new C24424BfZ();
            c24424BfZ.A01 = fbUserSession2;
            c24424BfZ.A02 = migColorScheme2;
            c24424BfZ.A00 = size;
            c24424BfZ.A03 = c22371AkX;
            c24699Bk0 = c24424BfZ;
        } else {
            MigColorScheme migColorScheme3 = this.A04;
            BQU bqu = this.A03;
            String str = bqu.A06;
            int i2 = bqu.A00;
            long j = bqu.A01;
            long j2 = bqu.A03;
            Resources resourcesA09 = AbstractC165607oQ.A09(c2h4A0V.A00);
            if (j2 > j) {
                i = R.plurals._name_removed__res_0x7f12000f;
                objArr = new Object[2];
                objArr[0] = Integer.valueOf(i2);
                strA00 = D4B.A00.A00(AbstractC480329m.A00(c2h4A0V), j2);
            } else {
                i = R.plurals._name_removed__res_0x7f12000e;
                objArr = new Object[2];
                objArr[0] = Integer.valueOf(i2);
                strA00 = D4B.A00.A00(AbstractC480329m.A00(c2h4A0V), j);
            }
            objArr[1] = strA00 != null ? strA00 : "";
            String quantityString = resourcesA09.getQuantityString(i, i2, objArr);
            C24750yX.A0C(quantityString);
            AbstractC26194CXw abstractC26194CXw = this.A02;
            boolean zA1W = C18O.A1W(bqu.A04, num);
            boolean zA1O = AnonymousClass001.A1O(i2);
            AbstractC22360AkL.A0x(1, 2, fbUserSession2, migColorScheme3, str);
            C24750yX.A0G(abstractC26194CXw, 5);
            C24699Bk0 c24699Bk02 = new C24699Bk0();
            c24699Bk02.A00 = fbUserSession2;
            c24699Bk02.A02 = migColorScheme3;
            c24699Bk02.A04 = str;
            c24699Bk02.A03 = quantityString;
            c24699Bk02.A01 = abstractC26194CXw;
            c24699Bk02.A05 = zA1W;
            c24699Bk02.A06 = zA1O;
            c24699Bk0 = c24699Bk02;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24699Bk0);
        FbUserSession fbUserSession3 = this.A00;
        MigColorScheme migColorScheme4 = this.A04;
        BQU bqu2 = this.A03;
        AbstractC26194CXw abstractC26194CXw2 = this.A02;
        C22862Asu c22862Asu = new C22862Asu(this, 15);
        Set set = (Set) c2jgA00.A00();
        C24750yX.A0G(fbUserSession3, 1);
        AbstractC93764aE.A0k(2, migColorScheme4, bqu2, abstractC26194CXw2);
        AbstractC22360AkL.A1P(set, function2A02);
        C24697Bjy c24697Bjy = new C24697Bjy();
        c24697Bjy.A01 = fbUserSession3;
        c24697Bjy.A04 = migColorScheme4;
        c24697Bjy.A03 = bqu2;
        c24697Bjy.A02 = abstractC26194CXw2;
        c24697Bjy.A00 = c22862Asu;
        c24697Bjy.A05 = set;
        c24697Bjy.A06 = function2A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24697Bjy);
        if (this.A03.A08) {
            if (this.A05) {
                int size2 = ((Collection) c2jgA00.A00()).size();
                C22371AkX c22371AkX2 = new C22371AkX(0, c2jgA00, this);
                String strA08 = AbstractC480029j.A08(c2h4A0V, 2132032557);
                C22472AmC c22472AmCA09 = C22472AmC.A09(c2jgA00, this, c22371AkX2, 23);
                boolean zA1T = C18O.A1T(size2);
                C26156CUm c26156CUm = new C26156CUm();
                c26156CUm.A01 = strA08;
                c26156CUm.A02 = "save-items-button";
                c26156CUm.A03 = c22472AmCA09;
                c26156CUm.A04 = zA1T;
                c26156CUm.A00 = 50.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031580);
                C22472AmC c22472AmCA092 = C22472AmC.A09(c2jgA00, this, c22371AkX2, 22);
                boolean zA1T2 = C18O.A1T(size2);
                C26156CUm c26156CUm2 = new C26156CUm();
                c26156CUm2.A01 = strA082;
                c26156CUm2.A02 = "remove-items-button";
                c26156CUm2.A03 = c22472AmCA092;
                c26156CUm2.A04 = zA1T2;
                c26156CUm2.A00 = 50.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fbUserSession = this.A00;
                migColorScheme = this.A04;
                listA07 = AbstractC16250gj.A1H(c26156CUm, c26156CUm2);
            } else {
                String strA083 = AbstractC480029j.A08(c2h4A0V, 2132033051);
                C22605AoO c22605AoOA01 = C22605AoO.A01(this, 23);
                C26156CUm c26156CUm3 = new C26156CUm();
                c26156CUm3.A01 = strA083;
                c26156CUm3.A02 = "add-button";
                c26156CUm3.A03 = c22605AoOA01;
                c26156CUm3.A04 = true;
                c26156CUm3.A00 = 100.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fbUserSession = this.A00;
                migColorScheme = this.A04;
                listA07 = C24750yX.A07(c26156CUm3);
            }
            AbstractC22357AkI.A1T(fbUserSession, migColorScheme, 2);
            C24280BdF c24280BdF = new C24280BdF();
            c24280BdF.A00 = fbUserSession;
            c24280BdF.A01 = migColorScheme;
            c24280BdF.A02 = listA07;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0P = c24280BdF;
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        return AbstractC165607oQ.A0Y(c1gbA0P, c41681s6, c2h4A0V, c29xA0Y);
    }
}
