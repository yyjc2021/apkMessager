package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DTk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28290DTk implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f1353$t;
    public final Object A00;

    @NeverInline
    public C28290DTk(Object obj, int i) {
        this.f1353$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.CT9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.CRz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.CRy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.CS1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.CUI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.CUJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.CSy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    /* JADX WARN: Type inference failed for: r4v15, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        MailboxFutureImpl mailboxFutureImpl;
        CS0 cs0;
        switch (this.f1353$t) {
            case 0:
                C06D.A02(map);
                L7B l7b = C22C.A00;
                String str = (String) AbstractC22356AkH.A0n(l7b, map, 94);
                String str2 = (String) AbstractC22356AkH.A0n(l7b, map, 95);
                MailboxFutureImpl mailboxFutureImpl2 = ((DT8) this.A00).A01;
                CS0 cs02 = new CS0();
                cs02.A00 = str;
                cs02.A01 = str2;
                cs0 = cs02;
                mailboxFutureImpl = mailboxFutureImpl2;
                break;
            case 1:
                C06D.A02(map);
                L7B l7b2 = C22C.A00;
                String str3 = (String) AbstractC22356AkH.A0n(l7b2, map, 116);
                String str4 = (String) AbstractC22356AkH.A0n(l7b2, map, 114);
                Number number = (Number) AbstractC22356AkH.A0n(l7b2, map, 115);
                ?? r4 = (MailboxObservableImpl) ((L71) this.A00).A01;
                ?? ct9 = new CT9();
                ct9.A02 = str3;
                ct9.A01 = str4;
                ct9.A00 = number;
                cs0 = ct9;
                mailboxFutureImpl = r4;
                break;
            case 2:
                C06D.A02(map);
                L7B l7b3 = C22C.A00;
                Number number2 = (Number) AbstractC22356AkH.A0n(l7b3, map, 89);
                Number number3 = (Number) AbstractC22356AkH.A0n(l7b3, map, 90);
                ?? r42 = (MailboxObservableImpl) ((C22463Am3) this.A00).A01;
                ?? c26106CRz = new C26106CRz();
                c26106CRz.A00 = number2;
                c26106CRz.A01 = number3;
                cs0 = c26106CRz;
                mailboxFutureImpl = r42;
                break;
            case 3:
                C06D.A02(map);
                L7B l7b4 = C22C.A00;
                String str5 = (String) AbstractC22356AkH.A0n(l7b4, map, 88);
                Number number4 = (Number) AbstractC22356AkH.A0n(l7b4, map, 87);
                ?? r43 = (MailboxObservableImpl) ((C22463Am3) this.A00).A01;
                ?? c26105CRy = new C26105CRy();
                c26105CRy.A01 = str5;
                c26105CRy.A00 = number4;
                cs0 = c26105CRy;
                mailboxFutureImpl = r43;
                break;
            case 4:
                C06D.A02(map);
                L7B l7b5 = C22C.A00;
                String str6 = (String) AbstractC22356AkH.A0n(l7b5, map, MinidumpReader.MODULE_FULL_SIZE);
                String str7 = (String) AbstractC22356AkH.A0n(l7b5, map, 107);
                ?? r44 = (MailboxObservableImpl) ((C56228Ryc) this.A00).A01;
                ?? cs1 = new CS1();
                cs1.A01 = str6;
                cs1.A00 = str7;
                cs0 = cs1;
                mailboxFutureImpl = r44;
                break;
            case 5:
                C06D.A02(map);
                L7B l7b6 = C101754p6.A00;
                Number number5 = (Number) AbstractC22356AkH.A0n(l7b6, map, 18);
                List list = (List) AbstractC22356AkH.A0n(l7b6, map, 6);
                Number number6 = (Number) AbstractC22356AkH.A0n(l7b6, map, 11);
                Number number7 = (Number) AbstractC22356AkH.A0n(l7b6, map, 10);
                map.get(l7b6.A00(16));
                ?? r45 = (MailboxObservableImpl) ((C49634Nru) this.A00).A01;
                ?? cui = new CUI();
                cui.A02 = number5;
                cui.A03 = list;
                cui.A01 = number6;
                cui.A00 = number7;
                cs0 = cui;
                mailboxFutureImpl = r45;
                break;
            case 6:
                C06D.A02(map);
                L7B l7b7 = F88.A00;
                CQLResultSet cQLResultSet = (CQLResultSet) AbstractC22356AkH.A0n(l7b7, map, 1);
                CQLResultSet cQLResultSet2 = (CQLResultSet) AbstractC22356AkH.A0n(l7b7, map, 4);
                CQLResultSet cQLResultSet3 = (CQLResultSet) AbstractC22356AkH.A0n(l7b7, map, 3);
                CQLResultSet cQLResultSet4 = (CQLResultSet) AbstractC22356AkH.A0n(l7b7, map, 2);
                MailboxFutureImpl mailboxFutureImpl3 = ((C35660Gxj) this.A00).A04;
                C6DI c6di = cQLResultSet == null ? null : new C6DI(cQLResultSet);
                C112335Oa c112335Oa = cQLResultSet2 == null ? null : new C112335Oa(cQLResultSet2);
                C112345Ob c112345Ob = cQLResultSet3 == null ? null : new C112345Ob(cQLResultSet3);
                C112355Oc c112355Oc = cQLResultSet4 != null ? new C112355Oc(cQLResultSet4) : null;
                ?? cuj = new CUJ();
                cuj.A00 = c6di;
                cuj.A03 = c112335Oa;
                cuj.A02 = c112345Ob;
                cuj.A01 = c112355Oc;
                cs0 = cuj;
                mailboxFutureImpl = mailboxFutureImpl3;
                break;
            default:
                C06D.A02(map);
                L7B l7b8 = C5LI.A00;
                Number number8 = (Number) AbstractC22356AkH.A0n(l7b8, map, 4);
                String str8 = (String) AbstractC22356AkH.A0n(l7b8, map, 2);
                ?? r46 = (MailboxObservableImpl) ((DTB) this.A00).A02;
                ?? c26127CSy = new C26127CSy();
                c26127CSy.A00 = number8;
                c26127CSy.A01 = str8;
                cs0 = c26127CSy;
                mailboxFutureImpl = r46;
                break;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mailboxFutureImpl.setResult(cs0);
    }
}
