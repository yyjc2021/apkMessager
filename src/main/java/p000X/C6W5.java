package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6W5 */
/* loaded from: classes4.dex */
public final class C6W5 extends AbstractC1518678r {
    public C135266Vw A00;
    public InterfaceC76673fl A01;
    public final C6W6 A02;

    public C6W5(C45U c45u) {
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 169);
        this.A01 = c45u.BBz();
        this.A02 = ((C186188pa) c271918d.get()).A04((Context) AbstractC272018e.A09(null, 66026), "OUT_OF_STOCK");
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return this.A02.BK5();
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "CHANGE_AVAILABILITY_AND_SHOW_TRANSACTION_SURVEY";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        this.A02.A01(context, fbUserSession, new C49601NrG(context, fbUserSession, this));
    }
}
