package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Evf */
/* loaded from: classes7.dex */
public final class C31913Evf extends C1H4 {
    public FbUserSession A00;
    public HM2 A01;
    public MigColorScheme A02;
    public User A03;
    public ImmutableList A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C5D0 c5d0A02;
        int iA04;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C32004ExQ c32004ExQ = new C32004ExQ();
        C31797EtY c31797EtY = new C31797EtY(c32004ExQ, c41681s62, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "user"};
        c31797EtY.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31797EtY.A02 = bitSetA1D;
        c31797EtY.A01 = c32004ExQ;
        c31797EtY.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32004ExQ.A00 = this.A00;
        bitSetA1D.set(1);
        c32004ExQ.A02 = this.A03;
        bitSetA1D.set(2);
        MigColorScheme migColorScheme = this.A02;
        c32004ExQ.A01 = migColorScheme;
        bitSetA1D.set(0);
        AbstractC88894Cm.A03(bitSetA1D, strArr);
        c31797EtY.A0D();
        c2h4A00.A00(c31797EtY.A01);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0K = AbstractC22363AkO.A0K(c29xA0I, enumC45451zD, 0);
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        ImmutableList immutableList = this.A04;
        Iterator<E> it = immutableList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C32738FaX c32738FaX = (C32738FaX) next;
            C58H c58hA05 = C58G.A05(c2h4A002.A00);
            C24750yX.A0F(c32738FaX);
            EnumC34131dQ enumC34131dQ = c32738FaX.A01;
            if (enumC34131dQ == EnumC34131dQ.A4X || (iA04 = c45761zkA0K.A04(enumC34131dQ)) == 0) {
                c5d0A02 = null;
            } else {
                c5d0A02 = C5D0.A05.A02(AbstractC480329m.A00(c2h4A002), "", iA04, c32738FaX.A04 ? migColorScheme.B98() : migColorScheme.B7P());
            }
            HM2 hm2 = this.A01;
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            C1083956z c1083956zA01 = AbstractC1083856y.A01(c32738FaX.A03, c32738FaX.A04 ? migColorScheme.Amk() : migColorScheme.B7P());
            if (c1083956zA01 == null) {
                throw AnonymousClass001.A0O();
            }
            c1083656wA0c.A03(c1083956zA01);
            c1083656wA0c.A05(migColorScheme);
            c1083656wA0c.A03 = c5d0A02;
            c1083656wA0c.A01();
            Gv2.A00(c1083656wA0c, hm2, c32738FaX, 10);
            c1083656wA0c.A0A = c32738FaX.A02;
            c58hA05.A2P(AbstractC22353AkE.A0W(c1083656wA0c));
            c58hA05.A0r(i == ECF.A06(immutableList) ? AbstractC165607oQ.A02(enumC45451zD) : 0.0f);
            c2h4A002.A00(c58hA05.A2N());
            i = i2;
        }
        return AbstractC165617oR.A0H(C2H5.A0F(c41681s62, c2h4A002, c29xA0K), c41681s6, c2h4A00);
    }
}
