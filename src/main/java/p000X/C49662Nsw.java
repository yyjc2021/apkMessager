package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nsw */
/* loaded from: classes9.dex */
public final class C49662Nsw implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f2933$t;
    public final Object A00;

    public C49662Nsw(Object obj, int i) {
        this.f2933$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static NotificationScope A00(C41651s1 c41651s1, Object obj, String str, int i) {
        return c41651s1.A00(new C49662Nsw(obj, i), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        int i;
        MailboxObservableImpl mailboxObservableImpl;
        MailboxNullable mailboxNullable;
        Object objA0n;
        MailboxObservableImpl mailboxObservableImpl2;
        C46863MTn c46863MTn;
        MailboxObservableImpl mailboxObservableImpl3;
        Object mailboxNullable2;
        MailboxObservableImpl mailboxObservableImpl4;
        switch (this.f2933$t) {
            case 0:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C46262LvE.A00, map, 3);
                mailboxObservableImpl4 = (MailboxObservableImpl) ((NsS) this.A00).A04;
                mailboxNullable2 = new MailboxNullable(objA0n);
                mailboxObservableImpl3 = mailboxObservableImpl4;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 1:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C46262LvE.A00, map, 5);
                mailboxObservableImpl4 = ((NsX) this.A00).A04;
                mailboxNullable2 = new MailboxNullable(objA0n);
                mailboxObservableImpl3 = mailboxObservableImpl4;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 2:
                C06D.A02(map);
                L7B l7b = C101754p6.A00;
                Number number = (Number) AbstractC22356AkH.A0n(l7b, map, 18);
                Map map2 = (Map) AbstractC22356AkH.A0n(l7b, map, 15);
                Number number2 = (Number) AbstractC22356AkH.A0n(l7b, map, 10);
                String str = (String) AbstractC22356AkH.A0n(l7b, map, 16);
                MailboxFutureImpl mailboxFutureImpl = ((C49650Nsk) this.A00).A01;
                C46863MTn c46863MTn2 = new C46863MTn();
                c46863MTn2.A01 = number;
                c46863MTn2.A03 = map2;
                c46863MTn2.A00 = number2;
                c46863MTn2.A02 = str;
                c46863MTn = c46863MTn2;
                mailboxObservableImpl2 = mailboxFutureImpl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mailboxNullable2 = c46863MTn;
                mailboxObservableImpl3 = mailboxObservableImpl2;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 3:
                C06D.A02(map);
                L7B l7b2 = C101754p6.A00;
                Number number3 = (Number) AbstractC22356AkH.A0n(l7b2, map, 18);
                Number number4 = (Number) AbstractC22356AkH.A0n(l7b2, map, 10);
                map.get(l7b2.A00(16));
                MailboxObservableImpl mailboxObservableImpl5 = (MailboxObservableImpl) ((C44867L9g) this.A00).A01;
                C46806MQw c46806MQw = new C46806MQw();
                c46806MQw.A01 = number3;
                c46806MQw.A00 = number4;
                c46863MTn = c46806MQw;
                mailboxObservableImpl2 = mailboxObservableImpl5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mailboxNullable2 = c46863MTn;
                mailboxObservableImpl3 = mailboxObservableImpl2;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 4:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C101754p6.A00, map, 10);
                mailboxObservableImpl4 = ((NsC) this.A00).A01;
                mailboxNullable2 = new MailboxNullable(objA0n);
                mailboxObservableImpl3 = mailboxObservableImpl4;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 5:
                C06D.A02(map);
                L7B l7b3 = C101754p6.A00;
                Number number5 = (Number) AbstractC22356AkH.A0n(l7b3, map, 18);
                Number number6 = (Number) AbstractC22356AkH.A0n(l7b3, map, 10);
                map.get(l7b3.A00(16));
                Boolean bool = (Boolean) AbstractC22356AkH.A0n(l7b3, map, 8);
                MailboxObservableImpl mailboxObservableImpl6 = (MailboxObservableImpl) ((C49634Nru) this.A00).A01;
                MSY msy = new MSY();
                msy.A02 = number5;
                msy.A01 = number6;
                msy.A00 = bool;
                c46863MTn = msy;
                mailboxObservableImpl2 = mailboxObservableImpl6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mailboxNullable2 = c46863MTn;
                mailboxObservableImpl3 = mailboxObservableImpl2;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 6:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C46263LvF.A00, map, 2);
                mailboxObservableImpl4 = ((C49646Nsg) this.A00).A03;
                mailboxNullable2 = new MailboxNullable(objA0n);
                mailboxObservableImpl3 = mailboxObservableImpl4;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 7:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C46263LvF.A00, map, 7);
                mailboxObservableImpl4 = (MailboxObservableImpl) ((C49639Nrz) this.A00).A02;
                mailboxNullable2 = new MailboxNullable(objA0n);
                mailboxObservableImpl3 = mailboxObservableImpl4;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            case 8:
                Ns3 ns3 = (Ns3) this.A00;
                i = ns3.A00;
                AbstractC1070851f.A05(i);
                mailboxObservableImpl = (MailboxObservableImpl) ns3.A02;
                mailboxNullable = null;
                mailboxObservableImpl.setResult(mailboxNullable);
                AbstractC1070851f.A04(i);
                break;
            case 9:
                NsA nsA = (NsA) this.A00;
                i = nsA.A01;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                CQLResultSet cQLResultSet = (CQLResultSet) AbstractC22356AkH.A0n(C877146l.A00, map, 59);
                mailboxObservableImpl = nsA.A03;
                mailboxNullable = new MailboxNullable(cQLResultSet == null ? null : new CCY(cQLResultSet));
                mailboxObservableImpl.setResult(mailboxNullable);
                AbstractC1070851f.A04(i);
                break;
            case 10:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C112715Pz.A00, map, 1);
                mailboxObservableImpl4 = ((NsP) this.A00).A02;
                mailboxNullable2 = new MailboxNullable(objA0n);
                mailboxObservableImpl3 = mailboxObservableImpl4;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
            default:
                C06D.A02(map);
                CQLResultSet cQLResultSet2 = (CQLResultSet) AbstractC22356AkH.A0n(C46267LvJ.A00, map, 6);
                MailboxObservableImpl mailboxObservableImpl7 = (MailboxObservableImpl) ((NsG) this.A00).A03;
                if (cQLResultSet2 == null) {
                    objA0n = null;
                    mailboxObservableImpl4 = mailboxObservableImpl7;
                } else {
                    objA0n = new C25784CCw(cQLResultSet2);
                    mailboxObservableImpl4 = mailboxObservableImpl7;
                }
                mailboxNullable2 = new MailboxNullable(objA0n);
                mailboxObservableImpl3 = mailboxObservableImpl4;
                mailboxObservableImpl3.setResult(mailboxNullable2);
                break;
        }
    }
}
