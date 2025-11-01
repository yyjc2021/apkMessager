package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import java.util.Map;

/* renamed from: X.RzL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56269RzL implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f3280$t;
    public final Object A00;

    public C56269RzL(Object obj, int i) {
        this.f3280$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0x;
        switch (this.f3280$t) {
            case 0:
                mailboxFutureImpl = ((C1291166l) this.A00).A03;
                mailboxNullableA0x = null;
                break;
            case 1:
                C5QA c5qa = (C5QA) this.A00;
                int i = c5qa.A00;
                AbstractC1070851f.A05(i);
                if (map == null) {
                    C06D.A02(map);
                    throw C0RU.createAndThrow();
                }
                L7B l7b = C37771kB.A00;
                CQLResultSet cQLResultSet = (CQLResultSet) map.get(l7b.A00(6));
                CQLResultSet cQLResultSet2 = (CQLResultSet) map.get(l7b.A00(5));
                c5qa.A01.setResult(new C5QB(cQLResultSet == null ? null : new C2JS(cQLResultSet), cQLResultSet2 != null ? new C2JT(cQLResultSet2) : null, (Number) map.get(l7b.A00(4))));
                AbstractC1070851f.A04(i);
                return;
            default:
                C06D.A02(map);
                CQLResultSet cQLResultSet3 = (CQLResultSet) AbstractC22356AkH.A0n(C5LI.A00, map, 9);
                mailboxFutureImpl = ((C123795sE) this.A00).A01;
                mailboxNullableA0x = ECF.A0x(cQLResultSet3 == null ? null : new C118345hY(cQLResultSet3));
                break;
        }
        mailboxFutureImpl.setResult(mailboxNullableA0x);
    }
}
