package p000X;

import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187408rj implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f498$t;
    public final Object A00;

    @NeverInline
    public C187408rj(Object obj, int i) {
        this.f498$t = i;
        this.A00 = obj;
    }

    public static Object A00(L7B l7b, Map map, int i) {
        return map.get(l7b.A00(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0105 A[PHI: r2
      0x0105: PHI (r2v5 com.facebook.msys.mca.MailboxObservableImpl) = (r2v4 com.facebook.msys.mca.MailboxObservableImpl), (r2v8 com.facebook.msys.mca.MailboxObservableImpl) binds: [B:25:0x00f5, B:22:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC90064Id
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CQS(Map map) {
        MailboxObservableImpl mailboxObservableImpl;
        Object c32279F9e;
        Object obj;
        MailboxObservableImpl mailboxObservableImpl2;
        MailboxNullable mailboxNullable;
        switch (this.f498$t) {
            case 2:
                obj = ((S0J) this.A00).A02;
                mailboxObservableImpl2 = (MailboxObservableImpl) obj;
                mailboxNullable = null;
                mailboxObservableImpl2.setResult(mailboxNullable);
                return;
            case 3:
                C06D.A02(map);
                Object objA00 = A00(C46263LvF.A00, map, 0);
                mailboxObservableImpl2 = (MailboxObservableImpl) ((C30256EFj) this.A00).A01;
                mailboxNullable = new MailboxNullable(objA00);
                mailboxObservableImpl2.setResult(mailboxNullable);
                return;
            case 4:
                if (map == null) {
                    C06D.A02(map);
                    throw C0RU.createAndThrow();
                }
                L7B l7b = C1TG.A00;
                CQLResultSet cQLResultSet = (CQLResultSet) A00(l7b, map, 4);
                CQLResultSet cQLResultSet2 = (CQLResultSet) A00(l7b, map, 3);
                ((EKE) this.A00).A01.setResult(new C191098z7(cQLResultSet == null ? null : new C2JS(cQLResultSet), cQLResultSet2 != null ? new C2JT(cQLResultSet2) : null, (Number) A00(l7b, map, 5)));
                return;
            case 5:
                C06D.A02(map);
                CQLResultSet cQLResultSet3 = (CQLResultSet) A00(C113045Rr.A00, map, 15);
                mailboxObservableImpl = (MailboxObservableImpl) ((C187738sR) this.A00).A01;
                c32279F9e = cQLResultSet3 != null ? new C32279F9e(cQLResultSet3) : null;
                mailboxObservableImpl.setResult(new MailboxNullable(c32279F9e));
                return;
            case 6:
                C06D.A02(map);
                CQLResultSet cQLResultSet4 = (CQLResultSet) A00(C113045Rr.A00, map, 5);
                mailboxObservableImpl = (MailboxObservableImpl) ((AF0) this.A00).A02;
                if (cQLResultSet4 != null) {
                    c32279F9e = new C9TK(cQLResultSet4);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c32279F9e));
                return;
            case 7:
                C06D.A02(map);
                L7B l7b2 = C113045Rr.A00;
                CQLResultSet cQLResultSet5 = (CQLResultSet) A00(l7b2, map, 15);
                CQLResultSet cQLResultSet6 = (CQLResultSet) A00(l7b2, map, 12);
                Number number = (Number) A00(l7b2, map, 13);
                Map map2 = (Map) A00(l7b2, map, 7);
                Map map3 = (Map) A00(l7b2, map, 11);
                Map map4 = (Map) A00(l7b2, map, 10);
                map.get(l7b2.A00(6));
                map.get(l7b2.A00(14));
                CQLResultSet cQLResultSet7 = (CQLResultSet) A00(l7b2, map, 9);
                Map map5 = (Map) A00(l7b2, map, 8);
                MailboxObservableImpl mailboxObservableImpl3 = (MailboxObservableImpl) ((Gx9) this.A00).A02;
                C32279F9e c32279F9e2 = cQLResultSet5 == null ? null : new C32279F9e(cQLResultSet5);
                C9TL c9tl = cQLResultSet6 == null ? null : new C9TL(cQLResultSet6);
                C9TJ c9tj = cQLResultSet7 != null ? new C9TJ(cQLResultSet7) : null;
                C200669fY c200669fY = new C200669fY();
                c200669fY.A02 = c32279F9e2;
                c200669fY.A01 = c9tl;
                c200669fY.A03 = number;
                c200669fY.A04 = map2;
                c200669fY.A07 = map3;
                c200669fY.A06 = map4;
                c200669fY.A00 = c9tj;
                c200669fY.A05 = map5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mailboxObservableImpl3.setResult(c200669fY);
                return;
            default:
                obj = ((C187678sK) this.A00).A01;
                mailboxObservableImpl2 = (MailboxObservableImpl) obj;
                mailboxNullable = null;
                mailboxObservableImpl2.setResult(mailboxNullable);
                return;
        }
    }
}
