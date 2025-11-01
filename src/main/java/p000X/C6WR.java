package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6WR */
/* loaded from: classes4.dex */
public final class C6WR extends AbstractC1518678r {
    public ThreadSummary A00;
    public final C0M4 A02 = new C271918d(82419);
    public final C0M4 A01 = new C271918d(69316);

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025214;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "UNIVERSAL_ORDER_TRACKER";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        if (super.A01 != null) {
            String strA05 = AbstractC42030JuA.A05(this.A00);
            ((C135256Vv) this.A01.get()).A03(C0RG.A0F, strA05);
            if (TextUtils.isEmpty(strA05)) {
                return;
            }
            ((C27470Cve) this.A02.get()).A00(context, fbUserSession, strA05);
        }
    }
}
