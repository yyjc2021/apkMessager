package p000X;

import com.facebook.msys.mca.MailboxFeature;
import java.util.Map;

/* renamed from: X.2sI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62482sI implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f168$t;
    public final Object A00;
    public final String A01;

    public C62482sI(String str, Object obj, int i) {
        this.f168$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        if (this.f168$t != 0) {
            if (map != null) {
                L7B l7b = C55462dr.A00;
                String str = this.A01;
                MailboxFeature.getNonNullNotificationValue(l7b, map, str, 5);
                MailboxFeature.getNonNullNotificationValue(l7b, map, str, 0);
                ((C55482dt) this.A00).A01.setResult(new C55502dw());
                return;
            }
        } else if (map != null) {
            ((C22R) this.A00).A01.setResult(MailboxFeature.getNonNullNotificationValue(C22O.A00, map, this.A01, 1));
            return;
        }
        C06D.A02(map);
        throw C0RU.createAndThrow();
    }
}
