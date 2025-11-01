package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.user.model.User;

/* renamed from: X.9gV */
/* loaded from: classes5.dex */
public final class C201149gV {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    public void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, CurrencyAmount currencyAmount, LBG lbg, User user, Integer num) {
        C136906bI c136906bI = (C136906bI) this.A01.get();
        if (ThreadKey.A0v(threadKey) || !c136906bI.A01(c0x0, threadKey, threadSummary, user)) {
            ((C6WD) this.A02.get()).A02(context, fbUserSession, threadKey, threadSummary, currencyAmount, lbg, LBH.A0S, num);
        }
    }
}
