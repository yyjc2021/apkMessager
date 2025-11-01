package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.util.NotificationScope;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gyl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35687Gyl implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f1997$t;
    public final Object A00;

    public C35687Gyl(Object obj, int i) {
        this.f1997$t = i;
        this.A00 = obj;
    }

    public static NotificationScope A00(C41651s1 c41651s1, Object obj, String str, int i) {
        return c41651s1.A00(new C35687Gyl(obj, i), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x016c A[PHI: r4
      0x016c: PHI (r4v11 com.facebook.msys.mca.MailboxFutureImpl) = (r4v28 com.facebook.msys.mca.MailboxFutureImpl), (r4v29 com.facebook.msys.mca.MailboxFutureImpl) binds: [B:23:0x0164, B:12:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.FTx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.FSH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.FSG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    /* JADX WARN: Type inference failed for: r4v17, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    @Override // p000X.InterfaceC90064Id
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CQS(Map map) {
        Object objA0n;
        Object obj;
        MailboxFutureImpl mailboxFutureImpl;
        C32659FTy c32659FTy;
        MailboxFutureImpl mailboxFutureImpl2;
        MailboxFutureImpl mailboxFutureImpl3;
        Object objA0x;
        MailboxFutureImpl mailboxFutureImpl4;
        switch (this.f1997$t) {
            case 0:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C1XD.A00, map, 0);
                mailboxFutureImpl4 = ((Gy5) this.A00).A01;
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 1:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C1XD.A00, map, 20);
                obj = ((C35681Gye) this.A00).A02;
                mailboxFutureImpl4 = (MailboxObservableImpl) obj;
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 2:
                C06D.A02(map);
                CQLResultSet cQLResultSet = (CQLResultSet) AbstractC22356AkH.A0n(C52Y.A00, map, 0);
                MailboxFutureImpl mailboxFutureImpl5 = ((Gy3) this.A00).A01;
                mailboxFutureImpl2 = mailboxFutureImpl5;
                if (cQLResultSet != null) {
                    objA0n = new F8Q(cQLResultSet);
                    mailboxFutureImpl4 = mailboxFutureImpl5;
                } else {
                    objA0n = null;
                    mailboxFutureImpl4 = mailboxFutureImpl2;
                }
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 3:
                C06D.A02(map);
                L7B l7b = C2S9.A00;
                String str = (String) AbstractC22356AkH.A0n(l7b, map, 64);
                map.get(l7b.A00(15));
                String str2 = (String) AbstractC22356AkH.A0n(l7b, map, 14);
                MailboxFutureImpl mailboxFutureImpl6 = ((Gy4) this.A00).A03;
                C32659FTy c32659FTy2 = new C32659FTy();
                c32659FTy2.A01 = str;
                c32659FTy2.A00 = str2;
                c32659FTy = c32659FTy2;
                mailboxFutureImpl = mailboxFutureImpl6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA0x = c32659FTy;
                mailboxFutureImpl3 = mailboxFutureImpl;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 4:
                C06D.A02(map);
                L7B l7b2 = C2S9.A00;
                String str3 = (String) AbstractC22356AkH.A0n(l7b2, map, 64);
                map.get(l7b2.A00(15));
                String str4 = (String) AbstractC22356AkH.A0n(l7b2, map, 14);
                MailboxFutureImpl mailboxFutureImpl7 = ((C35675Gxy) this.A00).A04;
                ?? c32658FTx = new C32658FTx();
                c32658FTx.A01 = str3;
                c32658FTx.A00 = str4;
                c32659FTy = c32658FTx;
                mailboxFutureImpl = mailboxFutureImpl7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA0x = c32659FTy;
                mailboxFutureImpl3 = mailboxFutureImpl;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 5:
                C06D.A02(map);
                L7B l7b3 = C2S9.A00;
                String str5 = (String) AbstractC22356AkH.A0n(l7b3, map, 64);
                map.get(l7b3.A00(15));
                map.get(l7b3.A00(14));
                MailboxFutureImpl mailboxFutureImpl8 = ((C35667Gxq) this.A00).A05;
                ?? fsh = new FSH();
                fsh.A00 = str5;
                c32659FTy = fsh;
                mailboxFutureImpl = mailboxFutureImpl8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA0x = c32659FTy;
                mailboxFutureImpl3 = mailboxFutureImpl;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 6:
                C06D.A02(map);
                L7B l7b4 = C2S9.A00;
                String str6 = (String) AbstractC22356AkH.A0n(l7b4, map, 64);
                map.get(l7b4.A00(15));
                map.get(l7b4.A00(14));
                MailboxFutureImpl mailboxFutureImpl9 = ((C35669Gxs) this.A00).A03;
                ?? fsg = new FSG();
                fsg.A00 = str6;
                c32659FTy = fsg;
                mailboxFutureImpl = mailboxFutureImpl9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA0x = c32659FTy;
                mailboxFutureImpl3 = mailboxFutureImpl;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 7:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C46262LvE.A00, map, 1);
                obj = ((C35648Gwx) this.A00).A02;
                mailboxFutureImpl4 = (MailboxObservableImpl) obj;
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 8:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C101754p6.A00, map, 18);
                obj = ((C35643Gws) this.A00).A01;
                mailboxFutureImpl4 = (MailboxObservableImpl) obj;
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 9:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C46263LvF.A00, map, 9);
                obj = ((C30265EFs) this.A00).A02;
                mailboxFutureImpl4 = (MailboxObservableImpl) obj;
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 10:
                C06D.A02(map);
                CQLResultSet cQLResultSet2 = (CQLResultSet) AbstractC22356AkH.A0n(C1TG.A00, map, 0);
                ?? r4 = (MailboxObservableImpl) ((C30265EFs) this.A00).A03;
                mailboxFutureImpl2 = r4;
                if (cQLResultSet2 != null) {
                    objA0n = new C2JU(cQLResultSet2);
                    mailboxFutureImpl4 = r4;
                }
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            case 11:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(F84.A00, map, 1);
                obj = ((C35640Gwp) this.A00).A01;
                mailboxFutureImpl4 = (MailboxObservableImpl) obj;
                objA0x = ECF.A0x(objA0n);
                mailboxFutureImpl3 = mailboxFutureImpl4;
                mailboxFutureImpl3.setResult(objA0x);
                break;
            default:
                Gy6 gy6 = (Gy6) this.A00;
                int i = gy6.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                CQLResultSet cQLResultSet3 = (CQLResultSet) AbstractC22356AkH.A0n(C1070651d.A00, map, 9);
                gy6.A01.setResult(ECF.A0x(cQLResultSet3 == null ? null : new F9F(cQLResultSet3)));
                AbstractC1070851f.A04(i);
                break;
        }
    }
}
