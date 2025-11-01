package p000X;

import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ryh */
/* loaded from: classes11.dex */
public final class C56233Ryh implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f3256$t;
    public final Object A00;

    @NeverInline
    public C56233Ryh(Object obj, int i) {
        this.f3256$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static NotificationScope A00(C41651s1 c41651s1, Object obj, String str, int i) {
        return c41651s1.A00(new C56233Ryh(obj, i), str);
    }

    @NeverInline
    public static NotificationScope A01(C41651s1 c41651s1, Object obj, String str, int i, int i2) {
        return c41651s1.A01(new C56233Ryh(obj, i), str, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x010c A[PHI: r3
      0x010c: PHI (r3v22 com.facebook.msys.mca.MailboxObservableImpl) = 
      (r3v7 com.facebook.msys.mca.MailboxObservableImpl)
      (r3v10 com.facebook.msys.mca.MailboxObservableImpl)
      (r3v13 com.facebook.msys.mca.MailboxObservableImpl)
      (r3v21 com.facebook.msys.mca.MailboxObservableImpl)
      (r3v24 com.facebook.msys.mca.MailboxObservableImpl)
     binds: [B:105:0x0103, B:101:0x00d2, B:93:0x008d, B:84:0x0043, B:81:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    @Override // p000X.InterfaceC90064Id
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CQS(Map map) {
        int i;
        C1070751e c1070751e;
        Object objA0x;
        L7B l7b;
        int i2;
        Object obj;
        Object objA0n;
        Object obj2;
        L7B l7b2;
        int i3;
        L7B l7b3;
        int i4;
        L7B l7b4;
        int i5;
        MailboxObservableImpl mailboxObservableImpl;
        MailboxNullable mailboxNullable;
        switch (this.f3256$t) {
            case 0:
                C06D.A02(map);
                l7b = C1XD.A00;
                i2 = 27;
                objA0n = map.get(l7b.A00(i2));
                obj2 = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 1:
                obj = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxNullable = null;
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 2:
            case 4:
            default:
                obj = ((S0X) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxNullable = null;
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 3:
                obj = ((C59114TiR) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxNullable = null;
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 5:
                C06D.A02(map);
                l7b = C1XD.A00;
                i2 = 17;
                objA0n = map.get(l7b.A00(i2));
                obj2 = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 6:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C1XD.A00, map, 26);
                obj2 = ((S0X) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 7:
                C06D.A02(map);
                l7b2 = C56585SIz.A00;
                i3 = 0;
                objA0n = AbstractC22356AkH.A0n(l7b2, map, i3);
                obj2 = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 8:
                C06D.A02(map);
                l7b3 = C56585SIz.A00;
                i4 = 2;
                objA0n = AbstractC22356AkH.A0n(l7b3, map, i4);
                obj2 = ((C59114TiR) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 9:
                C06D.A02(map);
                l7b3 = C56585SIz.A00;
                i4 = 1;
                objA0n = AbstractC22356AkH.A0n(l7b3, map, i4);
                obj2 = ((C59114TiR) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 10:
                C06D.A02(map);
                l7b = C22C.A00;
                i2 = 36;
                objA0n = map.get(l7b.A00(i2));
                obj2 = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 11:
                if (map != null) {
                    l7b = C22C.A00;
                    i2 = 38;
                    objA0n = map.get(l7b.A00(i2));
                    obj2 = ((C56234Ryi) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj2;
                    mailboxNullable = new MailboxNullable(objA0n);
                    mailboxObservableImpl.setResult(mailboxNullable);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 12:
                if (map != null) {
                    l7b4 = C22C.A00;
                    i5 = 37;
                    objA0n = map.get(l7b4.A00(i5));
                    obj2 = ((C56257Rz9) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj2;
                    mailboxNullable = new MailboxNullable(objA0n);
                    mailboxObservableImpl.setResult(mailboxNullable);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 13:
                C06D.A02(map);
                l7b2 = C22C.A00;
                i3 = 117;
                objA0n = AbstractC22356AkH.A0n(l7b2, map, i3);
                obj2 = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 14:
                C06D.A02(map);
                CQLResultSet cQLResultSet = (CQLResultSet) AbstractC22356AkH.A0n(C22C.A00, map, 39);
                mailboxObservableImpl = (MailboxObservableImpl) ((C56253Rz5) this.A00).A01;
                objA0n = cQLResultSet != null ? new SJP(cQLResultSet) : null;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 15:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C22C.A00, map, 91);
                obj2 = ((C56241Ryq) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 16:
                if (map != null) {
                    CQLResultSet cQLResultSet2 = (CQLResultSet) map.get(C22C.A00.A00(30));
                    mailboxObservableImpl = (MailboxObservableImpl) ((C56234Ryi) this.A00).A01;
                    if (cQLResultSet2 != null) {
                        objA0n = new C53252Zb(cQLResultSet2);
                    }
                    mailboxNullable = new MailboxNullable(objA0n);
                    mailboxObservableImpl.setResult(mailboxNullable);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 17:
                C06D.A02(map);
                l7b = C22C.A00;
                i2 = 93;
                objA0n = map.get(l7b.A00(i2));
                obj2 = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 18:
                C06D.A02(map);
                l7b = C22C.A00;
                i2 = 92;
                objA0n = map.get(l7b.A00(i2));
                obj2 = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 19:
                C06D.A02(map);
                l7b2 = C22C.A00;
                i3 = 81;
                objA0n = AbstractC22356AkH.A0n(l7b2, map, i3);
                obj2 = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 20:
                C06D.A02(map);
                l7b = C22C.A00;
                i2 = 28;
                objA0n = map.get(l7b.A00(i2));
                obj2 = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 21:
                if (map != null) {
                    CQLResultSet cQLResultSet3 = (CQLResultSet) map.get(C22C.A00.A00(29));
                    mailboxObservableImpl = (MailboxObservableImpl) ((C56257Rz9) this.A00).A01;
                    if (cQLResultSet3 != null) {
                        objA0n = new C100584mt(cQLResultSet3);
                    }
                    mailboxNullable = new MailboxNullable(objA0n);
                    mailboxObservableImpl.setResult(mailboxNullable);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 22:
                if (map != null) {
                    l7b = C22C.A00;
                    i2 = 34;
                    objA0n = map.get(l7b.A00(i2));
                    obj2 = ((C56234Ryi) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj2;
                    mailboxNullable = new MailboxNullable(objA0n);
                    mailboxObservableImpl.setResult(mailboxNullable);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 23:
                C06D.A02(map);
                l7b4 = C22D.A00;
                i5 = 1;
                objA0n = map.get(l7b4.A00(i5));
                obj2 = ((C56257Rz9) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 24:
                mailboxObservableImpl = ((C59105TiI) this.A00).A09;
                mailboxNullable = null;
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 25:
                C06D.A02(map);
                objA0n = AbstractC22356AkH.A0n(C56580SIu.A00, map, 3);
                obj2 = ((C56323S0r) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 26:
                C06D.A02(map);
                CQLResultSet cQLResultSet4 = (CQLResultSet) AbstractC22356AkH.A0n(C56581SIv.A00, map, 12);
                mailboxObservableImpl = (MailboxObservableImpl) ((C59012Tgj) this.A00).A01;
                if (cQLResultSet4 != null) {
                    objA0n = new SJQ(cQLResultSet4);
                }
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 27:
                C06D.A02(map);
                CQLResultSet cQLResultSet5 = (CQLResultSet) AbstractC22356AkH.A0n(C56581SIv.A00, map, 13);
                mailboxObservableImpl = ((C59049ThO) this.A00).A02;
                if (cQLResultSet5 != null) {
                    objA0n = new SJR(cQLResultSet5);
                }
                mailboxNullable = new MailboxNullable(objA0n);
                mailboxObservableImpl.setResult(mailboxNullable);
                return;
            case 28:
                C59102TiF c59102TiF = (C59102TiF) this.A00;
                i = c59102TiF.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b5 = C37771kB.A00;
                CQLResultSet cQLResultSet6 = (CQLResultSet) AbstractC22356AkH.A0n(l7b5, map, 18);
                Number number = (Number) AbstractC22356AkH.A0n(l7b5, map, 16);
                Number number2 = (Number) AbstractC22356AkH.A0n(l7b5, map, 14);
                Number number3 = (Number) AbstractC22356AkH.A0n(l7b5, map, 12);
                Number number4 = (Number) AbstractC22356AkH.A0n(l7b5, map, 10);
                C1070751e c1070751e2 = c59102TiF.A01;
                C112385Of c112385Of = cQLResultSet6 == null ? null : new C112385Of(cQLResultSet6);
                C57169Shr c57169Shr = new C57169Shr();
                c57169Shr.A00 = c112385Of;
                c57169Shr.A04 = number;
                c57169Shr.A03 = number2;
                c57169Shr.A02 = number3;
                c57169Shr.A01 = number4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA0x = c57169Shr;
                c1070751e = c1070751e2;
                c1070751e.setResult(objA0x);
                AbstractC1070851f.A04(i);
                return;
            case 29:
                C56267RzJ c56267RzJ = (C56267RzJ) this.A00;
                i = c56267RzJ.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                CQLResultSet cQLResultSet7 = (CQLResultSet) AbstractC22356AkH.A0n(C37781kC.A00, map, 30);
                ?? r7 = (MailboxObservableImpl) c56267RzJ.A03;
                objA0x = ECF.A0x(cQLResultSet7 == null ? null : new SK1(cQLResultSet7));
                c1070751e = r7;
                c1070751e.setResult(objA0x);
                AbstractC1070851f.A04(i);
                return;
        }
    }
}
