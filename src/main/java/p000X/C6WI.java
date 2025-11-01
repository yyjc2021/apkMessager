package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6WI */
/* loaded from: classes4.dex */
public final class C6WI extends AbstractC1518678r {
    public C0X0 A00;
    public ThreadSummary A01;

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025203;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "REPORT_PRO";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        if (this.A01 == null || this.A00 == null) {
            return;
        }
        HRJ hrj = (HRJ) AbstractC272018e.A07(context, 65696);
        ThreadSummary threadSummary = this.A01;
        String str = threadSummary.A0l.A04;
        if (str != null) {
            C0X0 c0x0 = this.A00;
            C135276Vx c135276Vx = (C135276Vx) hrj;
            AbstractC93754aD.A1L(fbUserSession, c0x0);
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            GD9 gd9 = new GD9();
            gd9.A00(C135276Vx.A02(c135276Vx));
            EnumC113315Th enumC113315Th = EnumC113315Th.A0M;
            gd9.A08 = enumC113315Th;
            EnumC113335Tj enumC113335Tj = EnumC113335Tj.A0R;
            gd9.A00 = enumC113335Tj;
            gd9.A0B = str;
            gd9.A05 = threadSummary;
            gd9.A04 = threadKey;
            gd9.A01(C0RG.A00);
            FRXParams fRXParams = new FRXParams(gd9);
            c135276Vx.A05.A06(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, null);
            c135276Vx.A06.A03(c0x0, fbUserSession, fRXParams);
        }
    }
}
